# What he is getting: the accessibility layer, in plain words

Everything Telegram does, with every screen made to be used by ear.

## The settings, in one place

A new section in Settings, and also in the main menu, called **Accessibility**. Everything in it
lives on his phone only and changes nothing on his Telegram account. There is one switch at the
top to turn the whole layer off, so the app behaves like ordinary Telegram if he ever wants that.

### 1. What I hear in the chat list

He picks what is spoken for each chat row, and the order. Each of these can be on or off and
moved up or down:

- the person or group name
- the last message, shortened
- the time or date
- how many unread messages
- muted or pinned state
- whether it is a group, channel or bot

So he can choose to hear "Asha, three unread, nine forty" and nothing else, or the full row.
The list also says where he is: "chat 4 of 57".

### 2. What I hear in a chat

The same control, for each message. Each part can be turned on, off, and reordered:

- who sent it
- the time
- the message type (text, photo, voice, file, sticker, link)
- the text, read in one go instead of piece by piece
- reply context ("in reply to your message about the ticket")
- delivery state (sending, sent, delivered, read)
- reactions and their count
- forwarded-from, and edited marks

When he opens a chat, the app says which chat, how many unread, and puts him on the newest
unread message instead of the newest message.

### 3. Actions

Every action on a message is reachable two ways: by one tap on the message, and from TalkBack's
own actions menu. Both lists can be reordered, and he can hide actions he never uses.

Actions covered: reply, forward, forward without the original sender's name, copy, copy text
only, edit, delete, delete for both, react, save to saved messages, share, download, play or
pause, seek forward and back, speed up and slow down, go to the replied message, pin, mark read
or unread, select, and message info.

Nothing that needs a swipe is only a swipe. Reply-by-swipe, for example, also has a button and an
action, because a person who cannot see the row cannot aim a swipe. This is also what WCAG 2.2
asks for: no function may depend on a dragging movement.

### 4. Sounds and vibration

Each of these can be turned on or off:

- a sound when a message arrives, and a different one when his own message is sent
- a sound when a download finishes, and when it fails
- a short vibration when a switch changes, so he knows the tap landed
- a beep before and after recording a voice note
- an optional announcement of download and upload percentage every ten percent, in the chat only

### 5. Speed and quiet

- **Fast render**: the app stops drawing chat rows. Nothing spoken is lost, long chats move faster,
  and the phone uses less battery.
- **One-swipe message reading**: the whole message in one swipe, instead of TalkBack splitting it
  into pieces.
- **No auto-play** of the next voice message.
- **Simple attach panel**: hides the instant camera and the recommended row, so the panel is a
  short list instead of a grid.
- **Focus the message box** when he enters a chat, with a switch to turn that off.
- **Announce typing and online state** only when he asks, not on every message.

### 6. The extras the two reference apps added, which we keep

- Chat list filter button: channels, groups, bots, chats, secret chats.
- Up to ten accounts, with a quick switch between them, and bot-token login without a phone number.
- Online state shown in the chat list instead of only inside a chat.
- Audio controls with real buttons: back ten percent, forward ten percent, slower, faster,
  from 0.3x to 3x.
- Copy and paste in the message box's own context menu.
- Optional offline help: reading text inside a picture, and turning a voice message into text.

### 7. What we do not copy

blindGram's "ghost mode" and TeleLight's "legal ghost mode" both stop read receipts or online
status from being sent. Telegram's API terms forbid that, and a client that does it risks losing
API access for the account behind it. We leave it out.

## How we prove a screen is done

Two gates, every time, before anyone says a screen works.

**Gate one, automatic.** On every build: Android's accessibility test framework and lint check
every screen for elements with no spoken name, touch targets under 48dp, missing headings, and
text that fails contrast. A screen that fails does not ship.

**Gate two, by ear, on his phone.** A fixed script per screen, with TalkBack on:

1. Open the screen. Does it say where he is, without needing to explore?
2. Swipe through every element. Does each one say a name, a role and a state, and nothing twice?
3. Is there anything that says only "button", or nothing at all?
4. Is the reading order the order the screen works in?
5. Can every action be reached without a swipe or a long press?
6. Does the actions menu open, and does it list the right actions for this item?
7. After acting, does the app say what happened ("sent", "deleted", "downloaded")?
8. Press back. Does it say where he landed?
9. Turn TalkBack off and on again mid-screen: is the focus still somewhere sensible?
10. Large font and high contrast on: is anything cut off or unreadable?
11. With the screen reader reading, does new content arriving interrupt or crash anything?
12. Only then, mark the screen done.

A checklist of every screen carries three states: not started, automatic pass, ear tested. That
list is the honest answer to "is it done", and it is what I report from.

## What "everything" honestly means

Telegram has hundreds of screens. The full feature set comes with the fork on day one, but being
usable by ear comes screen by screen. Order of work: login, chat list, chat, compose, voice notes,
notifications, calls, then media, settings, stories, admin tools, bots and the rest. The app will
be usable for daily messaging long before the last screen is marked done, and the checklist will
say exactly which ones are not.
