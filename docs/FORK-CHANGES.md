# Fork changes: what we edit in Telegram's source

Base: `https://github.com/DrKLO/Telegram` (official Android source, GPL v2), branch `master`,
current `APP_VERSION_NAME=13.4.6`, `APP_VERSION_CODE=7421`.

Keep every change small, in its own commit, so an upstream merge stays cheap.

## 1. Identity (gradle.properties)

```
APP_PACKAGE=com.learnaccessiblethings.lat
APP_VERSION_NAME=0.1.0
APP_VERSION_CODE=1
```

`APP_PACKAGE` drives the application id and the Firebase app. Changing it changes the
install identity: our app installs alongside official Telegram and blindGram.

## 2. Android floor (two files)

`TMessagesProj_App/build.gradle`, in `defaultConfig`:

```
minSdk 28          // was 23 - Android 9 floor, his call
targetSdk 36       // unchanged, Play requires API 36 since 31 Aug 2026
```

`TMessagesProj/build.gradle`, in `defaultConfig`:

```
minSdk 28          // was 23
externalNativeBuild { cmake { arguments '-DANDROID_STL=c++_static', '-DANDROID_PLATFORM=android-28' } }
```

Native code is compiled against API 28 to match. Nothing in Telegram's source needs a
higher floor; `minSdk 23` was its own choice, and every API it uses above 23 is guarded.

## 3. ABI control (TMessagesProj_App/build.gradle)

Both flavors (`afat`, `bundleAfat`) hardcode all four ABIs. Make it a build property so a
test build can be one ABI and a release build can be all four:

```groovy
// top of the file
def latAbis = (findProperty("ABIS") ?: "armeabi-v7a,arm64-v8a,x86,x86_64").split(",") as List

// inside each flavor's ndk block
ndk { abiFilters(*latAbis) }
```

## 4. Credentials at build time (never in git)

`TMessagesProj/src/main/java/org/telegram/messenger/BuildVars.java` ships Telegram's sample
`APP_ID = 4` and its `APP_HASH`. Telegram limits that id on the server side
(`API_ID_PUBLISHED_FLOOD` for real users), so the release build rewrites both lines from
CI secrets before compiling. The repository keeps the sample values; the build replaces them.

## 5. Signing

The repo carries a dummy `TMessagesProj/config/release.keystore` for reproducible builds.
Our real keystore and its three passwords come from CI secrets. The keystore never enters git,
and `gradle.properties` in the repo keeps the dummy values only.

## 6. Accessibility layer

New package: `TMessagesProj/src/main/java/org/telegram/ui/Accessibility/`

- `LatAccessibilitySettings.java` - the stored preferences (what is announced, in what order)
- `LatAnnouncer.java` - builds the spoken string for a chat row and for a message
- `LatActions.java` - custom accessibility actions attached to message and chat views
- `LatCues.java` - sound and vibration cues
- `LatAccessibilityActivity.java` - the settings screen, reachable from Settings and from
  the main menu

Hooks into existing views are one-line calls (`LatAnnouncer.describe(...)` in the chat row
and message binders, `LatActions.attach(...)` in the message cell), so an upstream merge
touches few lines.
