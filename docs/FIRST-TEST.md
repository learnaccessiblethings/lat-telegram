# First test on his phone

The first build he installs, and the shortest path that tells us whether it is real. Four screens,
one sitting, about fifteen minutes. Everything here is done with TalkBack on and the screen off
where possible.

Before he starts: the build is signed with our own key, so it installs beside his Telegram and does
not touch it. His Telegram account is not modified by installing it.

## 1. Install (2 minutes)

1. Open the release link on the phone.
2. Download `LAT-Talk-0.1.apk`.
3. Open it. Android asks whether to allow installing unknown apps from Chrome or Files. Allow it.
4. Install, then Open.

What he should hear: the app opens on the phone number screen and TalkBack says what that screen is.

If it refuses to install: ask what the exact message says. A parse error means the download was cut
short; a signature error means a copy of the app is already installed with a different key.

## 2. Sign in (5 minutes)

1. The phone number field. Type +919703630192 and continue.
2. Telegram sends the code inside his existing Telegram app, from the Telegram service account, not
   by SMS. He reads that five digit code into the code field.
3. If he has two-step verification, the password screen comes next.
4. He lands on the chat list.

What to report, word for word:

- Does the phone number screen say what it wants, or does it read "edit box" and nothing else?
- After the code is accepted, does it say where he has landed?
- Does anything on the way ask for something he cannot give by ear?

If sign-in fails with a server error rather than a wrong-code error, stop and say so: that would mean
the build is not carrying our api_id, which is a build problem, not his.

## 3. Chat list (3 minutes)

Swipe slowly from the top of the screen to the bottom, one row at a time.

What he should hear for each chat, in this order by default: the kind of chat (group, channel, bot),
the name, whether it is muted, whether it is online, unread count, mentions, who wrote the last
message, the last message, then the time.

What to report:

- Does each row read as one sentence, or does it repeat itself?
- Is the last message read in full or cut short?
- Does an unread count get read before the message it belongs to, and does that make sense?
- Are any rows silent when focused?

## 4. Open a chat and read (3 minutes)

Open the first chat. Then swipe through five messages.

What he should hear for each message: sender, time, type of message if it is not text, the text,
whether it is a reply, edited, its status, and its reactions.

What to report:

- Does a long message read all the way through, or stop mid-way?
- Does it read the sender on his own messages in a private chat, where the sender is obvious?
- On a voice note, does it say the length in a way that makes sense?
- Open the message actions on one message: does the menu open, and is every item named?

## 5. Send (2 minutes)

1. Type a short message and send it. He should hear a confirmation and the message should appear
   with its status read as sent.
2. Record a voice note by tapping the microphone, speaking, then stopping. Send it.
3. Send one more message with TalkBack reading the message he just sent.

What to report:

- After sending, does it say anything at all?
- Does the message box keep focus, or does focus jump somewhere unexpected?
- On the voice note: was there a sound at the start and at the end of recording, and did the send
  confirm itself?

## 6. What to send back

Voice notes are fine, in any order, and he does not need to be polite about it. The most useful
report is one line per problem with the exact words he heard: "in the chat list, the third row says
button and nothing else", "after sending it was quiet for four seconds".

Anything he does not report, I will treat as untested rather than working.

## What is deliberately not in this first test

Calls, stories, groups admin, media playback, search, contacts, notifications while the app is
closed, and the settings screens. They are in the twelve-step checklist in EAR-TEST-CHECKLIST.md and
will come in later builds, in that order.
