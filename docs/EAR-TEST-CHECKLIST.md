# Ear test: the checklist

Every screen gets this before it is called working. Automatic checks run first on every build;
they catch missing names, small targets and bad contrast, but they cannot tell us whether a
screen makes sense by ear. Only this can.

States for each screen: **not started**, **automatic pass**, **ear tested**.

## The twelve steps, for every screen

1. **Where am I.** Open the screen. Without exploring, does it say what screen this is and
   where it sits?
2. **Everything speaks.** Swipe through every element from top to bottom. Each one says a name,
   a role and its state. Nothing says only "button", "image" or nothing at all.
3. **Nothing twice.** No element repeats the one before it, and no label is read twice.
4. **Order.** The reading order is the order the screen is used in, not the order it was drawn.
5. **No hidden actions.** Every action reachable by swipe or long press has a button, a menu
   item, or a screen reader action. Nothing important is gesture only.
6. **The actions menu.** Open it on the main item. It lists the right actions for that item, in
   a sensible order, each with a name.
7. **It says what happened.** After acting - send, delete, download, copy, mute - the app says
   so. Silence after an action is a failure.
8. **Back.** Press back. It says where it landed.
9. **Focus survives.** Turn TalkBack off and on while on the screen. Focus is still somewhere
   sensible, not at the top of the app.
10. **Big text and contrast.** Largest font, display size, and high contrast on: nothing is cut
    off, nothing overlaps, everything still reads.
11. **Live content.** New messages arrive while the reader is talking: nothing crashes, nothing
    interrupts mid-sentence, and the new message is announced once.
12. **The real task.** Do the thing the screen exists for, start to finish, with the screen off
    and the phone in one hand. If that takes more than a few swipes of hunting, the screen fails
    even if all the steps above passed.

## Screen inventory

Fill the state in as each is done. This list is the honest answer to "how much is finished".

| Screen | Automatic | Ear tested | Notes |
| --- | --- | --- | --- |
| Login: phone number | not started | | |
| Login: code | not started | | code may arrive in the official app, not SMS |
| Login: two-step password | not started | | |
| Chat list | not started | | our ordered description is wired here |
| Chat list: folders / filters | not started | | |
| Chat: reading messages | not started | | our message description is wired here |
| Chat: sending text | not started | | |
| Chat: voice note record and send | not started | | beep before and after is wired |
| Chat: reply | not started | | |
| Chat: forward | not started | | |
| Chat: delete and edit | not started | | |
| Chat: attach panel | not started | | short panel switch exists |
| Chat: media viewing and playback | not started | | |
| Notifications: read and reply | not started | | |
| Contacts | not started | | |
| Search | not started | | |
| Settings (all sections) | not started | | |
| Accessibility settings (ours) | not started | | built from plain Android views |
| Calls: incoming, outgoing, in-call | not started | | |
| Stories | not started | | |
| Groups: admin tools | not started | | |

## What a failure looks like in the report

Not "the screen works". The exact element and the exact words: "In the chat list, the second row
says 'button' and nothing else", or "after sending, it says nothing for four seconds". That is
what gets fixed.
