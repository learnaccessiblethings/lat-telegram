# blindGram parity checklist

What blindGram advertises, read from their own material on 28 December 2026, marked against our
build. Sources: the Play Store listing (17.6, updated 23 Dec 2026), https://blindgram.me/,
https://blindgram.me/accessibility/ and the blindGram Area manual at https://blindgram.me/docs/.
blindGram for Android is on Telegram 13.4.6, the same base as ours.

# Part B - blindGram parity checklist

Ground: blindGram's own documentation, read on 28 Dec 2026 - the Play Store listing
(https://play.google.com/store/apps/details?id=me.blindgram.messenger, version 17.6, updated
23 Dec 2026), https://blindgram.me/, https://blindgram.me/accessibility/ and the blindGram Area
manual at https://blindgram.me/docs/general/, /docs/messages/, /docs/chats/, /docs/media/,
/docs/assistant/. blindGram is on Telegram 13.4.6 for Android, the same base as ours.

Items that exist only on their Windows, Desktop or iOS builds are listed separately in B6 and are
not part of the Android parity target.

## B1. General - Accessibility (8 items)

| # | Feature | What it does for a blind user | Status |
|---|---|---|---|
| 1 | Master switch | Turns every accessibility change off so the app behaves like ordinary Telegram | In code |
| 2 | Improve text field accessibility | Text fields report their label, value and position more completely | Missing |
| 3 | Don't open the keyboard automatically | The keyboard stays closed until you tap the message box, so focus does not jump | In code (inverse: "put me in the message box" is off by default) |
| 4 | Announce the number of selected items | Says the count as it changes while selecting messages | Missing |
| 5 | Announce when someone joins a voice or video chat | A spoken notice when a participant joins | Missing |
| 6 | Show incoming calls full screen | Full call screen with large Answer and Decline instead of a small banner | Missing |
| 7 | Vibrate when a switch is toggled | A short buzz confirms a switch changed | In code (switch cue exists) |
| 8 | Force Change Language | Applies the chosen language where Telegram would keep the system language | Missing |

## B2. General - Display, content, emoji, privacy, advanced (25 items)

