# Our own keep rules, on top of Telegram's own TMessagesProj/proguard-rules.pro.
#
# The reason this file is short is worth stating: Telegram's rules already keep the whole TDLib
# bridge. They contain "-keep class org.telegram.tgnet.** { *; }", the voip package, the SQLite
# wrapper and the widget bridge, which are the surfaces the native code reaches by name. A long
# list of our own would mostly repeat them, and a repeated rule is one that drifts out of step.
#
# So this file holds only what is ours, plus the two classes the native code looks up by name
# that Telegram's rules do not name. Everything here was read out of the JNI sources with
# FindClass, not guessed.

# 1. Our own code, by name, so a crash report or a support call names a real class.
-keep class org.telegram.ui.Accessibility.** { *; }

# 2. Looked up by name from native code (FindClass in the jni sources) and not named in
#    Telegram's rules. If R8 renames either, the call fails at runtime, in the wallet screen and
#    nowhere else, which is exactly the kind of fault that survives a quick test.
-keep class org.telegram.ui.Wallet.WalletEngine2 { *; }
-keep class org.telegram.ui.Wallet.WalletEngine2$* { *; }

# 3. Anything the manifest names is kept automatically by R8, so our settings screen and the
#    update receiver need no rule. Listed here as a fact to check, not a rule to add: if a class
#    is ever started only by reflection, it needs its own line above.

# What proves this worked, on the first release build, in this order:
#   install, start, sign in, open a chat, send a text message, send a voice message, play it,
#   receive a call while the app is open, and receive a message notification while it is closed.
# The bridge faults we are guarding against do not appear on the first screen; they appear at
# the first native call, which is why the order starts with signing in and ends with a call.
