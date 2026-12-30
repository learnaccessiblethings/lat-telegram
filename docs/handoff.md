# Handoff, 30 December 2026, build 16

Version 0.1.4, code 5. `patches/lat-reading.patch` is the only new work; everything before it
is unchanged.

## What build 16 changes

The finding that shaped it: Telegram's own `Cells/ChatMessageAccessibilityNodeProvider` builds the
message sentence and overwrote the text our patch set on the cell, so build 15 read Telegram's
sentence and our message order and message parts never applied. The chat list was ours, the chat
was Telegram's. `lat-reading.patch` makes our sentence the one that survives, which is what turns
the ordering screens into something a person can hear.

- Message sentence: ours wins (`ChatMessageAccessibilityNodeProvider`, HOST_VIEW_ID branch).
- Emoji spoken by name from a built-in table of 178 common emoji, English or Hindi
  (`Accessibility/LatEmoji.java`, switch in the settings screen). Anything outside the table stays
  the character it is.
- Link stops on every Android version, each saying "Open link 1 of 3, <address>". The sentence
  keeps the visible words too; that was his decision on 28 December.
- The quoted part of a reply is no longer in the sentence, because Telegram already gives it its
  own stop.
- The chat row reads the whole last message instead of the part that fits one drawn line.
- Folders: one header button opens the list as a dialog; the tab strip is hidden.
- The stories row is not shown.
- Message box: send button labelled "Send message"; the hint names the person being replied to;
  the keyboard opens on a touch of the box, not on its own.
- Recording: a tone when it starts, and "Paused, N seconds recorded" on pause.
- A double tap with TalkBack on a text message opens the message menu, so no long press.

Everything is behind the one master switch (`LatSettings.enabled()`, on by default). With it off,
every guard returns before doing anything and the app behaves like ordinary Telegram.

## Deliberately not done

- Review-before-send for voice notes. The recording UI is about 600 lines of customised touch
  handling; a wrong edit breaks recording entirely. It needs a run that reads that flow properly.
- The position slider: stock Telegram already adjusts it.
- A raw single-finger tap for the menu, without TalkBack. TalkBack's double tap covers the case.

## Next

Ear-test build 16. Then the review-before-send panel, and the Firebase question from the 29
December handoff, which is still the one that decides whether this app can replace Telegram.
