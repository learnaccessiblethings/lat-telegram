package org.telegram.ui.Accessibility;

import android.text.TextUtils;

import org.telegram.messenger.ContactsController;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.tgnet.TLRPC;

/**
 * The spoken description of one message in a chat.
 *
 * Telegram's own message cell announces almost nothing: the cell is drawn rather than built
 * from views, and its accessibility node has no text. This builds the sentence from the
 * MessageObject and hands it to the node, using the order and switches the person chose.
 */
public class LatMessageText {

    public static CharSequence describe(MessageObject msg, int account) {
        if (msg == null || !LatSettings.enabled()) {
            return null;
        }
        LatChatRowText out = new LatChatRowText();

        out.add(LatParts.MSG_SENDER, senderName(msg, account));
        out.add(LatParts.MSG_TIME, LocaleController.formatDateAudio(msg.messageOwner.date, true));
        out.add(LatParts.MSG_TYPE, typeLabel(msg));

        CharSequence text = msg.messageText;
        if (TextUtils.isEmpty(text) && !TextUtils.isEmpty(msg.caption)) {
            text = msg.caption;
        }
        out.add(LatParts.MSG_TEXT, text);

        if (msg.replyMessageObject != null) {
            String who = senderName(msg.replyMessageObject, account);
            CharSequence quoted = msg.replyMessageObject.messageText;
            String reply = TextUtils.isEmpty(who) ? "reply" : "reply to " + who;
            if (!TextUtils.isEmpty(quoted)) {
                reply += ", " + shorten(quoted, 60);
            }
            out.add(LatParts.MSG_REPLY, reply);
        }
        if (msg.isForwarded()) {
            out.add(LatParts.MSG_FORWARD, "forwarded");
        }
        if (msg.messageOwner.edit_date != 0) {
            out.add(LatParts.MSG_EDITED, "edited");
        }
        if (msg.isOut()) {
            if (msg.isSendError()) {
                out.add(LatParts.MSG_STATUS, "not sent");
            } else if (msg.isSending()) {
                out.add(LatParts.MSG_STATUS, "sending");
            }
        }
        int reactions = reactionCount(msg);
        if (reactions > 0) {
            out.add(LatParts.MSG_REACTIONS, reactions + (reactions == 1 ? " reaction" : " reactions"));
        }
        return out.build();
    }

    /** Who wrote it: You, the person's name, the channel or group name. */
    public static String senderName(MessageObject msg, int account) {
        if (msg == null) {
            return null;
        }
        if (msg.isOut()) {
            return LocaleController.getString("You", org.telegram.messenger.R.string.YourName);
        }
        if (!TextUtils.isEmpty(msg.localName)) {
            return msg.localName;
        }
        TLRPC.Message owner = msg.messageOwner;
        if (owner != null && owner.from_id != null) {
            if (owner.from_id.user_id != 0) {
                TLRPC.User user = MessagesController.getInstance(account).getUser(owner.from_id.user_id);
                if (user != null) {
                    return ContactsController.formatName(user.first_name, user.last_name);
                }
            } else if (owner.from_id.channel_id != 0) {
                TLRPC.Chat chat = MessagesController.getInstance(account).getChat(owner.from_id.channel_id);
                if (chat != null) {
                    return chat.title;
                }
            } else if (owner.from_id.chat_id != 0) {
                TLRPC.Chat chat = MessagesController.getInstance(account).getChat(owner.from_id.chat_id);
                if (chat != null) {
                    return chat.title;
                }
            }
        }
        return null;
    }

    /** "photo", "voice message", "file", and so on - only when the message is not plain text. */
    public static String typeLabel(MessageObject msg) {
        switch (msg.type) {
            case MessageObject.TYPE_PHOTO:
            case MessageObject.TYPE_ACTION_PHOTO:
                return "photo";
            case MessageObject.TYPE_VOICE:
                return "voice message";
            case MessageObject.TYPE_VIDEO:
                return "video";
            case MessageObject.TYPE_ROUND_VIDEO:
                return "video message";
            case MessageObject.TYPE_GIF:
                return "animation";
            case MessageObject.TYPE_FILE:
                return "file";
            case MessageObject.TYPE_STICKER:
            case MessageObject.TYPE_ANIMATED_STICKER:
                return "sticker";
            case MessageObject.TYPE_MUSIC:
                return "audio";
            case MessageObject.TYPE_GEO:
                return "location";
            case MessageObject.TYPE_CONTACT:
                return "contact";
            case MessageObject.TYPE_POLL:
                return "poll";
            case MessageObject.TYPE_STORY:
                return "story";
            case MessageObject.TYPE_PHONE_CALL:
                return "call";
            default:
                return null;
        }
    }

    private static int reactionCount(MessageObject msg) {
        if (msg.messageOwner == null || msg.messageOwner.reactions == null
                || msg.messageOwner.reactions.results == null) {
            return 0;
        }
        int total = 0;
        for (int a = 0; a < msg.messageOwner.reactions.results.size(); a++) {
            TLRPC.ReactionCount rc = msg.messageOwner.reactions.results.get(a);
            if (rc != null) {
                total += rc.count;
            }
        }
        return total;
    }

    private static String shorten(CharSequence value, int max) {
        String s = value.toString().replace('\n', ' ').trim();
        return s.length() <= max ? s : s.substring(0, max) + "...";
    }
}
