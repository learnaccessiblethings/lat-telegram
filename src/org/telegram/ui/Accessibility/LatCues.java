package org.telegram.ui.Accessibility;

import android.content.Context;
import android.media.AudioManager;
import android.media.ToneGenerator;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;

import org.telegram.messenger.ApplicationLoader;

/**
 * Short sound and vibration cues, so an action that produced no speech still says it landed.
 *
 * All of it is off when the master switch or the individual cue is off. Nothing here holds a
 * ToneGenerator open: each cue builds, plays and releases, which is cheap enough at this rate
 * and avoids a stuck tone when the app is backgrounded.
 */
public class LatCues {

    private static void tone(int type, int durationMs) {
        if (!LatSettings.enabled() || !LatSettings.soundCues()) {
            return;
        }
        ToneGenerator generator = null;
        try {
            generator = new ToneGenerator(AudioManager.STREAM_NOTIFICATION, 60);
            generator.startTone(type, durationMs);
        } catch (Throwable ignore) {
        } finally {
            if (generator != null) {
                final ToneGenerator toRelease = generator;
                new android.os.Handler(android.os.Looper.getMainLooper())
                        .postDelayed(toRelease::release, durationMs + 120L);
            }
        }
    }

    private static void vibrate(long ms) {
        if (!LatSettings.enabled() || !LatSettings.vibrationCues()) {
            return;
        }
        try {
            Vibrator vibrator = (Vibrator) ApplicationLoader.applicationContext.getSystemService(Context.VIBRATOR_SERVICE);
            if (vibrator == null || !vibrator.hasVibrator()) {
                return;
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE));
            }
        } catch (Throwable ignore) {
        }
    }

    public static void messageSent() {
        tone(ToneGenerator.TONE_PROP_ACK, 60);
    }

    public static void messageReceived() {
        tone(ToneGenerator.TONE_PROP_BEEP, 80);
        vibrate(30);
    }

    public static void downloadFinished() {
        tone(ToneGenerator.TONE_PROP_ACK, 60);
    }

    public static void downloadFailed() {
        tone(ToneGenerator.TONE_PROP_NACK, 90);
        vibrate(60);
    }

    /** A tap that changed a switch: a short buzz so the person knows it registered. */
    public static void switchChanged(View view) {
        vibrate(20);
        if (view != null) {
            view.performHapticFeedback(android.view.HapticFeedbackConstants.CLOCK_TICK);
        }
    }

    /** Voice recording boundaries. */
    public static void recordStart() {
        tone(ToneGenerator.TONE_PROP_BEEP2, 50);
    }

    public static void recordStop() {
        tone(ToneGenerator.TONE_PROP_BEEP, 50);
    }
}
