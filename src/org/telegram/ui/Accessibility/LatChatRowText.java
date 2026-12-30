package org.telegram.ui.Accessibility;

import android.text.TextUtils;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/**
 * Collects the pieces of one announcement under their part keys, then emits them in the order
 * the person chose, skipping the ones they switched off.
 *
 * Used for a chat list row and for a message, so both obey the same rules.
 */
public class LatChatRowText {

    private final LinkedHashMap<String, CharSequence> parts = new LinkedHashMap<>();

    public LatChatRowText add(String key, CharSequence value) {
        if (TextUtils.isEmpty(value)) {
            return this;
        }
        parts.put(key, value);
        return this;
    }

    /** The ordered, filtered sentence. */
    public CharSequence build() {
        return build(LatSettings.order("chat", join(LatParts.CHAT_ORDER_DEFAULT)),
                LatSettings.order("message", join(LatParts.MSG_ORDER_DEFAULT)));
    }

    private CharSequence build(String chatOrder, String messageOrder) {
        StringBuilder out = new StringBuilder();
        for (String key : ordered(chatOrder, messageOrder)) {
            CharSequence value = parts.get(key);
            if (value == null) {
                continue;
            }
            if (!LatSettings.part(key, !LatParts.offByDefault(key))) {
                continue;
            }
            if (out.length() > 0) {
                out.append(". ");
            }
            out.append(stripTrailing(speakEmoji(key, value)));
        }
        if (out.length() > 0) {
            out.append('.');
        }
        return out;
    }

    private Iterable<String> ordered(String chatOrder, String messageOrder) {
        ArrayList<String> result = new ArrayList<>(parts.size());
        String source = isMessage() ? messageOrder : chatOrder;
        if (!TextUtils.isEmpty(source)) {
            for (String key : source.split(",")) {
                key = key.trim();
                if (parts.containsKey(key) && !result.contains(key)) {
                    result.add(key);
                }
            }
        }
        for (String key : parts.keySet()) {
            if (!result.contains(key)) {
                result.add(key);
            }
        }
        return result;
    }

    private boolean isMessage() {
        for (String key : parts.keySet()) {
            if (key.startsWith("msg_")) {
                return true;
            }
        }
        return false;
    }

    /** Emoji in a message body, or in the last message of a chat row, are spoken by name. */
    private static CharSequence speakEmoji(String key, CharSequence value) {
        if (LatParts.MSG_TEXT.equals(key) || LatParts.CHAT_MESSAGE.equals(key)) {
            return LatEmoji.speak(value);
        }
        return value;
    }

    private static String stripTrailing(CharSequence value) {
        String s = value.toString().trim();
        while (s.endsWith(".") || s.endsWith(",")) {
            s = s.substring(0, s.length() - 1).trim();
        }
        return s;
    }

    private static String join(String[] keys) {
        return TextUtils.join(",", keys);
    }
}
