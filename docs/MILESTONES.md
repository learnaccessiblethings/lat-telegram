# Milestones

The order of work, and what each milestone claims. A milestone is done when its screens have passed
the ear test on a phone, not when the code lands. Counts come from BLINDGRAM-PARITY.md and
SETTINGS-INVENTORY.md.

## M0. A build that installs, and can sign in - DONE (28 Dec 2026)

- Upstream pinned to Telegram 13.4.6 (commit 4a0740dc), patch applies cleanly.
- The build carries our own api_id and api_hash, so sign-in can complete. Before this, every build
  carried Telegram's sample id and could never sign in.
- The app is signed with our own key (SHA-256 f8daa682...), so later builds upgrade in place.
- The home screen says LAT Talk, not Telegram.
- The APK is named LAT-Talk-0.1.apk and published on the release page.

Not in M0, and not claimed: anything heard on a phone. test-build-9 is the first build that could
work; nobody has run it.

## M1. The four screens he tests first

Sign in, chat list, reading a chat, sending text and voice notes. This is what FIRST-TEST.md covers.
The work here is fixing what his ear test finds, not adding features.

## M2. The message speaks properly (44 items missing)

Everything in the parity list's message-detail group that is still missing: album grouping and
position, each album attachment as its own stop, channel post author, admin and group tags, file
sizes for voice, music and video, position first for voice and music, music details, reply modes,
time without the date and seconds, short durations, comments, replies, votes and reactions counts,
who reacted, message details shortcut, elements inside a message and inside a rich message, and the
per-chat-type sender switches.

Most of this is one place in our code: the announcement builder and the parts list. It is the
highest value per hour, because it is what he hears all day.

## M3. Media, voice recording and playback (68 items missing)

The adjustable voice-message slider, the video slider, rewind and forward steps, transfer progress
in full, download folder and low data mode, remember playback position, play next, voice recording
feedback modes, voice effects, dictation, and the story buttons. This is the largest group and the
one where Telegram's own controls are least usable by ear.

## M4. Chat list, folders and search (12 items missing)

Folders as a dialog instead of a tab strip, the always-visible search button, the account switch
button, hiding stories, chat previews, and the chat search controls at the bottom.

## M5. Display, emoji and the remaining settings (21 items missing)

Hiding buttons that only make sense visually (gift, emoji, attach, send-as, AI editor, rich editor),
animated emoji, animations, exact counts, emoji speech, and the settings areas from the inventory
that are still untouched: account, appearance, privacy and security, notifications, data and
storage, devices, power saving, language, premium and the rest.

## Always, on every build

- No accessibility risk: the master switch off makes the app ordinary Telegram.
- Reader settings and speech settings stay in separate groups, and no setting appears twice.
- Where Telegram's own setting is the problem, we fix the control rather than adding a screen that
  talks around it. Nine such fixes are listed in SETTINGS-INVENTORY.md.
- A documentation-only commit does not fire a build.
