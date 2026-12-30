package com.yenge.gonder;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.List;

public class Main extends Activity {
    private static final int C_BG = 0xFFF4F7F6;
    private static final int C_SURFACE = 0xFFFFFFFF;
    private static final int C_BORDER = 0xFFD8E3E0;
    private static final int C_TEAL = 0xFF1F5C57;
    private static final int C_TEAL_DARK = 0xFF16433F;
    private static final int C_GOLD = 0xFFF2C14E;
    private static final int C_INK = 0xFF132624;
    private static final int C_MUTED = 0xFF526663;
    private static final int C_OK_BG = 0xFFE1F3EC;
    private static final int C_OK_FG = 0xFF166149;
    private static final int C_WARN_BG = 0xFFFAEAE7;
    private static final int C_WARN_FG = 0xFF8E3B2E;
    private static final String FORMULA = "$br(yenge, total)$";
    private static final String OPEN_COMPONENT = "com.yenge.gonder/.Main";

    private TextView badgeView, totalView, metaView, toastNote;
    private LinearLayout appsBox;
    private Button grantBtn, iconBtn;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        getWindow().setStatusBarColor(C_BG);
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(C_BG);
        scroll.setFitsSystemWindows(true);
        scroll.setFillViewport(true);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(20), dp(18), dp(28));
        scroll.addView(root);

        root.addView(buildHeader());
        root.addView(space(16));
        root.addView(buildHeroCard());
        root.addView(space(12));
        root.addView(buildAppsCard());
        root.addView(space(12));
        root.addView(buildActions());
        root.addView(space(12));
        root.addView(buildFormulaCard());

        toastNote = new TextView(this);
        toastNote.setTextSize(12);
        toastNote.setTextColor(C_MUTED);
        toastNote.setGravity(Gravity.CENTER_HORIZONTAL);
        toastNote.setPadding(0, dp(10), 0, 0);
        root.addView(toastNote);

        setContentView(scroll);
    }

    @Override protected void onResume() {
        super.onResume();
        refresh();
    }

    private View buildHeader() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);

        ImageView icon = new ImageView(this);
        icon.setImageResource(getApplicationInfo().icon);
        LinearLayout.LayoutParams iconLp = new LinearLayout.LayoutParams(dp(42), dp(42));
        iconLp.rightMargin = dp(12);
        row.addView(icon, iconLp);

        LinearLayout titles = new LinearLayout(this);
        titles.setOrientation(LinearLayout.VERTICAL);
        TextView title = new TextView(this);
        title.setText("Yenge Sender");
        title.setTextSize(20);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setTextColor(C_INK);
        titles.addView(title);

        TextView sub = new TextView(this);
        sub.setText("v2.5  •  KLWP / KWGT / KLCK");
        sub.setTextSize(12);
        sub.setTextColor(C_MUTED);
        titles.addView(sub);
        row.addView(titles, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button langBtn = pillButton(L.NAMES[L.current(this)], C_SURFACE, C_INK, C_BORDER);
        langBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { language(); }
        });
        row.addView(langBtn);
        return row;
    }

    private View buildHeroCard() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(18), dp(18), dp(18), dp(18));
        card.setBackground(roundRect(C_TEAL, 18, 0));

        LinearLayout topRow = new LinearLayout(this);
        topRow.setOrientation(LinearLayout.HORIZONTAL);
        topRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView label = new TextView(this);
        label.setText(L.get(this, L.TODAY));
        label.setTextSize(13);
        label.setTextColor(0xFFD6E6E4);
        topRow.addView(label, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        badgeView = new TextView(this);
        badgeView.setTextSize(11);
        badgeView.setTypeface(Typeface.DEFAULT_BOLD);
        badgeView.setPadding(dp(10), dp(4), dp(10), dp(4));
        topRow.addView(badgeView);
        card.addView(topRow);

        totalView = new TextView(this);
        totalView.setTextSize(34);
        totalView.setTypeface(Typeface.DEFAULT_BOLD);
        totalView.setTextColor(Color.WHITE);
        totalView.setPadding(0, dp(8), 0, dp(4));
        card.addView(totalView);

        metaView = new TextView(this);
        metaView.setTextSize(12);
        metaView.setTextColor(0xFFD6E6E4);
        card.addView(metaView);
        return card;
    }

    private View buildAppsCard() {
        LinearLayout card = surfaceCard();
        TextView heading = new TextView(this);
        heading.setText(L.get(this, L.TOP_APPS));
        heading.setTextSize(13);
        heading.setTypeface(Typeface.DEFAULT_BOLD);
        heading.setTextColor(C_INK);
        heading.setPadding(0, 0, 0, dp(8));
        card.addView(heading);

        appsBox = new LinearLayout(this);
        appsBox.setOrientation(LinearLayout.VERTICAL);
        card.addView(appsBox);
        return card;
    }

    private View buildActions() {
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);

        grantBtn = fullButton(L.get(this, L.GRANT), C_TEAL, Color.WHITE, 0);
        grantBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { RestrictedGuide.show(Main.this); }
        });
        col.addView(grantBtn);
        col.addView(space(8));

        LinearLayout row1 = new LinearLayout(this);
        row1.setOrientation(LinearLayout.HORIZONTAL);
        Button sendBtn = fullButton(L.get(this, L.SEND), C_GOLD, C_INK, 0);
        sendBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { refresh(); }
        });
        row1.addView(sendBtn, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        row1.addView(hSpace(8));

        Button guideBtn = fullButton(L.get(this, L.GUIDE), C_SURFACE, C_INK, C_BORDER);
        guideBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { GuideDialog.show(Main.this); }
        });
        row1.addView(guideBtn, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        col.addView(row1);
        col.addView(space(8));

        iconBtn = fullButton(iconHidden() ? L.get(this, L.SHOW_ICON) : L.get(this, L.HIDE_ICON), C_SURFACE, C_INK, C_BORDER);
        iconBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { onIconButton(); }
        });
        col.addView(iconBtn);
        return col;
    }

    private View buildFormulaCard() {
        LinearLayout card = surfaceCard();
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);

        TextView label = new TextView(this);
        label.setText(L.get(this, L.HELP));
        label.setTextSize(12);
        label.setTypeface(Typeface.DEFAULT_BOLD);
        label.setTextColor(C_MUTED);
        row.addView(label, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button copyBtn = pillButton(L.get(this, L.COPY), C_OK_BG, C_OK_FG, 0);
        copyBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { copy("KLWP", FORMULA); }
        });
        row.addView(copyBtn);
        card.addView(row);

        TextView code = new TextView(this);
        code.setText(FORMULA);
        code.setTypeface(Typeface.MONOSPACE);
        code.setTextSize(14);
        code.setTextColor(C_TEAL_DARK);
        code.setTextIsSelectable(true);
        code.setPadding(0, dp(4), 0, dp(4));
        card.addView(code);

        TextView vars = new TextView(this);
        vars.setText("total, min, hr, rm, pct, apps, unlocks, top, 1app–10app, 1t–10t, 1m–10m, 1pct–10pct, 1png–10png, chart");
        vars.setTypeface(Typeface.MONOSPACE);
        vars.setTextSize(11);
        vars.setTextColor(C_MUTED);
        vars.setTextIsSelectable(true);
        card.addView(vars);
        return card;
    }

    private void refresh() {
        Send.Result res = Send.run(this);
        if (res.granted) {
            badgeView.setText(L.get(this, L.ACCESS_OK));
            badgeView.setTextColor(C_OK_FG);
            badgeView.setBackground(roundRect(C_OK_BG, 99, 0));
            grantBtn.setBackground(roundRect(C_SURFACE, 12, C_BORDER));
            grantBtn.setTextColor(C_MUTED);
            totalView.setText(res.totalText);
            metaView.setText(L.get(this, L.LAST_SENT) + ": " + res.sentAt + "  •  " + res.status);
        } else {
            badgeView.setText(L.get(this, L.ACCESS_NO));
            badgeView.setTextColor(C_WARN_FG);
            badgeView.setBackground(roundRect(C_WARN_BG, 99, 0));
            grantBtn.setBackground(roundRect(C_TEAL, 12, 0));
            grantBtn.setTextColor(Color.WHITE);
            totalView.setText("—");
            metaView.setText(L.get(this, L.NEED_ACCESS_HINT));
        }

        renderTopApps(res.granted, res.top);
        updateIconButton();
    }

    private void renderTopApps(boolean granted, List<Send.AppEntry> top) {
        appsBox.removeAllViews();
        if (!granted) {
            addMutedNote(L.get(this, L.ACCESS_NO));
            return;
        }
        if (top.isEmpty()) {
            addMutedNote(L.get(this, L.EMPTY_APPS));
            return;
        }
        long maxMs = Math.max(1L, top.get(0).ms);
        for (int i = 0; i < top.size(); i++) {
            Send.AppEntry a = top.get(i);
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.VERTICAL);
            row.setPadding(0, i == 0 ? 0 : dp(8), 0, 0);

            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL);
            TextView name = new TextView(this);
            name.setText(a.label);
            name.setTextSize(13);
            name.setTextColor(C_INK);
            name.setSingleLine(true);
            name.setEllipsize(TextUtils.TruncateAt.END);
            line.addView(name, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            TextView dur = new TextView(this);
            dur.setText(a.duration);
            dur.setTextSize(12);
            dur.setTypeface(Typeface.MONOSPACE);
            dur.setTextColor(C_MUTED);
            line.addView(dur);
            row.addView(line);

            LinearLayout track = new LinearLayout(this);
            track.setBackground(roundRect(0xFFEAF0EE, 99, 0));
            LinearLayout.LayoutParams trackLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(5));
            trackLp.topMargin = dp(4);
            float ratio = Math.max(0.05f, (float) a.ms / (float) maxMs);
            View fill = new View(this);
            fill.setBackground(roundRect(i == 0 ? C_GOLD : C_TEAL, 99, 0));
            track.addView(fill, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, ratio));
            if (ratio < 1f) {
                track.addView(new View(this), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f - ratio));
            }
            row.addView(track, trackLp);
            appsBox.addView(row);
        }
    }

    private void addMutedNote(String msg) {
        TextView tv = new TextView(this);
        tv.setText(msg);
        tv.setTextSize(13);
        tv.setTextColor(C_MUTED);
        appsBox.addView(tv);
    }

    /** Switches between default (.Icon) and low-profile (.IconSubtle) launcher aliases. */
    private void onIconButton() {
        final boolean tr = L.current(this) == 1;
        String[] choices = tr
            ? new String[] {"Yenge Sender (Varsayılan)", "Usage Sync (Sade simge)"}
            : new String[] {"Yenge Sender (Default)", "Usage Sync (Subtle icon)"};
        int current = iconHidden() ? 1 : 0;
        new AlertDialog.Builder(this)
            .setTitle(L.get(this, L.ICON_HINT_TITLE))
            .setSingleChoiceItems(choices, current, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface d, int which) {
                    setSubtleIcon(which == 1);
                    toastNote.setText(which == 1
                        ? (tr ? "Sade simge aktif (başlatıcı birkaç sn içinde yeniler)" : "Subtle icon active (launcher refreshes shortly)")
                        : L.get(Main.this, L.SHOWN));
                    updateIconButton();
                    d.dismiss();
                }
            })
            .setNeutralButton(L.get(this, L.COPY_OPEN), new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface d, int w) { copy("Open", OPEN_COMPONENT); }
            })
            .setPositiveButton(L.get(this, L.CLOSE), null)
            .show();
    }

    private boolean iconHidden() {
        int state = getPackageManager().getComponentEnabledSetting(new ComponentName(this, getPackageName() + ".IconSubtle"));
        return state == PackageManager.COMPONENT_ENABLED_STATE_ENABLED;
    }

    private void setSubtleIcon(boolean subtle) {
        PackageManager pm = getPackageManager();
        ComponentName mainAlias = new ComponentName(this, getPackageName() + ".Icon");
        ComponentName subtleAlias = new ComponentName(this, getPackageName() + ".IconSubtle");
        pm.setComponentEnabledSetting(mainAlias,
            subtle ? PackageManager.COMPONENT_ENABLED_STATE_DISABLED : PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
            PackageManager.DONT_KILL_APP);
        pm.setComponentEnabledSetting(subtleAlias,
            subtle ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED : PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
            PackageManager.DONT_KILL_APP);
    }

    private void updateIconButton() {
        if (iconBtn != null) iconBtn.setText(iconHidden() ? L.get(this, L.SHOW_ICON) : L.get(this, L.HIDE_ICON));
    }

    private void language() {
        new AlertDialog.Builder(this)
            .setTitle(L.get(this, L.LANG))
            .setSingleChoiceItems(L.NAMES, L.current(this), new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface d, int which) {
                    L.set(Main.this, which); d.dismiss(); recreate();
                }
            }).show();
    }

    private void copy(String label, String value) {
        ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText(label, value));
            String msg = L.get(this, L.COPIED) + ": " + value;
            toastNote.setText(msg);
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        }
    }

    private LinearLayout surfaceCard() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16), dp(14), dp(16), dp(14));
        card.setBackground(roundRect(C_SURFACE, 16, C_BORDER));
        return card;
    }

    private Button fullButton(String label, int bg, int fg, int stroke) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(14);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setTextColor(fg);
        b.setMinHeight(dp(46));
        b.setPadding(dp(14), dp(10), dp(14), dp(10));
        b.setBackground(roundRect(bg, 12, stroke));
        b.setStateListAnimator(null);
        return b;
    }

    private Button pillButton(String label, int bg, int fg, int stroke) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(12);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setTextColor(fg);
        b.setMinHeight(dp(36));
        b.setMinimumHeight(dp(36));
        b.setPadding(dp(12), dp(6), dp(12), dp(6));
        b.setBackground(roundRect(bg, 99, stroke));
        b.setStateListAnimator(null);
        return b;
    }

    private GradientDrawable roundRect(int fill, int radiusDp, int strokeColor) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(fill);
        d.setCornerRadius(dp(radiusDp));
        if (strokeColor != 0) d.setStroke(dp(1), strokeColor);
        return d;
    }

    private View space(int dpVal) {
        View v = new View(this);
        v.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(dpVal)));
        return v;
    }

    private View hSpace(int dpVal) {
        View v = new View(this);
        v.setLayoutParams(new LinearLayout.LayoutParams(dp(dpVal), 1));
        return v;
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
