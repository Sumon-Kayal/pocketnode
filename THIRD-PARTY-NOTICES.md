# Third-party licence notices

## Scope

PocketNode's original application source code and project-authored build and test code are licensed under GPL-3.0-only. Third-party components are not relicensed by PocketNode. They remain subject to their upstream licences, copyright notices and any other applicable terms.

This is a preliminary inventory of the declared dependencies and relevant tools, not a complete legal audit of the resolved dependency graph or the contents of a built APK.

## Runtime and application dependencies

| Component | Declared version | Upstream licence | Licence reference |
| --- | --- | --- | --- |
| AndroidX Compose BOM | 2025.05.01 | Apache-2.0 (version alignment metadata) | [AndroidX](https://github.com/androidx/androidx/blob/androidx-main/LICENSE.txt) |
| Jetpack Compose Material 3 | Compose BOM-managed | Apache-2.0 | [AndroidX](https://github.com/androidx/androidx) |
| Compose Material Icons Extended | Compose BOM-managed | Apache-2.0 | [AndroidX](https://github.com/androidx/androidx) |
| AndroidX Activity Compose | 1.10.1 | Apache-2.0 | [AndroidX](https://github.com/androidx/androidx) |
| AndroidX Core KTX | 1.16.0 | Apache-2.0 | [AndroidX](https://github.com/androidx/androidx) |
| AndroidX Lifecycle Runtime Compose | 2.9.0 | Apache-2.0 | [AndroidX](https://github.com/androidx/androidx) |
| Kotlin runtime and standard library | Kotlin plugin 2.1.21; resolve actual runtime version at build time | Apache-2.0, with applicable third-party notices | [Kotlin](https://github.com/JetBrains/kotlin/blob/master/license/LICENSE.txt) |
| Chaquopy | 17.2.0 | MIT (Chaquopy itself) | [Chaquopy](https://github.com/chaquo/chaquopy/blob/master/LICENSE.txt) |
| CPython and Python standard library | 3.13, patch version determined by runtime | Python Software Foundation License Version 2 and applicable incorporated-software licences | [Python 3.13 history and licence](https://docs.python.org/3.13/license.html) |

## Build-time tools

The Android Gradle Plugin (8.11.1), Kotlin and Compose compiler plugins (2.1.21), Gradle and Android SDK tooling retain their own terms. The upstream AndroidX, Kotlin and Gradle open-source projects use Apache-2.0. Android SDK distributions and other tools may have separate applicable terms. Use of a tool to build PocketNode does not automatically relicense the tool or all of its outputs.

## Distribution obligations

Before distributing an APK or other binary:

- Inspect the actual resolved Gradle dependencies, embedded Python runtime, native libraries, transitive dependencies and packaged resources for their licence terms.
- Preserve applicable copyright, licence, attribution and NOTICE files and provide them with the distribution as required by the respective licences.
- Check compatibility with GPLv3 for the actual combined work. Apache-2.0 is compatible with GPLv3; the Python project also identifies current Python releases as GPL-compatible. Compatibility does not change the original licences of those components.
- Make complete Corresponding Source available as required by GPLv3, including relevant source, build and installation materials and any non-exempt components for which source is required.
- Do not assume every dependency qualifies as a GPLv3 System Library. This notice is not a special linking exception.
- Do not add unverified licence declarations for planned engines or AI components until they are actually integrated.

## References

- [GNU GPL version 3](LICENSE.md)
- [Apache Software Foundation: Apache-2.0 and GPL compatibility](https://www.apache.org/licenses/GPL-compatibility.html)
- [Python licence and incorporated software notices](https://docs.python.org/3.13/license.html)
- [Chaquopy licensing](https://chaquo.com/chaquopy/license/)

All third-party rights remain with their respective rights holders.
