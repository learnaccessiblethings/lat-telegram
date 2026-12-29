# Handoff, 29 December 2026, 09:00

## Where the app is

Version 0.1.3 is published and verified on the file itself: release `v0.1.3-build-15`, 119,401,191
bytes, sha256 `afcaef0b4bf1cb8082c7f53445effbb4f3a6b28ba146b1e5167a077225a7212b`, package
`com.learnaccessiblethings.lat.beta`, versionName 0.1.3, versionCode 49 on the device, label
`LAT Talk`, arm64-v8a, feed code 4. Mohammed has the link.

It is Telegram's app with four patches: our reading of the chat list and of each message with
ordering screens, our own name and icons and splash, a noise cleaner on recorded voice notes, and
a daily update check behind the sideload flag. Sponsored channel posts are spoken with the word
"Sponsored" before them and are otherwise untouched.

**Not one feature has been ear tested.** Everything above is verified as a file, not as an
experience.

## What the three-day test must answer first

1. **Does a call arrive while the app is closed?** This is the question, because of the
   placeholder Firebase config: with no push, a call or a message may never arrive when the app
   is not running, which makes the app unusable as a replacement for Telegram however good the
   screens are. If the answer is no, a real Firebase project is the next work, not a feature.
2. Can he answer or decline a call by ear once it does arrive.
3. Does the chat list read once, in his own order, and does a voice note record and play back
   with the noise cleaner on.
4. Does the update check (Taaza in settings) show a true sentence and do nothing else.

## What I would do next, in order

1. Read the ear-test notes and fix what he actually heard, before adding anything.
2. The links-and-numbers block, designed and settled with Aji (see `links-and-numbers.md`):
   the message reads exactly as written, then action stops follow it, each saying the action,
   which one it is, and the full address or number. Never dials by itself.
3. The real Firebase project, if the call question comes back as "no calls arrive", because
   everything else is decoration until the phone can reach him.

## Things that will bite a fresh agent

- Only a build tells you the code compiles. The pre-flight check does not.
- A staged file is not a staged decision: if a change is parked, delete it from the file, do not
  leave it waiting in the working copy. That mistake nearly shipped the compression step.
- The token needs Contents, Actions and Workflows. Without Actions the dispatch fails silently;
  without Workflows any change under `.github/workflows` is refused.
- The build takes about fifty minutes. Report a failure before fixing it.
- Delete the token file from the sandbox as soon as the work is done.
