package org.telegram.ui.Accessibility;

/**
 * The named parts a screen reader can hear, and their default order.
 *
 * A part key is what gets stored in the settings; the order is a comma separated list of
 * keys. Anything not listed keeps the default position at the end.
 */
public class LatParts {

    /* ---------- chat list row ---------- */

    public static final String CHAT_KIND = "chat_kind";           // group / channel / secret / bot
    public static final String CHAT_NAME = "chat_name";
    public static final String CHAT_VERIFIED = "chat_verified";
    public static final String CHAT_MUTED = "chat_muted";
    public static final String CHAT_ONLINE = "chat_online";
    public static final String CHAT_UNREAD = "chat_unread";
    public static final String CHAT_MENTION = "chat_mention";
    public static final String CHAT_REACTION_MENTION = "chat_reaction_mention";
    public static final String CHAT_TIME = "chat_time";
    public static final String CHAT_FROM = "chat_from";           // who wrote the last message in a group
    public static final String CHAT_MESSAGE = "chat_message";     // the last message itself

    public static final String[] CHAT_ORDER_DEFAULT = {
            CHAT_KIND, CHAT_NAME, CHAT_VERIFIED, CHAT_MUTED, CHAT_ONLINE,
            CHAT_UNREAD, CHAT_MENTION, CHAT_REACTION_MENTION, CHAT_FROM, CHAT_MESSAGE, CHAT_TIME
    };

    /* ---------- one message in a chat ---------- */

    public static final String MSG_SENDER = "msg_sender";
    public static final String MSG_TIME = "msg_time";
    public static final String MSG_TYPE = "msg_type";             // photo, voice, file, sticker...
    public static final String MSG_TEXT = "msg_text";
    public static final String MSG_REPLY = "msg_reply";
    public static final String MSG_FORWARD = "msg_forward";
    public static final String MSG_EDITED = "msg_edited";
    public static final String MSG_STATUS = "msg_status";         // sending, sent, failed
    public static final String MSG_REACTIONS = "msg_reactions";

    public static final String[] MSG_ORDER_DEFAULT = {
            MSG_SENDER, MSG_TIME, MSG_TYPE, MSG_TEXT, MSG_REPLY,
            MSG_FORWARD, MSG_EDITED, MSG_STATUS, MSG_REACTIONS
    };

    /** Parts that are off by default because they are noise for most people. */
    public static boolean offByDefault(String key) {
        return CHAT_VERIFIED.equals(key)
                || CHAT_MENTION.equals(key)
                || CHAT_REACTION_MENTION.equals(key)
                || MSG_FORWARD.equals(key)
                || MSG_REACTIONS.equals(key);
    }
}
