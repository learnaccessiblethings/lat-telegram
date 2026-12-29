# Known gaps, 29 December 2026

Written to be read before anyone promises something.

## 1. No push, so no notifications and probably no incoming calls

Every build writes a placeholder Firebase config with a fake project number and a fake key, only
so the Gradle plugin will run. The consequence, which nobody should discover on the phone:

- no message notification when the app is not running
- an incoming call while the app is not running will most likely never arrive

This is the thing that decides whether the app can replace Telegram for Mohammed. The fix is a
real Firebase project, which is one file and a Google account decision. Not started.

## 2. Nothing is ear tested

Not one feature has been heard on a phone. The three-day test is the only source of truth.

## 3. Calls

The full Telegram call stack is present (VoIPService, the incoming-call screen, call log, group
calls), so a call *can* be presented. Whether that screen is usable with a screen reader is
unknown, and it is the highest-risk screen in the app.

## 4. APK size

119 MB, because the dex is stored uncompressed and this is a debug build. Measured breakdown:
code 75 MB, native libraries 22.8 MB as shipped (57 MB unpacked), assets 6.7 MB, resources 3.5 MB,
sounds and animations 2.5 MB as shipped.

- `tools/repack.py` compresses the dex: 119 MB becomes about 69.6 MB, but installed size grows by
  roughly 26 MB because Android must unpack the code. **Parked by decision**, not a win.
- The honest lever is a release build with R8, which cuts both download and installed size. Not
  tested, because R8 can break the JNI bridge quietly.

## 5. Debug build

The published APK is a debug build. It carries debug-only UI and Telegram's sample label paths,
and it is unoptimised. A release build is a separate, tested step.

## 6. Chat list slice one is built but not shipped

`patches/lat-chatlist.patch` (folders as a dialog, last folder remembered) is not in
`order.txt`. Six items were deferred with reasons: search button, stories row, account switch,
header search, call-or-video, pull-to-next-unread (to become an action).

## 7. The five smoothness fixes are not built

Cache the row sentence keyed to its content; speak once; one stop per row with extras as actions;
leave the focused row alone; cache settings in memory.

## 8. The pre-flight check cannot compile

It checks facts about files. A compile error still costs a full build to find.
