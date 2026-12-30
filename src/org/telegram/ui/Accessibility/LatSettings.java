package org.telegram.ui.Accessibility;

import android.content.Context;
import android.content.SharedPreferences;

import org.telegram.messenger.ApplicationLoader;

/**
 * Stored accessibility preferences for the LAT build.
 *
 * Everything lives in this app's own SharedPreferences: nothing here changes the Telegram
 * account, and the whole layer can be switched off with one flag so the app behaves like
 * ordinary Telegram.
 */
public class LatSettings {

    private static final String PREFS = "lat_accessibility";

    private static SharedPreferences p() {
        return ApplicationLoader.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    /* ---------- master switch ---------- */

    public static boolean enabled() {
        return p().getBoolean("enabled", true);
    }

    public static void setEnabled(boolean v) {
        p().edit().putBoolean("enabled", v).apply();
    }

    /* ---------- spoken order ---------- */

    public static String order(String key, String def) {
        return p().getString("order_" + key, def);
    }

    public static void setOrder(String key, String value) {
        p().edit().putString("order_" + key, value).apply();
    }

    public static boolean part(String key, boolean def) {
        return p().getBoolean("part_" + key, def);
    }

    public static void setPart(String key, boolean v) {
        p().edit().putBoolean("part_" + key, v).apply();
    }

    /* ---------- behaviour switches ---------- */

    public static boolean oneSwipeMessage() {
        return p().getBoolean("one_swipe", true);
    }

    public static void setOneSwipeMessage(boolean v) {
        p().edit().putBoolean("one_swipe", v).apply();
    }

    public static boolean fastRender() {
        return p().getBoolean("fast_render", false);
    }

    public static void setFastRender(boolean v) {
        p().edit().putBoolean("fast_render", v).apply();
    }

    public static boolean soundCues() {
        return p().getBoolean("cues_sound", true);
    }

    public static void setSoundCues(boolean v) {
        p().edit().putBoolean("cues_sound", v).apply();
    }

    public static boolean vibrationCues() {
        return p().getBoolean("cues_vibrate", true);
    }

    public static void setVibrationCues(boolean v) {
        p().edit().putBoolean("cues_vibrate", v).apply();
    }

    public static boolean percentAnnouncements() {
        return p().getBoolean("percent", false);
    }

    public static void setPercentAnnouncements(boolean v) {
        p().edit().putBoolean("percent", v).apply();
    }

    public static boolean autoFocusInput() {
        return p().getBoolean("focus_input", false);
    }

    public static void setAutoFocusInput(boolean v) {
        p().edit().putBoolean("focus_input", v).apply();
    }

    public static boolean hideInstantCamera() {
        return p().getBoolean("simple_attach", false);
    }

    public static void setHideInstantCamera(boolean v) {
        p().edit().putBoolean("simple_attach", v).apply();
    }

    public static boolean autoPlayNextVoice() {
        return p().getBoolean("autoplay_voice", true);
    }

    public static void setAutoPlayNextVoice(boolean v) {
        p().edit().putBoolean("autoplay_voice", v).apply();
    }

    /* ---------- emoji ---------- */

    public static String emojiLanguage() {
        return p().getString("emoji_lang", "en");
    }

    public static void setEmojiLanguage(String v) {
        p().edit().putString("emoji_lang", v).apply();
    }

    public static boolean emojiHindi() {
        return "hi".equals(emojiLanguage());
    }
}
