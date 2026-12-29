# The unofficial-client notice, and branding

## The notice

One string, edited in one place: `lat_unofficial_notice` in
`TMessagesProj/src/main/res/values/strings.xml`.

> LAT Talk uses the Telegram API. It is an unofficial client and is not affiliated with Telegram.

A short form, `lat_unofficial_notice_short`:

> Unofficial client. Not affiliated with Telegram.

It appears twice, where a person meets it: at the bottom of the first welcome page, in the short
form, and at the top of our own accessibility settings screen, in the full form. Aji asked for the
wording; if he changes it, change the two strings and nothing else.

This exists because Telegram's API Terms of Service require a third-party client to say that it
uses the Telegram API and is part of that ecosystem.

## Branding rules from the same terms

- The app title must not contain the word Telegram unless it is preceded by "Unofficial".
  `LAT Talk` is fine.
- Telegram's logo must not be used as our icon, and must not appear as ours anywhere.
- Ghost mode and any tampering with read or last-seen status are refused. Not built, not planned.
- Sponsored messages in channels must be supported and not hidden, filtered or reordered. We only
  prefix the spoken description with the word "Sponsored"; the post itself is untouched.

## What we replaced

Adaptive icon (`mipmap-anydpi-v26/ic_launcher.xml`, `ic_launcher_round.xml`) pointing at our own
`lat_icon_*` drawables; the five legacy launcher PNGs at every density, normal and round; the
launch splash (`windowSplashScreenAnimatedIcon` in `values-v31` and `values-night`); the
notification icon (`lat_notify`); the stories placeholder; the notification text that used to say
Telegram. After the branding patch there is no reference anywhere to `telegram_logo`, `tg_splash`
or `logo_middle`, and the pre-flight check enforces that.

The icon itself: a dark navy rounded square with a white speech bubble carrying three vertical
bars. Generated PNGs are made from `icon512.png` with PIL, downscaled with LANCZOS, the round
variants masked with an ellipse.
