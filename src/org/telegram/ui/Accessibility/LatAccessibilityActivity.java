package org.telegram.ui.Accessibility;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * The accessibility settings screen.
 *
 * Built from plain Android views on purpose: every control here is a standard widget that any
 * screen reader already knows how to speak and operate, with no custom drawing and no theme
 * dependency. Every row carries a spoken name, and the reorder buttons name the part they move.
 */
public class LatAccessibilityActivity extends Activity {

    private LinearLayout content;

    private static final String[][] CHAT_LABELS = {
            {LatParts.CHAT_KIND, "Chat type"},
            {LatParts.CHAT_NAME, "Name"},
            {LatParts.CHAT_VERIFIED, "Verified mark"},
            {LatParts.CHAT_MUTED, "Muted"},
            {LatParts.CHAT_ONLINE, "Online"},
            {LatParts.CHAT_UNREAD, "Unread count"},
            {LatParts.CHAT_MENTION, "Mentions"},
            {LatParts.CHAT_REACTION_MENTION, "Reaction mentions"},
            {LatParts.CHAT_FROM, "Who wrote the last message"},
            {LatParts.CHAT_MESSAGE, "Last message"},
            {LatParts.CHAT_TIME, "Time"},
    };

    private static final String[][] MSG_LABELS = {
            {LatParts.MSG_SENDER, "Who sent it"},
            {LatParts.MSG_TIME, "Time"},
            {LatParts.MSG_TYPE, "Message type"},
            {LatParts.MSG_TEXT, "Message text"},
            {LatParts.MSG_REPLY, "Reply context"},
            {LatParts.MSG_FORWARD, "Forwarded"},
            {LatParts.MSG_EDITED, "Edited"},
            {LatParts.MSG_STATUS, "Sending status"},
            {LatParts.MSG_REACTIONS, "Reactions"},
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(16);
        content.setPadding(pad, pad, pad, pad);
        scroll.addView(content, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        setContentView(scroll);

        setTitle("Accessibility");
        build();
    }

    private void build() {
        content.removeAllViews();

        addTitle("Accessibility");
        addParagraph("These settings live on this phone. They change nothing in your Telegram account, "
                + "and switching the first one off makes the app behave like ordinary Telegram.");
        addParagraph(getString(org.telegram.messenger.R.string.lat_unofficial_notice));

        addSwitch("Use the accessibility settings", LatSettings.enabled(), (buttonView, isChecked) -> {
            LatSettings.setEnabled(isChecked);
            LatCues.switchChanged(buttonView);
            build();
        });

        if (!LatSettings.enabled()) {
            return;
        }

        addTitle("What I hear in the chat list");
        addParagraph("Switch a part off to stop hearing it, or move it up and down to change the order.");
        addPartRows("chat", CHAT_LABELS, LatParts.CHAT_ORDER_DEFAULT);

        addTitle("What I hear in a message");
        addParagraph("The same rules, for each message inside a chat.");
        addPartRows("message", MSG_LABELS, LatParts.MSG_ORDER_DEFAULT);

        addTitle("Emoji");
        addParagraph("An emoji in a message is spoken by its name when it is one of the common ones "
                + "built into this app. Any other emoji is left as the character it is.");
        addSwitch("Speak emoji names in Hindi", LatSettings.emojiHindi(),
                (v, checked) -> LatSettings.setEmojiLanguage(checked ? "hi" : "en"));

        addTitle("Reading and speed");
        addSwitch("Read a whole message in one swipe", LatSettings.oneSwipeMessage(),
                (v, checked) -> LatSettings.setOneSwipeMessage(checked));
        addSwitch("Fast drawing: skip chat row visuals for speed", LatSettings.fastRender(),
                (v, checked) -> LatSettings.setFastRender(checked));
        addSwitch("Put me in the message box when I open a chat", LatSettings.autoFocusInput(),
                (v, checked) -> LatSettings.setAutoFocusInput(checked));
        addSwitch("Short attach panel, without camera and suggestions", LatSettings.hideInstantCamera(),
                (v, checked) -> LatSettings.setHideInstantCamera(checked));
        addSwitch("Play the next voice message automatically", LatSettings.autoPlayNextVoice(),
                (v, checked) -> LatSettings.setAutoPlayNextVoice(checked));

        addTitle("Voice quality");
        addParagraph("These change the voice notes you record. They change nothing for the person "
                + "listening in another app, and they cannot improve a voice note someone else recorded.");
        addSwitch("Clean up background noise while recording", LatAudio.noiseSuppressionOn(),
                (v, checked) -> LatAudio.setNoiseSuppression(checked));
        addParagraph("A low rumble filter is always on while recording. It takes out fans, air "
                + "conditioners and traffic hum, which the noise cleaner on its own leaves behind.");

        addTitle("Sounds and vibration");
        addSwitch("Sound cues", LatSettings.soundCues(),
                (v, checked) -> LatSettings.setSoundCues(checked));
        addSwitch("Vibration cues", LatSettings.vibrationCues(),
                (v, checked) -> LatSettings.setVibrationCues(checked));
        addSwitch("Announce download and upload percentage every ten percent",
                LatSettings.percentAnnouncements(),
                (v, checked) -> LatSettings.setPercentAnnouncements(checked));
    }

    private void addPartRows(String orderKey, String[][] labels, String[] defaults) {
        List<String> order = currentOrder(orderKey, labels, defaults);
        for (int i = 0; i < order.size(); i++) {
            String key = order.get(i);
            String label = labelFor(key, labels);
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);

            CheckBox check = new CheckBox(this);
            check.setText(label);
            check.setChecked(LatSettings.part(key, !LatParts.offByDefault(key)));
            check.setOnCheckedChangeListener((buttonView, isChecked) -> {
                LatSettings.setPart(key, isChecked);
                LatCues.switchChanged(buttonView);
            });
            row.addView(check, new LinearLayout.LayoutParams(0,
                    ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            Button up = new Button(this);
            up.setText("Up");
            up.setContentDescription("Move " + label + " up");
            up.setEnabled(i > 0);
            final int index = i;
            up.setOnClickListener(v -> move(orderKey, labels, defaults, index, index - 1));
            row.addView(up);

            Button down = new Button(this);
            down.setText("Down");
            down.setContentDescription("Move " + label + " down");
            down.setEnabled(i < order.size() - 1);
            down.setOnClickListener(v -> move(orderKey, labels, defaults, index, index + 1));
            row.addView(down);

            content.addView(row);
        }
    }

    private void move(String orderKey, String[][] labels, String[] defaults, int from, int to) {
        List<String> order = currentOrder(orderKey, labels, defaults);
        if (from < 0 || to < 0 || from >= order.size() || to >= order.size()) {
            return;
        }
        String moved = order.remove(from);
        order.add(to, moved);
        LatSettings.setOrder(orderKey, TextUtils.join(",", order));
        LatCues.switchChanged(content);
        build();
    }

    private List<String> currentOrder(String orderKey, String[][] labels, String[] defaults) {
        List<String> result = new ArrayList<>();
        String stored = LatSettings.order(orderKey, TextUtils.join(",", defaults));
        for (String key : stored.split(",")) {
            key = key.trim();
            if (known(key, labels) && !result.contains(key)) {
                result.add(key);
            }
        }
        for (String[] pair : labels) {
            if (!result.contains(pair[0])) {
                result.add(pair[0]);
            }
        }
        return result;
    }

    private static boolean known(String key, String[][] labels) {
        for (String[] pair : labels) {
            if (pair[0].equals(key)) {
                return true;
            }
        }
        return false;
    }

    private static String labelFor(String key, String[][] labels) {
        for (String[] pair : labels) {
            if (pair[0].equals(key)) {
                return pair[1];
            }
        }
        return key;
    }

    private void addTitle(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(22);
        view.setPadding(0, dp(24), 0, dp(8));
        view.setAccessibilityHeading(true);
        content.addView(view);
    }

    private void addParagraph(String text) {
        TextView view = new TextView(this);
        view.setText(text);
        view.setTextSize(16);
        view.setPadding(0, 0, 0, dp(8));
        content.addView(view);
    }

    private void addSwitch(String text, boolean checked, android.widget.CompoundButton.OnCheckedChangeListener listener) {
        CheckBox box = new CheckBox(this);
        box.setText(text);
        box.setChecked(checked);
        box.setOnCheckedChangeListener((buttonView, isChecked) -> {
            listener.onCheckedChanged(buttonView, isChecked);
            LatCues.switchChanged(buttonView);
        });
        box.setPadding(0, dp(12), 0, dp(12));
        content.addView(box);
    }

    private int dp(int value) {
        return Math.round(getResources().getDisplayMetrics().density * value);
    }
}
