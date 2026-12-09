<h1 align="center">PocketNode</h1>
<p align="center"><strong>Install. Configure. Deploy. Compute.</strong></p>
<p align="center">Turn your Android device into a portable server and, in future versions, an AI computing node.</p>

<p align="center">
  <a href="https://github.com/Sumon-Kayal/pocketnode/actions/workflows/build.yml"><img alt="Android CI" src="https://github.com/Sumon-Kayal/pocketnode/actions/workflows/build.yml/badge.svg"></a>
  <a href="https://github.com/Sumon-Kayal/pocketnode/releases"><img alt="GitHub releases" src="https://img.shields.io/github/v/release/Sumon-Kayal/pocketnode?include_prereleases"></a>
  <img alt="Android 9–16" src="https://img.shields.io/badge/Android-9%E2%80%9316-3DDC84">
  <img alt="Development status: alpha" src="https://img.shields.io/badge/status-alpha-orange">
  <a href="IGPL1.0%20Licence.md"><img alt="Proposed licence: IGPL 1.0 draft" src="https://img.shields.io/badge/licence-IGPL%201.0%20draft-blue"></a>
</p>

<p align="center">
  <a href="https://github.com/Sumon-Kayal/pocketnode/releases">Releases</a> ·
  <a href="https://github.com/Sumon-Kayal/pocketnode/issues">Report a bug</a> ·
  <a href="https://github.com/Sumon-Kayal/pocketnode/pulls">Contribute</a>
</p>

> [!NOTE]
> PocketNode is in early alpha development (0.1.0-alpha01). The current implementation provides a local static Python HTTP server. Native web servers, public tunnels, AI inference and clustering are planned, not operational.

## Overview

PocketNode is a standalone Android application for self-hosting and repurposing unused smartphones as lightweight edge devices. Its goal is to provide an accessible, graphical alternative to manually configuring a server environment.

No root, Termux or Shizuku is required. The application manages its own runtime and app-specific workspace.

## Features

- Embedded CPython through Chaquopy, serving static files over HTTP on IPv4 loopback.
- Material 3 interface with Home, Servers, AI, Network and Files destinations, adaptive navigation, light/dark/system themes and dynamic colours on Android 12+.
- Foreground service, persistent stop notification, partial CPU wake lock and mandatory battery optimization exemption.
- Configurable non-privileged server port, defaulting to 1999.
- Static website file import through Android's system document picker, with a 100 MiB limit per file.
- App-specific storage, RAM usage, battery temperature, free storage and service uptime.
- Restricted document root, traversal and symlink escape checks, host validation, bounded concurrent connections and disabled directory listings.

## Requirements

| Component | Requirement |
| --- | --- |
| Android | 9–16 (API 28–36; compatibility target, not yet device-certified) |
| CPU architecture | ARM64 (arm64-v8a) or x86_64 |
| Package | com.pocketnode.app |
| UI | Jetpack Compose / Material 3 |
| Runtime | Python 3.13 |
| Root / Termux / Shizuku | Not required |

## Download and installation

