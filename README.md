# Replica Island 1.4 — buildable source

This repository is the original Replica Island game (version 1.4, versionCode 14), not a remake.

The link `https://github.com/replica-island/ReplicaIsland` does not exist (HTTP 404). The source used here is the public Apache-2.0 tree at [masokotanga/ReplicaIsland](https://github.com/masokotanga/ReplicaIsland), commit `c5b96785167503f63b4f3dbd4e382daec16ee22e`, which matches the final 2010 market release described in `README.TXT`: all original Java, art, dialog, level layouts, collision data, and sound.

Authors: Chris Pruett and Genki Mine. License: Apache 2.0 (`COPYING`).

## What was changed, and why

The game code, levels, characters, menus, controls, graphics, and sounds were not redesigned. The 2010 Eclipse/Ant project (`target=android-8`) cannot be installed on current Android and cannot be built by current Android Gradle Plugin. Only these build/compatibility changes were made:

| Change | Why |
| --- | --- |
| Gradle build (`build.gradle`, wrapper, GitHub Actions) | Produces a real signed APK on free GitHub-hosted runners. |
| `minSdk` 21, `targetSdk` 34, `compileSdk` 34 | Android 14 blocks installs of apps targeting below 23. Android 15 blocks targets below 24. Target 34 keeps the original fullscreen window behavior (Android 15 forces edge-to-edge at target 35). |
| `android:debuggable` removed from the manifest | Android Gradle Plugin rejects that attribute. Debug/release is set by the build type. |
| `android:exported` on every activity | Required for `targetSdk` 31 and above. The launcher is still `MainMenuActivity`. |
| Leading `.` on activity class names | aapt2 does not accept the old unqualified names (`AndouKun`). The classes were not renamed. |
| `configChanges` also lists screen size | On modern Android a landscape-locked activity is still restarted on size changes unless this is declared. That restart would drop the player out of a level. |
| `ReplicaIslandApplication` | Hides the status and navigation bars so the original fullscreen picture is kept. It does not run gameplay code. |
| Release signing key in `signing/` | The APK has to be signed to install. This is a new key created for this rebuild. It is not a personal password. The store password and key password are both `replicaisland`. Because the keystore is in this public repository, that password is not a secret. Do not reuse it anywhere else. |

Original files kept in place: `src/`, `res/`, `tools/`, `README.TXT`, `COPYING`, Eclipse `.project` / `.classpath`. The 2010 Eclipse import this tree is based on does not contain an `Android.mk`.

## What this build does not prove

- It has not been played on a physical Android phone from this environment. The APK is a valid, signed Android package and contains the original 22 `.ogg` sounds, 60 `.bin` data files (including collision), 1 `.mid`, the level/dialog XML, and the original Java game classes.
- There is no original Play Store APK in the source tree, so a byte-for-byte comparison with the 2010 binary is not possible.
- `smallScreens` is still `false`, as in the original manifest.
- The original analytics endpoint was already disabled in source (`EventReporter.REPORT_SERVER = null`).
- OpenGL ES 1.0 is unchanged. Some very new GPUs can be flaky with ES 1.0; that was not device-tested here.

## Install

Download the signed APK from the release:

[ReplicaIsland-1.4-release.apk](https://github.com/Bamigboyeqqudus1-source/ReplicaIsland/releases/download/v1.4-rebuild/ReplicaIsland-1.4-release.apk)

Release page: [v1.4-rebuild](https://github.com/Bamigboyeqqudus1-source/ReplicaIsland/releases/tag/v1.4-rebuild)

An iPhone cannot install an Android APK. Download the APK, then move it to an Android phone (Files, Drive, or a cable) and open it there. You may need to allow installation from the browser or files app. This signature is not the original author's signature, so it will not update an old Play Store install. Uninstall any older copy of `com.replica.replicaisland` first.

Package: `com.replica.replicaisland`  
Version: `1.4` (14)
