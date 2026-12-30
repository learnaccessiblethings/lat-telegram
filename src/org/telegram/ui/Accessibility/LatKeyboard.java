package org.telegram.ui.Accessibility;

import android.os.SystemClock;

/**
 * The keyboard opens when the person asks for it.
 *
 * Telegram opens the message box whenever a chat is opened, a reply is started or the attach
 * panel closes, which for a screen reader user means the keyboard appears and takes the focus
 * away from what they were reading. The box itself still opens the keyboard on a touch: that
 * touch is the person asking.
 */
public class LatKeyboard {

    private static long allowUntil;

    /** The message box was touched, so the keyboard is wanted for the next two seconds. */
    public static void userAsked() {
        allowUntil = SystemClock.uptimeMillis() + 2000;
    }

    /** True when the layer is on and nobody has asked for the keyboard just now. */
    public static boolean block() {
        return LatSettings.enabled() && SystemClock.uptimeMillis() > allowUntil;
    }
}
