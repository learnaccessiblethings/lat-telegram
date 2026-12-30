package org.telegram.ui.Accessibility;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

import org.telegram.messenger.MessageObject;
import org.telegram.messenger.R;
import org.telegram.ui.Cells.ChatMessageCell;

import java.lang.ref.WeakReference;

/**
 * The actions a screen reader offers on a message.
 *
 * Telegram already exposes "message options" on the cell, which opens the menu holding reply,
 * forward, copy, edit and delete. This adds one action of our own - copying the text - because
 * the menu is several swipes away and copying is the commonest thing a person does by ear.
 */
public class LatActions {

    private static final int ACTION_COPY_TEXT = View.generateViewId();
    private static final int ACTION_MESSAGE_OPTIONS = View.generateViewId();

    private static WeakReference<ChatMessageCell> lastCell;
    private static WeakReference<MessageObject> lastMessage;

    public static void attach(AccessibilityNodeInfo info, ChatMessageCell cell, MessageObject msg) {
        if (info == null || cell == null || msg == null || !LatSettings.enabled()) {
            return;
        }
        lastCell = new WeakReference<>(cell);
        lastMessage = new WeakReference<>(msg);

        if (!TextUtils.isEmpty(msg.messageText)) {
            info.addAction(new AccessibilityNodeInfo.AccessibilityAction(ACTION_COPY_TEXT, "Copy message text"));
        }
        info.addAction(new AccessibilityNodeInfo.AccessibilityAction(ACTION_MESSAGE_OPTIONS, "Message actions"));
    }

    /**
     * Called from ChatMessageCell.performAccessibilityAction before Telegram's own handling.
     * Returns true when we handled the action.
     */
    public static boolean handle(ChatMessageCell cell, int action, Bundle arguments) {
        if (cell == null) {
            return false;
        }
        if (action == AccessibilityNodeInfo.ACTION_CLICK && action != ACTION_COPY_TEXT && action != ACTION_MESSAGE_OPTIONS) {
            // A double tap with TalkBack is a plain tap to the app. On a text message that does
            // nothing, so it opens the message menu instead of needing a long press. Messages
            // that carry something to open - a photo, a file, a location - keep the tap they
            // already had, and reach the menu through "Message actions".
            MessageObject msg = lastMessage == null ? null : lastMessage.get();
            if (msg == null || !msg.isMediaEmpty() || cell.getDelegate() == null) {
                return false;
            }
            cell.getDelegate().didLongPress(cell, cell.getWidth() / 2f, cell.getHeight() / 2f);
            return true;
        }
        if (action == ACTION_MESSAGE_OPTIONS) {
            // Same path as a long press: opens the message menu, which is fully labelled.
            if (cell.getDelegate() != null) {
                cell.getDelegate().didLongPress(cell, cell.getWidth() / 2f, cell.getHeight() / 2f);
                return true;
            }
            return false;
        }
        if (action != ACTION_COPY_TEXT) {
            return false;
        }
        MessageObject msg = lastMessage == null ? null : lastMessage.get();
        if (msg == null || TextUtils.isEmpty(msg.messageText)) {
            return false;
        }
        Context context = cell.getContext();
        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        if (clipboard == null) {
            return false;
        }
        clipboard.setPrimaryClip(ClipData.newPlainText("message", msg.messageText.toString()));
        LatCues.switchChanged(cell);
        cell.announceForAccessibility("Copied");
        return true;
    }
}
