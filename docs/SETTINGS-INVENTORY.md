# LAT Talk settings inventory

Every settings area Telegram 13.4.6 exposes, with our status. Kept current as areas move from
missing to working. "Covered" means an ear test on a real device passed; nothing here is covered yet.

# Part A - Telegram's own settings, version 13.4.6

Ground: `TMessagesProj/src/main/java/org/telegram/ui/SettingsActivity.java` at commit
4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7, with the labels resolved from
`TMessagesProj/src/main/res/values/strings.xml`. The rows are built as
`SettingCell.Factory.of(id, ...)` and each id opens the screen named below (read from the click
handler, lines 913-995).

## A1. The Settings screen itself (25 rows)

| # | Row | Opens | Our status |
|---|---|---|---|
| 1 | Account | `UserInfoActivity` (photo, name, phone, username, bio) | Missing |
| 2 | Chat Settings | `ThemeActivity` (appearance: theme, wallpaper, text size, animations) | Missing |
| 3 | Privacy & Security | `PrivacySettingsActivity` | Missing |
| 5 | Notifications | `NotificationsSettingsActivity` | Missing |
| 6 | Data and Storage | `DataSettingsActivity` | Missing |
| 7 | Chat Folders | `FiltersSetupActivity` | Missing |
| 8 | Devices | `SessionsActivity` (active sessions) | Missing |
| 9 | Power Saving | `LiteModeSettingsActivity` | Missing |
| 10 | Language | `LanguageSelectActivity` | Missing |
| 11 | Telegram Premium | `PremiumPreviewFragment` | Missing |
| 12 | Telegram Stars | `StarsIntroActivity` | Missing |
| 13 | Gram Earnings | `TONIntroActivity` | Missing |
| 15 | Telegram Business | `PremiumPreviewFragment` (business) | Missing |
| 16 | Send a Gift | `GiftRecipientSheet` | Missing |
| 17 | Ask a Question | support dialog | Missing |
| 18 | Telegram FAQ | browser | Missing |
| 19 | Privacy Policy | browser | Missing |
| 20 | Send logs (Debug) | log upload | Missing |
| 21 | Send last logs (Debug) | log upload | Missing |
| 22 | Clear logs (Debug) | file cleanup | Missing |
| 23 | Telegram Features | browser | Missing |
| 25 | Wallet | `WalletActivity` | Missing |
| 90 | LAT accessibility settings | `LatAccessibilityActivity` (ours) | In code |

Row 90 does not exist in Telegram; our patch adds it. Rows 4 and 14 are not used by 13.4.6.

## A2. Sub-areas inside the four big ones

Verified from the activity classes present in the source.

**Privacy & Security (`PrivacySettingsActivity`)**
1. Privacy rules per item - phone number, last seen, profile photo, calls, forwarded messages, groups and channels, voice messages, messages, birthday, gifts
2. Per-rule exceptions - always allow / always share lists (`PrivacyControlActivity`, `PrivacyUsersActivity`)
3. Blocked users
4. Active sessions / Devices (also reachable from row 8)
5. Two-step verification (`TwoStepVerificationActivity`)
6. Passcode lock (`PasscodeActivity`)
7. Auto-delete messages (`AutoDeleteMessagesActivity`)
8. Delete my account if away
9. Sensitive content filter
All: Missing.

**Notifications (`NotificationsSettingsActivity`)**
10. Private chats / groups / channels, each with on-off, sound, vibration, LED, priority, popup
11. In-app notifications
12. Badge counter
13. Calls and stories notification categories
14. Per-chat notifications (`ProfileNotificationsActivity`, `NotificationsCustomSettingsActivity`)
15. Notification sound picker (`NotificationsSoundActivity`)
16. Topic-level notifications in forum groups (`TopicsNotifySettingsFragments`)
All: Missing.

**Data and Storage (`DataSettingsActivity`)**
17. Automatic media download per media type (photos, videos, files, voice, music, GIFs, stickers) per network (mobile, Wi-Fi, roaming)
18. Storage usage and cache clearing
19. Network usage statistics (`DataUsage2Activity`)
20. Save to gallery (`SaveToGallerySettingsActivity`)
21. Proxy (`ProxyListActivity`, `ProxySettingsActivity`)
22. Lite mode / data saving
All: Missing.

**Chat Settings / Appearance (`ThemeActivity`)**
23. Theme and dark mode, chat wallpaper, text size, message corners, animations, chat background for each chat
All: Missing.

## A3. Counts

- Top-level settings rows exposed: **25** (24 Telegram + 1 ours)
- Named sub-areas: **23** (eight privacy, seven notification, six data, one appearance, one folders)
- Total areas counted: **48**
- Ear-tested by anyone: **0**
- In code and waiting for an ear test: **1** (our own accessibility screen)
- Pending: **47**

What "in code" means for our screen: a master switch; two reorder screens (what a chat row says,
what a message says, with Up and Down buttons and per-part on/off); nine behaviour switches - read
a whole message in one swipe, fast drawing, focus the message box on opening a chat, short attach
panel, auto-play the next voice message, sound cues, vibration cues, percentage announcements; and
seven cues (message sent, message received, download finished, download failed, switch changed,
recording started, recording stopped).

---

