# Building it

## Why CI and not a local machine

The fork needs JDK 17, Android SDK 36, build-tools 36.0.0, NDK 27.2.12479018 and CMake 3.22.1,
and `gradle.properties` asks Gradle for `-Xmx8g`. Telegram compiles native libraries for calls,
WebRTC, ffmpeg, boringssl and SQLite for each ABI. A public GitHub repository gets a free
4 vCPU / 16 GB runner with the Android SDK preinstalled and no build-minute cap, which is the
only build machine available to us that can do this.

## How the build is arranged

This repository holds our work only - the accessibility layer and a patch against Telegram's
official Android source. Each build clones that source fresh, applies `patches/0001-lat-accessibility.patch`,
copies `src/org/telegram/ui/Accessibility/` into it, and compiles. Nothing of Telegram's own code
is stored here, so the repository stays small and tracking upstream is one line: `UPSTREAM_REF`
in the workflow.

## The workflow

`.github/workflows/build.yml`, two jobs:

- **debug** - runs on every push. Uses the dummy keystore and dummy `google-services.json`
  that Telegram's repo already contains, so it needs no secrets. Its purpose is to prove the
  toolchain and to give us an installable APK.
- **release** - manual only (`workflow_dispatch`, `release: true`). Needs the secrets below,
  signs with our keystore, uploads the APK and creates a GitHub Release with a stable link.

Both jobs install SDK 36, build-tools 36.0.0, CMake 3.22.1 and NDK 27.2.12479018 explicitly,
because the runner image moves and Telegram pins exact versions.

## Firebase config

Telegram's app module runs the Google Services plugin, which refuses to build without a client
entry for our own package name (`com.learnaccessiblethings.lat`, and `.beta` for debug builds).
The file shipped in Telegram's source only covers Telegram's packages, so the build writes its
own: a placeholder for test builds, and the real Firebase config from a secret for a release
build. Push notifications do not work with the placeholder; that is the only thing it costs.

The file belongs at `TMessagesProj_App/google-services.json`, which is where the plugin looks.

## Secrets (repository settings, never in git)

| Secret | What it is |
| --- | --- |
| `KEYSTORE_BASE64` | `base64 -w0 release.keystore` |
| `RELEASE_STORE_PASSWORD` | keystore password |
| `RELEASE_KEY_ALIAS` | key alias |
| `RELEASE_KEY_PASSWORD` | key password |
| `GOOGLE_SERVICES_JSON` | contents of `google-services.json` |
| `API_ID` | Telegram api_id |
| `API_HASH` | Telegram api_hash |

## First run: what to expect

- The first debug build is the real test. Expect failures on the first attempt: Telegram's
  native build is sensitive to NDK and CMake versions, and the workflow above pins what the
  project asks for but has not been run yet.
- Build time on a 4 vCPU runner: roughly 60-120 minutes for one ABI, longer for four. The job
  limit is 6 hours.
- Start with `arm64-v8a` only, which is his phone. Add `armeabi-v7a` for older phones and
  `x86_64` only if we ever want emulators.
- The debug APK installs as a separate app (`applicationIdSuffix ".beta"`), so it can sit
  beside official Telegram and blindGram while we test.

## Delivery to him

A GitHub Release asset is a plain download link that works with a screen reader, and it keeps
the same URL shape for every build. That replaces the Drive folder we use for LAT Kit.
