# Build and release

## Trigger a build

The workflow is `workflow_dispatch` only; a push does not build.

```bash
curl -X POST \
  -H "Authorization: Bearer $TOKEN" \
  -H "Accept: application/vnd.github+json" \
  https://api.github.com/repos/learnaccessiblethings/lat-telegram/actions/workflows/build.yml/dispatches \
  -d '{"ref":"main"}'
```

`/workspace/land.sh <token-file>` does the whole thing: clone, copy the staged files in, commit,
push, dispatch.

## Token

A fine-grained GitHub token lives in the vault as the login **GitHub lat-telegram token**,
username `x-access-token`, scoped to `learnaccessiblethings/lat-telegram` only, with Contents,
Actions and Workflows read and write. It expires 28 March 2027.

It is used only through a private file:

```bash
tools vault write-file --name "GitHub lat-telegram token" --key password --return-channel telegram
# -> {"path": "..."}   mode 0600, in the workspace box
```

Read it inside the command that needs it, never print it, and delete the file when the work is
done. The vault re-checks access on every call.

Without Workflows permission, changes under `.github/workflows` are refused. Without Actions
permission the dispatch fails. Both are on the current token.

## Signing

The release keystore is in the repository secrets, not in the tree: `KEYSTORE_BASE64` is decoded
into `telegram/TMessagesProj/config/release.keystore` by the workflow, and
`RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS`, `RELEASE_KEY_PASSWORD` are written into
`telegram/gradle.properties`. The keystore itself is held by the app's owner, backed up offline,
and its passwords are in the vault. An update must always be signed with the same key or it will
not install over the previous version.

## Verify a published APK

```bash
curl -sSL -H "Authorization: Bearer $TOKEN" -H "Accept: application/octet-stream" \
  https://api.github.com/repos/learnaccessiblethings/lat-telegram/releases/assets/<ASSET_ID> \
  -o /downloads/LAT-Talk-<version>.apk
/tmp/bt34/android-14/aapt2 dump badging /downloads/LAT-Talk-<version>.apk | head -4
sha256sum /downloads/LAT-Talk-<version>.apk
```

Check: package `com.learnaccessiblethings.lat.beta`, versionName, label `LAT Talk`, native-code
`arm64-v8a`, size, and that the sha256 matches `feed/lat-talk.json`.

## Version numbers

`gradle.properties` carries `APP_VERSION_CODE` and `APP_VERSION_NAME`. Telegram's build adds its
own offset to the code, so `APP_VERSION_CODE=4` ships as versionCode 49 on the device. The feed
carries our number (4), and that is what the app compares. The code must always increase, and the
pre-flight check enforces it against the published feed.
