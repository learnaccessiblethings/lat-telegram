# Sideload switch and R8 keeps

## One switch for everything sideload-only

`org.telegram.ui.Accessibility.LatBuild.SIDELOAD_ONLY` is `true` in the builds we publish as a
download link. It guards the whole update path: `LatUpdate.onAppResume` returns immediately when
it is false, and the Taaza settings row is not added at all. Set it to `false` for a store build
and nothing else needs to change.

Anything added later that a store forbids goes behind the same flag, so removing it stays one
edit rather than a hunt.

## R8 keeps

`tools/proguard-lat.pro` is a draft, not wired into the build. It is short on purpose: Telegram's
own `TMessagesProj/proguard-rules.pro` already keeps the whole TDLib bridge
(`-keep class org.telegram.tgnet.** { *; }`), the voip package, the SQLite wrapper and the widget
bridge. Our additions are our own `org.telegram.ui.Accessibility` package, and two wallet classes
the native code looks up by name that Telegram's rules do not name.

The list was built by reading the JNI sources for `FindClass` calls, not from memory. If a class
is ever reached only by reflection, it needs its own line.

## If a release build is ever tried

It must pass, in this order, before it becomes the build Mohammed holds:

1. installs over the previous version
2. starts
3. signs in
4. opens a chat
5. sends a text message
6. sends a voice message
7. plays it back
8. receives a call with the app open
9. receives a message notification with the app closed

The faults R8 causes do not appear on the first screen; they appear at the first native call,
which is why the order starts at signing in and ends with a call.
