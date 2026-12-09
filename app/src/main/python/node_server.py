"""Bounded, loopback-only static HTTP server. No directory listing or script execution."""
import mimetypes
import shutil
import socket
import sys
import threading
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path
from urllib.parse import unquote, urlsplit


class BoundedServer(ThreadingHTTPServer):
    daemon_threads = True
    request_queue_size = 16

    def __init__(self, address, handler):
        self.slots = threading.BoundedSemaphore(16)
        self.clients = set()
        self.clients_lock = threading.Lock()
        super().__init__(address, handler)

    def get_request(self):
        sock, addr = super().get_request()
        sock.settimeout(5)
        return sock, addr

    def process_request(self, request, client_address):
        if not self.slots.acquire(blocking=False):
            self.shutdown_request(request)
            return
        with self.clients_lock:
            self.clients.add(request)
        try:
            super().process_request(request, client_address)
        except BaseException:
            with self.clients_lock:
                self.clients.discard(request)
            self.slots.release()
            raise

    def process_request_thread(self, request, client_address):
        try:
            super().process_request_thread(request, client_address)
        finally:
            with self.clients_lock:
                self.clients.discard(request)
            self.slots.release()

    def handle_error(self, request, client_address):
        if not isinstance(sys.exc_info()[1], (BrokenPipeError, ConnectionResetError, TimeoutError)):
            super().handle_error(request, client_address)

    def close_clients(self):
        with self.clients_lock:
            for client in self.clients:
                try:
                    client.shutdown(socket.SHUT_RDWR)
                except OSError:
                    pass
                client.close()


def make_server(root, port, *, allow_ephemeral=False):
    root = Path(root).resolve(strict=True)
    if not root.is_dir():
        raise ValueError('Website directory is unavailable')
    if not (1024 <= port <= 65535 or (allow_ephemeral and port == 0)):
        raise ValueError('Port must be between 1024 and 65535')

    class Handler(BaseHTTPRequestHandler):
        def log_message(self, *_):
            pass  # Do not retain potentially sensitive request URLs.

        def do_GET(self):
            self.serve_file(True)

        def do_HEAD(self):
            self.serve_file(False)

        def serve_file(self, body):
            if self.headers.get('Host', '').lower() not in {
                f'127.0.0.1:{self.server.server_port}', f'localhost:{self.server.server_port}',
            }:
                self.send_error(403, 'Invalid host')
                return
            try:
                url = urlsplit(self.path)
                path = unquote(url.path, errors='strict')
                if url.netloc or url.scheme or not path.startswith('/') or '\\' in path or '\x00' in path:
                    raise ValueError('Invalid path')
                parts = [p for p in path.split('/') if p]
                if any(p.startswith('.') for p in parts):
                    raise ValueError('Hidden or traversal path')
                candidate = root.joinpath(*parts)
                if candidate.is_dir():
                    candidate /= 'index.html'
                candidate = candidate.resolve(strict=True)
                if not candidate.is_relative_to(root) or not candidate.is_file():
                    raise ValueError('Outside website root or not a file')
                with candidate.open('rb') as stream:
                    import os
                    self.send_response(200)
                    self.send_header('Content-Type', mimetypes.guess_type(candidate.name)[0] or 'application/octet-stream')
                    self.send_header('Content-Length', str(os.fstat(stream.fileno()).st_size))
                    self.send_header('X-Content-Type-Options', 'nosniff')
                    self.send_header('Cache-Control', 'no-store')
                    self.end_headers()
                    if body:
                        shutil.copyfileobj(stream, self.wfile, 65536)
            except (ValueError, UnicodeError, FileNotFoundError, PermissionError, IsADirectoryError):
                self.send_error(404, 'File not found')
            except OSError:
                self.close_connection = True

    return BoundedServer(('127.0.0.1', port), Handler)


_server = None
_thread = None
_lock = threading.Lock()


def start(root, port, *, allow_ephemeral=False):
    """Start hosting and return the bound port; ephemeral ports require explicit opt-in."""
    global _server, _thread
    with _lock:
        if _server is not None:
            raise RuntimeError('Server already started')
        server = make_server(root, int(port), allow_ephemeral=allow_ephemeral)
        thread = threading.Thread(target=server.serve_forever, kwargs={'poll_interval': 0.2}, daemon=True)
        try:
            thread.start()
        except BaseException:
            server.server_close()
            raise
        _server, _thread = server, thread
        return server.server_port


def stop():
    global _server, _thread
    with _lock:
        if _server is not None:
            _server.shutdown()
            _server.close_clients()
            _server.server_close()
            _thread.join(timeout=2)
            _server = _thread = None