| # | Feature | What it does | Status |
|---|---|---|---|
| 9 | Hide chat and message visuals (fast render) | Rows collapse to a stub, nothing spoken lost, long chats move faster | In code |
| 10 | Hide and stop animated emoji | Stops drawing and animating emoji, saves battery, speeds up chats | Missing |
| 11 | Turn off animations and visual effects | Skips transitions, counters, spoilers, blur, animated stickers | Missing |
| 12 | Announce exact member and view counts | Reads the exact number instead of Telegram's rounded form | Missing |
| 13 | Shamsi (Jalali) calendar | Dates in the Jalali calendar everywhere, including date pickers | Missing (low value for his audience; Persian-market feature) |
| 14 | Hide the gift button | Removes the gift button from profiles, message box and channels | Missing |
| 15 | Hide the search button in channels | Removes it from the channel bottom bar; search stays in the header | Missing |
| 16 | Hide the mute button in channels | Removes the bottom mute button; mute stays in the channel menu | Missing |
| 17 | Hide the emoji, stickers and GIFs button | Frees message-bar space for the text field | Missing |
| 18 | Hide the send-notifications button | Removes notify/silent from the message bar in channels | Missing |
| 19 | Hide the attach media button | Removes both attach buttons from the message bar | Planned (our short attach panel is a first step) |
| 20 | Hide the AI editor button | Removes the AI editor button from the message bar | Missing |
| 21 | Hide the rich editor button | Removes the rich editor button from the message bar | Missing |
| 22 | Hide the send-as button | Removes sender selection from the message bar in groups | Missing |
| 23 | Hide the pinned message bar | Removes the pinned bar at the top of chats | Missing |
| 24 | Emoji Language | Chooses which of fifteen languages emoji names are spoken in | Missing |
| 25 | Speak emoji names in messages | Emoji become spoken names in messages and chat list | Missing |
| 26 | Do not speak emoji names in pickers | Kill switch for emoji names in pickers and reaction rows | Missing |
| 27 | Ghost mode | Stays offline: no read receipts, typing, recording or story-view signals | **Not doing** - Telegram's API terms forbid tampering with read and online status; same reason we skipped it before |
| 28 | Block links opened from other apps | A Telegram link from another app needs confirmation before it opens | Missing |
| 29 | Also block links inside the app | Extends that confirmation to links in messages | Missing |
| 30 | Hide proxy sponsor channel | Removes the sponsored proxy chat from the chat list | Missing |
| 31 | Auto check proxy status | Checks ping and shows it on the Connect Proxy button | Missing |
| 32 | Disable ads | Stops sponsored messages, search results and video overlays from being requested | Missing (worth checking against Telegram's terms before building) |
| 33 | Alternative server address | Switches their licence service to a mirror | Not applicable - we have no licence service |

## B3. Chats (14 items)

| # | Feature | What it does | Status |
|---|---|---|---|
| 34 | Show chat folders as tabs, or as a dialog | Off, one button opens the folder list as a dialog, far quicker than a strip of tabs | Missing |
| 35 | Return to the default folder | Opening the app returns to the folder you were last in | Missing |
| 36 | Show tabs in share instead of categories | Your own folders appear in the share sheet | Missing |
| 37 | Create Default Folders | Creates a starting set of folders | Missing |
| 38 | Always show the search button in the chat list | Search stays a button instead of turning into an input while scrolling | Missing |
| 39 | Show the account switch button | A control for moving between accounts | Missing |
| 40 | Hide stories | Removes the stories row; everything moves into a Stories entry in More options | Missing |
| 41 | Read the whole last message in the chat list | The row reads the full last message, not a short preview | In code |
| 42 | Ordering chats information | A reorder screen with Up and Down buttons, no dragging, for what a row says and in what order | In code |
| 43 | Open chats in preview mode | Chat opens in preview so the header and controls stay in one place | Missing |
| 44 | Open channels normally, not in preview | Exception to the row above | Missing |
| 45 | Show the search button in the chat header | Search reachable directly from the header | Missing |
| 46 | Ask which kind of call | The call button asks Call or Video call instead of dialling | Missing |
| 47 | Pull up to go to the next unread channel | At the end of a channel, keep pulling to reach the next one | Missing |

## B4. Messages (57 Android items)

| # | Feature | What it does | Status |
|---|---|---|---|
| 48 | Keep focus when jumping to a message | The reading cursor does not move when you jump from search or a reply | Missing |
| 49 | Louder incoming message sound | A louder tone for incoming messages | Missing |
| 50 | Louder outgoing message sound | A louder tone for sent messages | Missing |
| 51 | Incoming sound only for the open topic | In forum groups, the tone plays only for the topic you are in | Missing |
| 52 | Announce user status in chat | Speaks typing, recording and online changes in the open chat | Missing |
| 53 | Interrupt the screen reader on new events | Off, the reader finishes its sentence before announcing | Missing |
| 54 | Sound while the other side types or sends | A sound while someone types, records or sends a file | Missing |
| 55 | Shorten search result previews | Search results read a short excerpt around the match | Missing |
| 56 | Delete for both sides by default | "Also delete for everyone" is pre-ticked in the confirmation | Missing |
| 57 | Mark a message in all accounts | One marked-message position across accounts | Missing |
| 58 | Announce the new message count only on the button | An arriving message does not interrupt; the count is read on the button | Missing |
| 59 | Go to bottom moves focus to the newest message | Focus lands on the newest message, including ones that arrived while you were away | Missing |
| 60 | Search navigation buttons at the bottom | Previous and Next sit below Go to bottom | Missing |
| 61 | Keep deleted and edited messages | Deleted messages stay marked, earlier edits kept up to 30 days on the device | Missing |
| 62 | Deleted message filters | Choose chat types and exceptions for kept deletions | Missing |
| 63 | Gather chat search controls at the bottom | Result buttons, date picker and results list in one row | Missing |
| 64 | Edit text to select a quote | An editable copy of the message opens so you can select a part | Missing |
| 65 | Select quotes with check boxes | The message becomes a list of check boxes to pick a part | Missing |
| 66 | Announce the message type | Says Photo, Voice, File and so on before the content | In code |
| 67 | Announce album grouping and position | Says a message is part of an album and where | Missing |
| 68 | Each album attachment is its own stop | Every item of an album is separately focusable | Missing |
| 69 | Announce the channel post author | Reads the signature on a channel post | Missing |
| 70 | Read sender names in private chats | The Sender field in private and secret chats | In code |
| 71 | Read sender names in groups | The Sender field in groups | In code |
| 72 | Omit "you" on your own messages | Your messages read without "you" before them | Missing |
| 73 | Say "Forwarded from" in Saved Messages | Forwarded messages in Saved Messages read the source | Missing |
| 74 | Read sender names in bot chats | Sender in bot chats | In code |
| 75 | Read sender names in channels | Channel names and post signatures | In code |
| 76 | Announce Seen | Reads Seen on eligible outgoing messages | In code (status part) |
| 77 | Announce Not seen | Reads Not seen on messages not yet read | Missing |
| 78 | Sender and read status per chat type | Separate sender speech for private, groups, bots, channels | Missing |
| 79 | Announce the imported message mark | Says a message was imported and who wrote it | Missing |
| 80 | Announce admin and group tags | Reads the role after the sender, also in member lists | Missing |
| 81 | Announce download state of my own messages | Says whether your attachment finished uploading | In code (status part) |
| 82 | Announce file size of voice messages | Reads the size when File size is enabled | Missing |
| 83 | Announce file size of music | Same for music, chat list follows | Missing |
| 84 | Announce file size of videos | Same for videos and round video | Missing |
| 85 | Read position first in voice messages | A playing voice message starts with its position | Missing |
| 86 | Read position first in music | Same, separately | Missing |
| 87 | Music details | Chooses whether title, artist, duration and size are read | Missing |
| 88 | Announce the reply sender before the reply text | Name comes before the quoted text | In code |
| 89 | Replies that quote part of a message | Only the quoted part is read, not the whole original | Missing |
| 90 | Reply announcement modes | Sender and message, sender only, or neither | In code (reply part, no modes) |
| 91 | When a message is not a reply | What the read-replied-to shortcut says | Missing |
| 92 | Announce time without the date | The time alone for today's messages | In code (time part, no date logic) |
| 93 | Show seconds in message times | Reads times with seconds | Missing |
| 94 | Short duration for voice, music and video | Length read as mm:ss rather than long words | Missing |
| 95 | Comments count | Adds the number of comments to a post | Missing |
| 96 | Replies count | Adds the number of replies | Missing |
| 97 | Votes and answers count | Adds poll vote counts | Missing |
| 98 | Reactions count | Adds the number of reactions | In code |
| 99 | Who reacted | Names the single reactor when there is one | Missing |
| 100 | Ordering messages information | One reorder screen for every message detail, with on-off | In code |
| 101 | Message details shortcut | Reads only the end details of the focused message | Missing |
| 102 | Copy the message text | Copies text, caption or transcription of the focused message | In code (screen-reader action, not a keyboard shortcut) |
| 103 | Elements in a message are separate stops | Links, buttons and replies each get their own focus | Missing |
| 104 | Elements in a rich message | Same for bot articles and instant views | Missing |

## B5. Media, attachments, voice, music, video (75 Android items)

| # | Feature | What it does | Status |
|---|---|---|---|
| 105 | Delete downloaded media with the message | Deleting a message removes its file from storage | Missing |
| 106 | Save files with original names | Downloads keep the sender's file name | Missing |
| 107 | Hide the player notification for voice messages | Voice messages stay out of system playback controls | Missing |
| 108 | Download folder | Chooses where downloads go | Missing |
| 109 | Auto-download small attachments | Master switch for automatic downloading | Missing |
| 110 | Don't download stickers automatically | Stickers appear only when you ask | Missing |
| 111 | Don't download GIFs and profile photos automatically | Animations and avatars stay off until opened | Missing |
| 112 | Low data mode | Everything that would download waits until opened | Missing |
| 113 | Save image for a downloaded photo | Save image works for an already-downloaded photo | Missing |
| 114 | Save as for a downloaded photo | Save as… from the message menu | Missing |
| 115 | Play a sound when a download completes | A short sound at the end of a download | In code (download cue) |
| 116 | Fast transfer percentage announcements | Every percentage instead of at most one a second | Missing |
| 117 | Announce only the transfer progress | Only progress while a transfer runs | Missing |
| 118 | Announce transferred and total size | Says how much of how much | Missing |
| 119 | Progress announcements per type | On-off for voice, video, music and files | In code (single switch, no per-type) |
| 120 | Rewind and forward step in percent | One press moves a share of the whole | Missing |
| 121 | Rewind and forward step in seconds | One press moves a fixed number of seconds | Missing |
| 122 | Voice message slider accessibility | The position slider is adjustable by the screen reader | Missing |
| 123 | Voice slider as its own stop | A focus stop for the slider after the playing message | Missing |
| 124 | Music and voice control position | Top, centre or bottom for the mini-player | Missing |
| 125 | Playback time in the top bar | Elapsed and total in the header while playing | Missing |
| 126 | Playback time on the message | Elapsed and total on the playing message | Missing |
| 127 | Raise the bottom player one row | Leaves space under the controls | Missing |
| 128 | Open the attachment menu full screen | The sheet becomes full screen | Missing |
| 129 | Make attachment thumbnails focusable | Each thumbnail is its own stop | Missing |
| 130 | Menu for bot results | Send and play/download/open for an inline bot result | Missing |
| 131 | Enable in-app camera | Telegram's own camera inside the app | Missing |
| 132 | Device sound in the voice recorder | Keeps the device's audio processing while recording | Missing |
| 133 | Voice quality sample rate | 48000 Hz high-quality recording | Missing |
| 134 | Stereo voice messages | Records from both microphones | Missing |
| 135 | Voice effect | Pitch, robot, echo, hall and so on | Missing |
| 136 | Sound when recording starts | A tone confirms recording began | In code (record cue) |
| 137 | Recording start and stop feedback modes | None, speech, sound, or both, chosen separately | Missing |
| 138 | Recording pause and resume feedback | Same four modes for pause and resume | Missing |
| 139 | Recording cancel feedback | Same four modes for cancelling | Missing |
| 140 | Say the Play Once shortcut when recording starts | Reminds you the recording plays once | Missing |
| 141 | Vibrate when recording starts | A short buzz at the start | In code (record cue, vibration) |
| 142 | High vibration intensity when recording starts | A stronger buzz | Missing |
| 143 | Vibrate when the recorder locks | A buzz when hands-free recording starts | Missing |
| 144 | Sound when dictation starts | A tick before dictation listens | Missing |
| 145 | Vibrate when dictation starts | A buzz before dictation listens | Missing |
| 146 | Review a voice message before sending | Recording stops into a review instead of sending at once | Planned (v1 scope: voice notes by tap, not hold) |
| 147 | Voice message and Video message modes on the voice button | A tap on the voice button moves between them | Planned |
| 148 | Dictation mode on the voice button | The voice button dictates instead of recording | Missing |
| 149 | Dictation language list | The language button opens dictation languages | Missing |
| 150 | Enhance button after dictation | Clean-up of dictated text | Missing |
| 151 | Dictated text options | Punctuation and writing style | Missing |
| 152 | Remember voice playback position | A voice message resumes where you stopped | Missing |
| 153 | Close the player when leaving a chat | Going back closes the player | Missing |
| 154 | Announce when the audio player is closed | A spoken confirmation | Missing |
| 155 | Play voice messages in the earpiece | Voice goes to the earpiece | Missing |
| 156 | Auto-download and play the next voice message | The next voice message starts without a gap | In code |
| 157 | Announce speed changes | Says the new playback speed | Missing |
| 158 | Vibrate when a voice message starts | A short buzz on play and pause | Missing |
| 159 | Pause music while recording | Music stops while you record | Missing |
| 160 | Music details naming | Title, artist or both at the top of the Music section | Missing |
| 161 | Remember music playback position | A track resumes where you stopped | Missing |
| 162 | Don't start profile music automatically | The profile music button does not autoplay | Missing |
| 163 | Remove from profile | Removes a track from your profile music | Missing |
| 164 | Add to profile from a music message | Adds a track you received | Missing |
| 165 | Reorder profile music | Moves tracks up and down in your profile list | Missing |
| 166 | Play music in the earpiece | Music goes to the earpiece | Missing |
| 167 | Auto-download and play next music | The next track starts without a gap | Missing |
| 168 | Download videos in original quality | Always the original file | Missing |
| 169 | Keep video speed for all videos | Your chosen speed applies to every video | Missing |
| 170 | Remember video playback position | A video resumes where you stopped | Missing |
| 171 | Keep videos playing with the screen off | Playback continues while the display sleeps | Missing |
| 172 | Do not play videos with the volume buttons | Volume keys never start a video | Missing |
| 173 | Video slider accessibility | The position slider is adjustable by the screen reader | Missing |
| 174 | Video controls in the top bar | Rewind, play and forward in the header | Missing |
| 175 | Video controls at the bottom | Larger controls below the video | Missing |
| 176 | Next and previous buttons in the media viewer | Buttons instead of swiping between items | Missing |
| 177 | Story Next, Previous and Play buttons | Stories stop depending on invisible tap zones | Missing |
| 178 | Semi-transparent player buttons | Lets more of the picture show through | Missing |
| 179 | Repeat short videos | A short clip loops instead of stopping | Missing |

## B6. blindGram's optional AI Assistant (not in our v1 scope)

blindGram ships a second, optional app: text inside images, photo and video descriptions, voice
message transcription, video translation while playing, dictation with offline language models, and
connecting your own AI provider. Our v1 has no assistant. He already has OCR, photo description and
document Q&A in LAT Kit with his own Gemini key, so the honest position is that this is duplicated
work rather than a gap: **Missing, not scheduled**.

## B7. Windows, Desktop and iOS only (not part of Android parity)

blindGram documents many behaviours that exist only on their Windows or Desktop builds - keyboard
shortcuts (Alt+W for message details, Ctrl+C, Alt+E), arrow-key navigation rules, Tab order in
dialogs, slider volume up to 400%, mouse and Applications-key menus, Save to Files on iOS, bot
token sign-in on Windows. 60+ such items appear in their manual. None of them applies to an Android
phone, so they are not counted as gaps. If he ever asks for a Windows build, that is a separate
project on a different codebase.

## B8. Counts for Part B

- Android-relevant items catalogued: **179**
- In code, not ear-tested: **24**
- Planned: **3** (hiding the attach button, review before sending a voice note, and voice/video modes
  on the voice button - the tap-to-record gesture v1 already commits to sits inside the last one)
- Missing: **150**
- Not doing: **1** (Ghost mode, Telegram terms)
- Not applicable: **1** (their licence mirror)
- Windows/Desktop/iOS only, excluded: 60+ (appendix, B7)

---

# Part C - What we add that blindGram does not

1. **Free, with no credits.** blindGram charges credits per day of use (1 credit per day for one to
   three accounts, more from the fourth). We have no licence service, no account lock, no payment.
2. **No server of ours.** Nothing to run, nothing to pay for, no data leaving the phone except
   Telegram's own traffic.
3. **Open source under GPL v2**, published as a patch against upstream, so anyone can audit it and
   the accessibility work can outlive us.
4. **Cheap upstream merges.** Our change is one patch plus one package; when Telegram releases, the
   pin moves one line and the patch is re-tested.
5. **Settings stored on the device only**, in our own preferences file, never on the Telegram account.
6. **An ear-test checklist per screen** (docs/EAR-TEST-CHECKLIST.md) and WCAG 2.2 applied to native
   apps through WCAG2ICT as the written standard, rather than an accessibility claim without a test.

---

# Part D - What to do with this

1. Nothing in Part B marked "In code" has been heard on a phone. The first real deliverable is a
   build that installs and signs in, then a TalkBack pass over the chat list, a chat, and the
   message actions, recorded against the ear-test checklist.
2. The 150 "Missing" items are the honest size of the gap to blindGram. By section they are: 44 message
   detail items, 68 media, player, voice recording and dictation items, 12 chat list and folder
   items, 21 display, emoji, privacy and advanced items, and 5 accessibility-shell items.
3. Three of blindGram's advertised behaviours conflict with Telegram's terms or with a reasonable
   reading of them: Ghost mode (excluded), disabling sponsored messages, and keeping deleted
   messages. The last two should be checked before they are built, not after.
