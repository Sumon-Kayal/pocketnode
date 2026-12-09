# PocketNode — 0.1.0-alpha01

A standalone Android server and future AI node. Android 9–16 (API 28–36), ARM64 and x86_64. No root, Termux or Shizuku.

## Implemented in this source drop

- Kotlin / Jetpack Compose / Material 3 with five navigation destinations, system/light/dark themes, Android 12+ dynamic colors and navigation rail on wide displays.
- Mandatory system battery optimization exemption before entering the dashboard, app-specific workspace initialization, foreground hosting service, stop notification action and partial wake lock.
- Embedded CPython via Chaquopy; real static HTTP GET/HEAD serving on IPv4 loopback, configurable port (1999 default), no directory listing, path confinement, connection limit and host validation. No execution of imported scripts yet.
- File import through Android's document picker, flat website directory, 100 MiB per-file limit, replace existing file by name. Only the designated projects/www directory is served. Other workspace folders are not served.
- Device-wide RAM usage, battery temperature, free storage and service uptime. No fabricated CPU metrics.
- GitHub Actions debug APK build and lint, plus host Python tests.

## Build

Use JDK 17, Python 3.13, Android SDK platform 36 and Gradle 8.13. Open the folder in Android Studio with a compatible AGP version or run `gradle :app:assembleDebug`. A Gradle wrapper is not bundled: generate it with `gradle wrapper --gradle-version 8.13` and commit the wrapper files. The CI workflow provisions Gradle directly. Install the generated debug APK on a compatible ARM64 or x86_64 device. No release signing keys are included.

## Try it

1. Grant battery exemption using the Android system dialog; optionally grant notification permission under Settings (Android 13+).
2. Start Python from Home or Servers.
3. Go to Network and open `http://127.0.0.1:1999/` in a browser.
4. Import a trusted HTML or asset file in Files. An imported index.html replaces the sample page.
5. Stop the service from the app or its notification.

Storage: `getExternalFilesDir(null)`, normally `/storage/emulated/0/Android/data/com.pocketnode.app/files/`. The Python runtime itself uses Android-supported packaged libraries and internal runtime extraction. Android removes app-specific data on uninstall. This is not a separate security sandbox per project.

## Verification and limitations

Host Python tests: `python -m unittest discover -s tests -v`. Android SDK and Gradle are unavailable in the authoring environment, so the APK has not been compiled or device-tested. The workflow has not yet run. The UI labels incomplete features as planned. No public/LAN access, arbitrary Python script execution, NGINX, Caddy, cloudflared, llama.cpp, boot/crash recovery, thermal shutdown, signed releases, widgets or distributed computing are implemented. Localhost is accessible to other apps on the phone; do not host secrets. Only import trusted static files. Android can stop services despite exemptions; a wake lock increases power consumption. Android 9/10 external app-specific files have weaker access protection than newer Android versions. No secrets should be stored there. An EOL OS is not secured by this app.

The app name and package are provisional.

## Licensing (discussion draft)

PocketNode is exploring the **Indian General Public License (IGPL) 1.0 discussion draft**, version `1.0-draft.2`. See [IGPL1.0 Licence.md](IGPL1.0%20Licence.md) for the revised proposed text.

This draft is experimental, is not an approved or legally reviewed licence, and should not be relied upon for production distribution. A legally reviewed final licence and dependency compatibility review are required before public releases. This notice does not grant a final production licence.

Under the proposed terms, commercial use and genuine paid hosting and support services are permitted, but resale or monetized redistribution of original or modified APKs and covered source requires separate written authorization from the relevant rights holders. Corresponding source must be made available at no charge upon conveyance, and distributed modifications must be submitted to the upstream project. The proposed licence is source-available, not OSI-approved open source. Wholly private modifications are exempt from the contribution requirement. Upstream acceptance is not required. The official upstream repository and contribution channel must be designated before final adoption.

Third-party components retain their own licences; the proposed IGPL applies only to material expressly covered by its rights holders.
