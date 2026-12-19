# lat-telegram

A screen-reader-first Telegram client for blind and low vision users, by Learn Accessible Things.

Unofficial. It uses the Telegram API and is part of the Telegram ecosystem; it is not made by
Telegram and is not affiliated with Telegram.

## State: early, and nothing has been tested on a device yet

What exists today is the accessibility layer written against Telegram's official Android source
(version 13.4.6) and the build plumbing to compile it. It has not been compiled yet, and it has
never been installed on a phone. The first build on GitHub Actions is the first real test.

What is written:
- `src/org/telegram/ui/Accessibility/` - the accessibility layer: settings, the ordered spoken
  description of a chat row and of a message, screen reader actions on a message, sound and
  vibration cues, and the settings screen.
- `patches/0001-lat-accessibility.patch` - the same work as a patch against Telegram's source,
  including the edits to `DialogCell`, `ChatMessageCell`, `SettingsActivity`, the manifest and
  the Gradle files (package name, Android 9 floor, ABI choice).
- `.github/workflows/build.yml` - the build. A debug build needs no secrets; a release build
  needs the keystore, the Firebase config and the Telegram api credentials as repository secrets.
- `docs/` - the design in plain words, the ear-test checklist every screen has to pass, the fork
  changes and the build notes.

## What it aims at

Every screen usable by ear with TalkBack, built against WCAG 2.2 as applied to native apps
(WCAG2ICT and WCAG2Mobile). Android 9 (API 28) and newer, targeting API 36.

Nothing is described as working until it has run on a phone and passed the ear test.

## Applying the patch and building

```bash
git clone --recursive --shallow-submodules https://github.com/DrKLO/Telegram.git telegram
cd telegram
git apply /path/to/0001-lat-accessibility.patch
cp -r /path/to/src/org/telegram/ui/Accessibility TMessagesProj/src/main/java/org/telegram/ui/
```

Then follow `BUILD.md`: JDK 17, Android SDK 36, build-tools 36.0.0, NDK 27.2.12479018,
CMake 3.22.1, a `google-services.json`, and the api credentials in `BuildVars.java`.

A debug build:

```bash
./gradlew :TMessagesProj_App:assembleAfatDebug -PABIS=arm64-v8a
```

## Licence

A derivative of Telegram for Android, which is licensed under the GNU General Public License v2.
This repository is published under the same licence.
