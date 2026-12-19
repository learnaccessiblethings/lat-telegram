# lat-telegram

## What this is

An accessible Telegram app for Android, made for blind and low vision people who use a screen
reader. Every screen is meant to be usable by ear with TalkBack. It is built from Telegram's own
open-source Android app, so it has all of Telegram's features, with the reading, the announcements
and the actions rebuilt for screen reader use.

Unofficial. It uses the Telegram API and is part of the Telegram ecosystem. It is not made by
Telegram and is not affiliated with Telegram.

**It is early, and nothing has been tested on a phone yet.** The first build has not even been
installed. Treat any download here as a test, not as something to rely on.

## How to get it

1. Open the releases page: **https://github.com/learnaccessiblethings/lat-telegram/releases**
2. Open the newest release. Its title says whether it is a test build.
3. Under "Assets" at the bottom of the release, there is one file ending in `.apk`. Download it.
4. Open the downloaded file. Android will ask whether to allow installing unknown apps from the
   app you opened it with (Chrome, or Files). Allow it, then tap Install.
5. It installs as a separate app and sits beside ordinary Telegram; it does not replace it.

If a release says "not tested on a phone yet", that is exactly what it means.

## What is in this repository

This repository holds our own work only, not Telegram's source. Each build fetches Telegram's
source, applies our patch, copies our files in, and compiles.

- `src/org/telegram/ui/Accessibility/` - the accessibility layer: the settings, the ordered
  spoken description of a chat row and of a message, the screen reader actions on a message,
  the sound and vibration cues, and the settings screen.
- `patches/0001-lat-accessibility.patch` - the whole change as a patch against Telegram 13.4.6,
  including the edits to Telegram's own files and the build settings.
- `.github/workflows/build.yml` - the build. A test build needs no secrets; a signed release
  needs the keystore, the Firebase config and the Telegram api credentials as repository secrets.
- `docs/` - the design in plain words, the ear-test checklist every screen must pass, the fork
  changes, and the build notes.

## For developers

```bash
git clone --recursive --shallow-submodules https://github.com/DrKLO/Telegram.git telegram
cd telegram
git apply /path/to/0001-lat-accessibility.patch
cp -r /path/to/src/org/telegram/ui/Accessibility TMessagesProj/src/main/java/org/telegram/ui/
./gradlew :TMessagesProj_App:assembleAfatDebug -PABIS=arm64-v8a
```

Requirements and the rest are in `BUILD.md`: JDK 17, Android SDK 36, build-tools 36.0.0,
NDK 27.2.12479018, CMake 3.22.1, a `google-services.json`, and the api credentials in
`BuildVars.java`.

Target: Android 9 (API 28) and newer, targeting API 36, built against WCAG 2.2 as applied to
native apps (WCAG2ICT and WCAG2Mobile).

## Licence

A derivative of Telegram for Android, which is licensed under the GNU General Public License v2.
This repository is published under the same licence.
