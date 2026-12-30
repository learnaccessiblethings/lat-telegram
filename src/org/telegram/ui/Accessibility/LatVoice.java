package org.telegram.ui.Accessibility;

import android.os.SystemClock;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.MediaController;

/**
 * A voice note that can be made by ear: a tone when recording starts, and the length so far
 * when it is paused.
 *
 * Without this the only sign that recording began is a screen change, and a pause is silent, so
 * a person cannot tell a paused note from a running one.
 */
public class LatVoice {

    private static long startAt;
    private static long recordedMs;
    private static boolean lastPaused;

    /** Recording just started. */
    public static void started() {
        startAt = SystemClock.uptimeMillis();
        recordedMs = 0;
        lastPaused = false;
    }

    /**
     * Called after every pause or resume. Telegram reaches this from several places, so the
     * announcement is made only when the state really changed.
     */
    public static void toggled() {
        if (!LatSettings.enabled()) {
            return;
        }
        boolean paused;
        try {
            paused = MediaController.getInstance().isRecordingPaused();
        } catch (Throwable ignore) {
            return;
        }
        if (paused == lastPaused) {
            return;
        }
        long now = SystemClock.uptimeMillis();
        if (paused) {
            recordedMs += now - startAt;
        } else {
            startAt = now;
        }
        lastPaused = paused;
        if (!paused) {
            AndroidUtilities.makeAccessibilityAnnouncement("Recording");
            return;
        }
        int seconds = (int) (recordedMs / 1000L);
        String length = seconds == 1 ? "1 second" : seconds + " seconds";
        AndroidUtilities.makeAccessibilityAnnouncement("Paused, " + length + " recorded");
    }
}
