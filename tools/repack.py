#!/usr/bin/env python3
"""Rewrite an APK with its code compressed.

Android Gradle stores the dex files uncompressed in a debug APK, which makes the download far
bigger than it needs to be. This copies every entry unchanged except that classes*.dex is
deflated. The APK must be aligned and signed again afterwards; this script does neither.

Usage: repack.py <in.apk> <out.apk>
"""
import os
import sys
import zipfile

STORE = zipfile.ZIP_STORED
DEFLATE = zipfile.ZIP_DEFLATED


def is_code(name: str) -> bool:
    return name.startswith("classes") and name.endswith(".dex")


def main(argv):
    if len(argv) != 3:
        raise SystemExit(__doc__)
    src, dst = argv[1], argv[2]
    before = os.path.getsize(src)
    with zipfile.ZipFile(src) as zin, zipfile.ZipFile(dst, "w") as zout:
        for entry in zin.infolist():
            data = zin.read(entry.filename)
            method = DEFLATE if (is_code(entry.filename) or entry.compress_type == DEFLATE) else STORE
            info = zipfile.ZipInfo(entry.filename, date_time=entry.date_time)
            info.compress_type = method
            info.external_attr = entry.external_attr
            zout.writestr(info, data)
    after = os.path.getsize(dst)
    print("code compressed: %d bytes -> %d bytes (%.1f MB -> %.1f MB)" % (
        before, after, before / 1048576, after / 1048576))


if __name__ == "__main__":
    main(sys.argv)
