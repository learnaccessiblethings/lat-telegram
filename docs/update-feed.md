# The update feed (Taaza)

`feed/lat-talk.json` is written by the build's last step and read by the app once a day.

```json
{
  "app": "lat-talk",
  "code": 4,
  "name": "0.1.3",
  "url": "https://github.com/learnaccessiblethings/lat-telegram/releases/download/v0.1.3-build-15/LAT-Talk-0.1.3.apk",
  "size": 119401191,
  "sha256": "afcaef0b4bf1cb8082c7f53445effbb4f3a6b28ba146b1e5167a077225a7212b",
  "notes": "..."
}
```

- `code` is compared with `APP_VERSION_CODE` from `gradle.properties`. The device shows Telegram's
  offset version code (49 for our 4); the feed carries ours.
- The app downloads to its own cache, checks the sha256, and only then offers to install. It never
  installs by itself; Android would not allow it.
- `notes` is the text shown in the prompt, taken from `feed/whats-new.txt`.
- The whole path is behind `LatBuild.SIDELOAD_ONLY`.

## Version code offset

Telegram's Gradle adds a constant to `APP_VERSION_CODE` when it writes the manifest. Do not try to
make the two numbers equal. The pre-flight check compares `APP_VERSION_CODE` with the feed's
`code`, which is the comparison the app itself makes.
