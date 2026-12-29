# Links and phone numbers in message text

Settled with Aji on 28 December 2026. Build as its own block, after the three-day test.

## The rule

The message reads exactly as written. Nothing is stripped, skipped, shortened or moved. A link
in the middle of a sentence is spoken there, in place, and a phone number is spoken in place.

After the message, swiping forward reaches action stops, one per important item, in the order
the items appear. Each stop announces the action, then which one it is, then the full content:

- "Open link, one of three, example dot com slash notice"
- "Open link, two of three, example dot com slash other"
- "Call this number, nine one zero zero zero zero zero zero zero zero"

This is Aji's decision, given at 00:15 on 29 December 2026, and it replaces an earlier one that
dropped the address at the stop. His reason: with several links, "one of three" does not tell him
which one he is opening, and he needs the address to decide. The address is therefore heard twice,
once inside the sentence and once at the stop, and he accepts that. Identification beats brevity.
For a number the same applies: he hears the number before he calls it.

The same actions also appear in the message menu, so they are reachable without swiping.

A phone number never dials itself. It opens the dialer with the number filled in and waits for
him to confirm.

## Why it needs a virtual hierarchy

The platform does not produce a focus stop for a link. Google's own guidance (Android
Accessibility Help, "Clickable links") says a link made with URLSpan or Linkify is spoken with a
chime and then listed in the TalkBack local context menu under Links. That is a menu entry, not
a stop. TalkBack 15.1 adds double-tap on a link inside text and link actions, again inside the
message, not as a separate stop.

A custom view can present itself as a set of separate stops through a virtual view hierarchy.
The AndroidX helper for this is androidx.customview.widget.ExploreByTouchHelper: it provides
virtual children with their own bounds, labels and actions, and manages accessibility focus.
Our message cell is one custom drawn view, so the virtual children live there, with bounds taken
from the cell's text layout. This is contained inside the cell.

## Risks

- Commentary (Jieshuo) has its own element model and does not reliably detect links inside
  ordinary text. If it ignores virtual children, the standard actions still reach him, which is
  why the actions are not optional. Settle this on his phone with both screen readers.
- For ordinary TextViews outside the chat (settings, dialogs, update notes), apply
  ViewCompat.enableAccessibleClickableSpanSupport so links are reachable back to Android 8.

## Not yet done

Nothing built. Design only. Every claim about how a screen reader behaves on the device is
unverified until it is heard on his phone.
