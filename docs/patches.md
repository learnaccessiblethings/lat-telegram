# The patches

Every change we make is a patch against Telegram's own source, pinned at
`4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7`. `patches/order.txt` lists them; the order matters
because later patches touch files earlier ones created.

| patch | what it does |
| --- | --- |
| `lat-accessibility.patch` | chat list and message sentences with ordering screens, the settings screen (`LatAccessibilityActivity`), cues (`LatCues`), message actions, the unofficial-client notice, the `Sponsored` prefix on sponsored channel posts, `LatBuild.SIDELOAD_ONLY` |
| `lat-branding.patch` | name, our adaptive icon and the five legacy launcher PNGs (normal and round), launch splash, stories placeholder, notification icon, notice strings, Telegram's own marks removed |
| `lat-rnnoise.patch` | RNNoise on recordings (BSD-3, already compiled into Telegram), an 85 Hz rumble filter before it, a settings row |
| `lat-taaza.patch` | `LatUpdate`: one check a day against `feed/lat-talk.json`, download, sha256 check, install prompt. Guarded by `LatBuild.SIDELOAD_ONLY` |
| `lat-reading.patch` | the message sentence wins over Telegram's own, emoji by name, link stops with the address, the whole last message in a chat row, folders as a dialog, no stories row, the message box and the recording cues |

## Regenerating a patch

Work in a git worktree at the commit the patch applies on top of, apply the patch, make the
change, then:

```bash
git add -A && git diff --binary --cached > patches/lat-<name>.patch
```

Use `--binary` whenever images change; the branding patch carries ten PNGs.

## Verifying the chain applies

```bash
git worktree add -f /tmp/chk 4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7
cd /tmp/chk
for f in accessibility branding rnnoise taaza; do git apply --check /path/patches/lat-$f.patch && git apply /path/patches/lat-$f.patch; done
```

A patch that applies is not a patch that compiles. Only the build says that.