Test APKs will be available from [GitHub Actions](https://github.com/Sumon-Kayal/pocketnode/actions) and, when approved for publication, [GitHub Releases](https://github.com/Sumon-Kayal/pocketnode/releases).

1. Download the APK from an approved test release or workflow artifact.
2. Verify the APK checksum against the included SHA256SUMS.txt.
3. Allow installation from the selected source in Android settings, then install the APK.
4. Grant the required battery optimization exemption during setup. On Android 13+, allow notifications for visible hosting controls.

Test APKs are signed with an Android debug certificate and are debuggable. They are not production builds. Different signing keys prevent in-place updates; back up app-specific data before uninstalling. Uninstalling deletes the workspace.

## Getting started

1. Open PocketNode and finish setup.
2. Open Home or Servers and start Python HTTP.
3. Open Network and select **Open website**, or navigate to http://127.0.0.1:1999/ in a browser.
4. Open Files and import trusted website files into projects/www. An imported index.html replaces the sample page; existing files with matching names are replaced.
5. Stop the server from the application or its foreground notification.

## Storage

Project data uses Android's app-specific external files directory, normally:

~~~text
/storage/emulated/0/Android/data/com.pocketnode.app/files/
├── projects/
│   └── www/        # HTTP document root
├── models/
├── config/
├── databases/
├── logs/
├── backups/
└── temp/
~~~

Only projects/www is served by the current HTTP engine. Other directories are not served. Android manages the runtime separately through packaged libraries and internal extraction. These folders do not constitute independent project security sandboxes.

## Architecture

~~~text
Jetpack Compose UI
        |
Android foreground service
        |
Embedded CPython (Chaquopy)
        |
Loopback HTTP server :1999
        |
App-specific website workspace
~~~

## Build from source

Prerequisites: JDK 17, Android SDK platform 36, Android Build Tools 35.0.0, Gradle 8.13 and Python 3.13.

~~~bash
git clone https://github.com/Sumon-Kayal/pocketnode.git
cd pocketnode

python -m unittest discover -s tests -v
gradle --no-daemon :app:assembleDebug :app:lintDebug
~~~

The debug APK is generated at:

~~~text
app/build/outputs/apk/debug/app-debug.apk
~~~

Alternatively, open the project in Android Studio with a compatible Android Gradle Plugin. A Gradle wrapper is not currently committed; generate one locally with gradle wrapper --gradle-version 8.13 if needed.

## Continuous integration and test releases

| Workflow | Trigger | Purpose |
| --- | --- | --- |
| [Android CI](.github/workflows/build.yml) | Push, pull request, manual | Python tests, Android lint, debug APK artifact |
| [Test Release](.github/workflows/test-release.yml) | Manual | Tests, lint, debug signing, signature verification, checksum, optional draft prerelease |

After the test-release workflow is present on the default branch:

1. Open **Actions → Test Release → Run workflow**.
2. Select the branch or tag you want to test.
3. Leave **create_prerelease** unchecked to produce a downloadable artifact only, or enable it to create a draft GitHub prerelease for review.
4. Download the artifact containing the APK, SHA256SUMS.txt and signature.txt. Artifacts expire after seven days.

The workflow uses Android's standard debug signing configuration. Without a configured key secret, a new runner may generate a different debug certificate. For consistent test updates, create a dedicated debug-only keystore locally:

~~~bash
keytool -genkeypair -keystore pocketnode-debug.keystore -storetype JKS \
  -storepass android -keypass android -alias androiddebugkey \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -dname 'CN=Android Debug,O=Android,C=US'

base64 -w 0 pocketnode-debug.keystore
~~~

On systems where base64 does not support -w 0, use base64 < pocketnode-debug.keystore | tr -d '\n'. Add the resulting value to **Settings → Secrets and variables → Actions → New repository secret** as POCKETNODE_DEBUG_KEYSTORE_BASE64. Keep the original keystore backed up privately. Never commit it, print the secret in CI, or reuse a production signing key for testing.

Test releases use unique run-specific tags and target the exact built revision. They remain drafts until a maintainer reviews and publishes them.

## Roadmap

| Capability | Status |
| --- | --- |
| Material 3 UI and app-specific workspace | Implemented, device testing pending |
| Local static Python HTTP server | Implemented, device testing pending |
| Arbitrary Python application execution | Planned |
| LAN access and Cloudflare Tunnel | Planned |
| NGINX and Caddy | Planned |
| llama.cpp and local model management | Planned |
| OpenAI-compatible inference API | Planned |
| Multi-device computing and AI clusters | Planned |
| Boot recovery, crash recovery and thermal protection | Planned |
| Quick Settings tile, widgets and release updater | Planned |

## Security and limitations

- Localhost is not an authentication boundary: other applications on the device can access the server. Never host sensitive information without appropriate protection.
- Import only trusted static files. The current runtime does not execute imported Python scripts.
- Battery exemption and foreground hosting reduce interruptions but do not guarantee uptime. Wake locks increase power consumption.
- App-specific external storage on older Android versions has weaker access protection; keep credentials out of the workspace.
- Unsupported Android devices remain exposed to operating-system vulnerabilities. Do not expose them publicly solely because PocketNode is installed.
- Android compilation, lint and physical-device compatibility must be verified in CI and on target devices; no successful build is claimed here.

Report suspected security vulnerabilities privately to the maintainer using an available private reporting channel. Do not post exploit details in public issues before coordinated disclosure.

## Contributing

Contributions, bug reports and reproducible test results are welcome.

1. Fork the repository and create a focused branch.
2. Make minimal, documented changes and add relevant tests.
3. Run the Python tests and Android build/lint checks.
4. Open a pull request against the upstream repository.

Please include the affected Android version, device architecture, reproduction steps and relevant logs (with credentials removed).

## Licence

PocketNode is exploring the **Indian General Public License (IGPL) 1.0 discussion draft**, version 1.0-draft.4. See [IGPL1.0 Licence.md](IGPL1.0%20Licence.md).

The proposed terms permit commercial use, genuine paid hosting and physical products, prohibit unauthorised paid redistribution of covered APKs and source, and require free Corresponding Source and upstream submission for conveyed modifications and modified external hosted services, including covered production backends operated through intermediaries. Purely internal modifications remain exempt, subject to the corporate and contractor boundaries in the draft. Upstream acceptance is not required. Separate commercial permissions require authority from the relevant rights holders; an ordinary contribution does not grant proprietary relicensing rights.

IGPL is an experimental source-available draft, not an OSI-approved or legally reviewed licence. A final reviewed text, rights-holder consent and third-party compatibility audit are required before production adoption or public release. This README does not grant a final production licence. Third-party components retain their respective licences.

## Acknowledgements

PocketNode is built with Android, Kotlin, Jetpack Compose, Material 3 and Chaquopy/Python. Thanks to the maintainers of the libraries and tools that make Android development possible.

---

<p align="center">Give old Android hardware a new purpose.</p>
