# LAT Talk — start here

LAT Talk is an accessible Telegram client for Mohammed Ehtesham, who is blind and uses a screen
reader. It is Telegram's own Android app, patched by us, not a client written from nothing.
Package `com.learnaccessiblethings.lat.beta`, label `LAT Talk`, own keystore, distributed as a
download link (sideload), never from a store yet.

Read these in order: this file, `build-and-release.md`, `patches.md`, `known-gaps.md`.
The rest are reference.

## The rule that outranks everything

Nothing is "done" because it builds. Every feature needs an ear test on Mohammed's phone, with
TalkBack and with Commentary (Jieshuo), before anyone calls it working. As of 29 December 2026,
version 0.1.3 exists and **not one feature has been ear tested**.

## Layout

```
patches/order.txt            the patches to apply, in order, one per line
patches/lat-accessibility.patch   our reading of the chat list and messages, settings screen,
                                  cues, actions, the unofficial-client notice, the Sponsored
                                  prefix, LatBuild.SIDELOAD_ONLY
patches/lat-branding.patch        name, icons (adaptive and the five legacy PNGs), splash,
                                  stories placeholder, notification icon, notice strings
patches/lat-rnnoise.patch         noise cleaner on voice recording, rumble filter, settings row
patches/lat-taaza.patch           the daily update check (LatUpdate), behind LatBuild.SIDELOAD_ONLY
patches/lat-chatlist.patch        chat list slice one (folders dialog). NOT in order.txt yet.
attic/                            parked work, never shipped (the speed control)
tools/preflight.py           build gate: refuses a build that breaks a promise
tools/repack.py              compresses the dex; parked, see known-gaps.md
tools/proguard-lat.pro       R8 keeps for the release build; not wired in yet
feed/whats-new.txt           the words shown in the update prompt
docs/                        this documentation
.github/workflows/build.yml  the only way a build is made
```

## How a build happens

1. `patches/order.txt` is applied, in order, to Telegram's source pinned at commit
   `4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7` (13.4.6 / 7421).
2. The app name is set from the workflow's `APP_LABEL`.
3. `tools/preflight.py` runs. It stops the build when the test-server switch is on, when the
   package or label is not ours, when the version code has not moved past the published one,
   when a `lat_*` drawable is referenced but missing, when a Telegram logo is still referenced,
   when the manifest asks for the accessibility service, or when our Java names `R` without
   importing it.
4. Gradle builds the debug APK, which is what a test APK is.
5. The APK is published as a release, and `feed/lat-talk.json` is updated.

Only a build can tell you the code compiles. The pre-flight check cannot, and that gap has cost a
fifty-minute build before.

## State on 29 December 2026

Version 0.1.3, release `v0.1.3-build-15`, 119,401,191 bytes, sha256
`afcaef0b4bf1cb8082c7f53445effbb4f3a6b28ba146b1e5167a077225a7212b`, feed code 4.
Nothing ear tested.
