#!/usr/bin/env python3
"""Refuse to build when something we promised is not true.

Run inside the checked-out Telegram tree, after the patches are applied and after the app name
is set, and before Gradle starts. Every check is a fact about the tree, not an opinion: if one
fails the build stops here, in seconds, instead of producing an APK that is wrong in a way
nobody would notice until a phone was holding it.

Usage: preflight.py [tree-root]   (default: .)
Exit code 1 with one line per failed check.
"""
import json
import os
import re
import sys

EXPECTED_PACKAGE_PREFIX = "com.learnaccessiblethings.lat"
EXPECTED_LABEL = os.environ.get("APP_LABEL", "LAT Talk")


def read(path):
    with open(path, encoding="utf-8", errors="replace") as handle:
        return handle.read()


def check_test_backend(root, failures):
    path = os.path.join(root, "TMessagesProj/src/main/java/org/telegram/ui/LoginActivity.java")
    text = read(path)
    if not re.search(r"boolean\s+allowTestBackend\s*=\s*false\s*;", text):
        failures.append("the test server switch is not hard off in LoginActivity")


def check_identity(root, failures):
    props = read(os.path.join(root, "gradle.properties"))
    package = re.search(r"^APP_PACKAGE=(.*)$", props, re.M)
    if not package or not package.group(1).strip().startswith(EXPECTED_PACKAGE_PREFIX):
        failures.append("the package name is not ours: %s" % (package.group(1) if package else "missing"))
    code = re.search(r"^APP_VERSION_CODE=(\d+)$", props, re.M)
    if not code:
        failures.append("the version code is missing from gradle.properties")
    name = re.search(r"^APP_VERSION_NAME=(.*)$", props, re.M)
    if not name or not re.match(r"^\d+\.\d+\.\d+$", name.group(1).strip()):
        failures.append("the version name is not a plain three part version")

    strings = os.path.join(root, "TMessagesProj/src/main/res/values/strings.xml")
    text = read(strings)
    for key in ("AppName", "AppNameBeta"):
        found = re.search(r'<string name="%s">(.*?)</string>' % key, text)
        if not found:
            failures.append("%s is missing from strings.xml" % key)
        elif found.group(1) != EXPECTED_LABEL:
            failures.append("%s reads %r, expected %r" % (key, found.group(1), EXPECTED_LABEL))

    # The version code must move forward, or an install will not replace the last one.
    feed = os.path.join(root, "feed/lat-talk.json")
    if code and os.path.exists(feed):
        try:
            published = int(json.loads(read(feed)).get("code", 0))
        except (ValueError, TypeError):
            published = 0
        if published and int(code.group(1)) <= published:
            failures.append("version code %s is not above the published %d" % (code.group(1), published))


def check_resources(root, failures):
    res = os.path.join(root, "TMessagesProj/src/main/res")
    # 1. every lat_ reference must resolve to a file the patches added
    available = set()
    for folder in os.listdir(res):
        path = os.path.join(res, folder)
        if os.path.isdir(path):
            for entry in os.listdir(path):
                available.add("%s/%s" % (folder.split("-")[0], entry.split(".")[0]))
    for folder in os.listdir(res):
        path = os.path.join(res, folder)
        if not os.path.isdir(path):
            continue
        for entry in os.listdir(path):
            if not entry.endswith(".xml"):
                continue
            text = read(os.path.join(path, entry))
            for kind, name in re.findall(r"@(drawable|mipmap|color)/(lat_[a-z0-9_]+)", text):
                if "%s/%s" % (kind, name) not in available:
                    failures.append("%s/%s points at %s/%s, which does not exist" % (folder, entry, kind, name))
    # 2. none of Telegram's own marks may still be referenced from what we ship
    for folder in os.listdir(res):
        path = os.path.join(res, folder)
        if not os.path.isdir(path):
            continue
        for entry in os.listdir(path):
            if not entry.endswith(".xml"):
                continue
            text = read(os.path.join(path, entry))
            for mark in ("@drawable/telegram_logo", "@drawable/tg_splash", "@drawable/logo_middle"):
                if mark in text:
                    failures.append("%s/%s still uses %s" % (folder, entry, mark))


def check_java_resources(root, failures):
    """Our Java must name the app's resource table fully.

    LatAccessibilityActivity and its neighbours live in org.telegram.ui.Accessibility, while the
    R class lives in org.telegram.messenger. A bare "R.string.something" therefore does not
    compile, and the build discovers it only after Gradle has spent half an hour. This catches it
    in the first few seconds instead. Found the hard way on 29 December 2026.
    """
    folder = os.path.join(root, "TMessagesProj/src/main/java/org/telegram/ui/Accessibility")
    if not os.path.isdir(folder):
        return
    pattern = re.compile(r"(?<![\w.])R\.(string|drawable|mipmap|id|layout|style|color|plurals)\.")
    for entry in sorted(os.listdir(folder)):
        if not entry.endswith(".java"):
            continue
        text = read(os.path.join(folder, entry))
        if pattern.search(text) and "import org.telegram.messenger.R;" not in text:
            failures.append("%s names R without importing it (use org.telegram.messenger.R)" % entry)


def check_no_accessibility_service(root, failures):
    manifest = read(os.path.join(root, "TMessagesProj/src/main/AndroidManifest.xml"))
    if "BIND_ACCESSIBILITY_SERVICE" in manifest:
        failures.append("the manifest requests the accessibility service permission")


def main(argv):
    root = argv[1] if len(argv) > 1 else "."
    failures = []
    check_test_backend(root, failures)
    check_identity(root, failures)
    check_resources(root, failures)
    check_java_resources(root, failures)
    check_no_accessibility_service(root, failures)
    if failures:
        for line in failures:
            print("::error::preflight: " + line)
        return 1
    print("preflight: all checks passed")
    return 0


if __name__ == "__main__":
    sys.exit(main(sys.argv))
