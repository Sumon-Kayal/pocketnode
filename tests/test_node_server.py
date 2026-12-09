import http.client
import socket
import tempfile
import unittest
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1] / 'app/src/main/python'))
import node_server

class ServerTest(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.addCleanup(self.tmp.cleanup)
        root = Path(self.tmp.name)
        self.www = root / 'www'
        self.www.mkdir()
        (self.www / 'index.html').write_text('hello')
        (self.www / 'style.css').write_text('body {}')
        (self.www / '.secret').write_text('secret')
        (root / 'private.txt').write_text('private')
        (self.www / 'escape.txt').symlink_to(root / 'private.txt')
        (self.www / 'empty').mkdir()
        self.port = node_server.start(str(self.www), 0, allow_ephemeral=True)
        self.addCleanup(node_server.stop)

    def request(self, path, method='GET', host=None):
        conn = http.client.HTTPConnection('127.0.0.1', self.port, timeout=3)
        try:
            conn.request(method, path, headers={'Host': host or f'127.0.0.1:{self.port}'})
            response = conn.getresponse()
            return response.status, response.read()
        finally:
            conn.close()

    def test_index(self):
        self.assertEqual(self.request('/'), (200, b'hello'))
    def test_asset(self):
        self.assertEqual(self.request('/style.css'), (200, b'body {}'))
    def test_head(self):
        self.assertEqual(self.request('/', 'HEAD'), (200, b''))
    def test_missing(self):
        self.assertEqual(self.request('/missing')[0], 404)
    def test_traversal(self):
        self.assertEqual(self.request('/%2e%2e/private.txt')[0], 404)
    def test_symlink_escape(self):
        self.assertEqual(self.request('/escape.txt')[0], 404)
    def test_hidden(self):
        self.assertEqual(self.request('/.secret')[0], 404)
    def test_no_listing(self):
        self.assertEqual(self.request('/empty/')[0], 404)
    def test_host(self):
        self.assertEqual(self.request('/', host='untrusted.example')[0], 403)
    def test_post(self):
        self.assertEqual(self.request('/', 'POST')[0], 501)
    def test_restart(self):
        node_server.stop()
        node_server.start(str(self.www), self.port)
        self.assertEqual(self.request('/'), (200, b'hello'))
    def test_stop_disconnects_client(self):
        with socket.create_connection(('127.0.0.1', self.port), timeout=3) as client:
            client.sendall(b'GET / HTTP/1.0\r\n')
            import time
            server = node_server._server
            deadline = time.monotonic() + 2
            while True:
                with server.clients_lock:
                    accepted = bool(server.clients)
                if accepted or time.monotonic() >= deadline:
                    break
                time.sleep(0.01)
            self.assertTrue(accepted, "Server did not accept the client")
            node_server.stop()
            try:
                self.assertEqual(client.recv(1), b'')
            except ConnectionResetError:
                pass  # A TCP reset is also a valid disconnection.
    def test_occupied_port(self):
        node_server.stop()
        with socket.socket() as occupied:
            occupied.bind(('127.0.0.1', 0))
            occupied.listen()
            with self.assertRaises(OSError):
                node_server.start(str(self.www), occupied.getsockname()[1])
    def test_ephemeral_requires_opt_in(self):
        node_server.stop()
        with self.assertRaises(ValueError):
            node_server.start(str(self.www), 0)

    def test_double_start(self):
        with self.assertRaises(RuntimeError):
            node_server.start(str(self.www), self.port)

if __name__ == '__main__':
    unittest.main()
