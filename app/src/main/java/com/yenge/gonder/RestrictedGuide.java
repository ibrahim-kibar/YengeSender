package com.yenge.gonder;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Visual step-by-step guide for Android 13+ "Restricted setting" on sideloaded APKs. */
final class RestrictedGuide {
    private static final int C_TEAL = 0xFF1F5C57;
    private static final int C_GOLD = 0xFFF2C14E;
    private static final int C_INK = 0xFF132624;
    private static final int C_MUTED = 0xFF526663;
    private static final int C_CARD = 0xFFF4F7F6;
    private static final int C_BORDER = 0xFFD8E3E0;
    private static final int C_WARN = 0xFF8E3B2E;

    private RestrictedGuide() {}

    static void show(final Context c) {
        final boolean tr = L.current(c) == 1;
        LinearLayout wrap = new LinearLayout(c);
        wrap.setOrientation(LinearLayout.VERTICAL);
        wrap.setPadding(dp(c, 16), dp(c, 10), dp(c, 16), dp(c, 6));

        ScrollView scroll = new ScrollView(c);
        LinearLayout list = new LinearLayout(c);
        list.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(list);

        addStep(c, list, "1",
            tr ? "Listeden Yenge Sender'ı seç ve açmayı dene" : "Pick Yenge Sender and try turning it on",
            tr ? "Kullanım erişimi açıldığında önce bu uygulamaya dokunup anahtara bas."
               : "When Usage Access opens, tap Yenge Sender and toggle the switch.",
            new StepGraphic(c, 1, tr));

        addStep(c, list, "2",
            tr ? "Kısıtlanmış ayar uyarısı çıkacak" : "Android shows a Restricted setting warning",
            tr ? "Play Store dışı kurulumlarda Android 13+ bu uyarıyı çıkarır. Tamam deyip geri dön."
               : "Android 13+ shows this for sideloaded APKs. Tap OK and come back here.",
            new StepGraphic(c, 2, tr));

        addStep(c, list, "3",
            tr ? "Uygulama hakkında > sağ üst üç nokta (⋮)" : "App info > top-right three dots (⋮)",
            tr ? "Aşağıdaki \"Uygulama bilgileri\" düğmesine bas, sağ üstteki ⋮ menüsünden \"Kısıtlanmış ayarlara izin ver\" seçeneğine dokun."
               : "Tap \"Open App Info\" below, tap the ⋮ menu at top-right, and choose \"Allow restricted settings\".",
            new StepGraphic(c, 3, tr));

        addStep(c, list, "4",
            tr ? "Geri gel ve kullanım iznini aç" : "Come back and enable Usage Access",
            tr ? "Sonra \"Kullanım iznine git\" düğmesine basıp Yenge Sender anahtarını aç."
               : "Then tap \"Open Usage Access\" and turn on the Yenge Sender switch.",
            new StepGraphic(c, 4, tr));

        int maxH = Math.round(c.getResources().getDisplayMetrics().heightPixels * 0.54f);
        wrap.addView(scroll, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, maxH));
        wrap.addView(space(c, 10));

        final AlertDialog[] holder = new AlertDialog[1];

        Button appInfoBtn = actionBtn(c, tr ? "Uygulama bilgilerini aç (⋮)" : "Open App Info (⋮)", C_GOLD, C_INK, 0);
        appInfoBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent i = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                    Uri.parse("package:" + c.getPackageName()));
                c.startActivity(i);
            }
        });
        wrap.addView(appInfoBtn);
        wrap.addView(space(c, 8));

        Button usageBtn = actionBtn(c, tr ? "Kullanım iznine git" : "Open Usage Access", C_TEAL, Color.WHITE, 0);
        usageBtn.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                c.startActivity(new Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS));
                if (holder[0] != null) holder[0].dismiss();
            }
        });
        wrap.addView(usageBtn);

        holder[0] = new AlertDialog.Builder(c)
            .setTitle(tr ? "Kullanım izni & Kısıtlanmış ayarlar" : "Usage Access & Restricted settings")
            .setView(wrap)
            .setPositiveButton(L.get(c, L.CLOSE), null)
            .show();
    }

    private static void addStep(Context c, LinearLayout parent, String num, String title, String desc, View graphic) {
        LinearLayout card = new LinearLayout(c);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(c, 12), dp(c, 10), dp(c, 12), dp(c, 10));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(C_CARD);
        bg.setCornerRadius(dp(c, 12));
        bg.setStroke(dp(c, 1), C_BORDER);
        card.setBackground(bg);

        LinearLayout head = new LinearLayout(c);
        head.setOrientation(LinearLayout.HORIZONTAL);
        head.setGravity(Gravity.CENTER_VERTICAL);

        TextView badge = new TextView(c);
        badge.setText(num);
        badge.setTextSize(12);
        badge.setTypeface(Typeface.DEFAULT_BOLD);
        badge.setTextColor(Color.WHITE);
        badge.setGravity(Gravity.CENTER);
        GradientDrawable nb = new GradientDrawable();
        nb.setColor(C_TEAL);
        nb.setCornerRadius(dp(c, 99));
        badge.setBackground(nb);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(dp(c, 24), dp(c, 24));
        nlp.rightMargin = dp(c, 8);
        head.addView(badge, nlp);

        TextView t = new TextView(c);
        t.setText(title);
        t.setTextSize(13.5f);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setTextColor(C_INK);
        head.addView(t);
        card.addView(head);

        TextView d = new TextView(c);
        d.setText(desc);
        d.setTextSize(12);
        d.setTextColor(C_MUTED);
        d.setPadding(dp(c, 32), dp(c, 3), 0, dp(c, 8));
        card.addView(d);

        card.addView(graphic, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, 68)));
        parent.addView(card);
        parent.addView(space(c, 8));
    }

    /** Crisp vector-drawn mini UI preview per step (no PNG bloat). */
    private static final class StepGraphic extends View {
        private final int step;
        private final boolean tr;
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

        StepGraphic(Context c, int step, boolean tr) {
            super(c);
            this.step = step;
            this.tr = tr;
        }

        @Override protected void onDraw(Canvas cv) {
            float d = getResources().getDisplayMetrics().density;
            float w = getWidth(), h = getHeight();

            p.setColor(Color.WHITE);
            cv.drawRoundRect(new RectF(0, 0, w, h), 10 * d, 10 * d, p);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(1 * d);
            p.setColor(C_BORDER);
            cv.drawRoundRect(new RectF(0.5f * d, 0.5f * d, w - 0.5f * d, h - 0.5f * d), 10 * d, 10 * d, p);
            p.setStyle(Paint.Style.FILL);

            if (step == 1) {
                p.setColor(C_TEAL);
                cv.drawCircle(24 * d, h / 2f, 12 * d, p);
                p.setColor(C_GOLD);
                cv.drawCircle(24 * d, h / 2f, 4 * d, p);
                p.setColor(C_INK);
                p.setTextSize(12.5f * d);
                p.setTypeface(Typeface.DEFAULT_BOLD);
                cv.drawText("Yenge Sender", 46 * d, h / 2f + 4 * d, p);
                // Toggle track (off -> highlight)
                float tx = w - 58 * d, ty = h / 2f - 11 * d;
                p.setColor(0xFFDDE6E4);
                cv.drawRoundRect(new RectF(tx, ty, tx + 42 * d, ty + 22 * d), 11 * d, 11 * d, p);
                p.setColor(C_TEAL);
                cv.drawCircle(tx + 11 * d, ty + 11 * d, 8 * d, p);
            } else if (step == 2) {
                p.setColor(0xFFFAEAE7);
                cv.drawRoundRect(new RectF(10 * d, 10 * d, w - 10 * d, h - 10 * d), 8 * d, 8 * d, p);
                p.setColor(C_WARN);
                p.setTextSize(12 * d);
                p.setTypeface(Typeface.DEFAULT_BOLD);
                cv.drawText(tr ? "⚠ Kısıtlanmış ayar" : "⚠ Restricted setting", 22 * d, 30 * d, p);
                p.setColor(C_MUTED);
                p.setTextSize(10.5f * d);
                p.setTypeface(Typeface.DEFAULT);
                cv.drawText(tr ? "Güvenlik için bu ayar şu an kullanılamıyor."
                               : "For your security, this setting is unavailable.", 22 * d, 48 * d, p);
            } else if (step == 3) {
                // App info top bar + circled three-dot menu + dropdown
                p.setColor(C_INK);
                p.setTextSize(12 * d);
                p.setTypeface(Typeface.DEFAULT_BOLD);
                cv.drawText(tr ? "Uygulama bilgileri" : "App info", 14 * d, 24 * d, p);

                float mx = w - 22 * d;
                p.setColor(C_GOLD);
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(2 * d);
                cv.drawCircle(mx, 19 * d, 13 * d, p);
                p.setStyle(Paint.Style.FILL);
                p.setColor(C_INK);
                cv.drawCircle(mx, 13 * d, 2 * d, p);
                cv.drawCircle(mx, 19 * d, 2 * d, p);
                cv.drawCircle(mx, 25 * d, 2 * d, p);

                // Dropdown item pointing under three dots
                RectF menu = new RectF(w - 208 * d, 34 * d, w - 10 * d, h - 6 * d);
                p.setColor(C_TEAL);
                cv.drawRoundRect(menu, 6 * d, 6 * d, p);
                p.setColor(Color.WHITE);
                p.setTextSize(10.5f * d);
                p.setTypeface(Typeface.DEFAULT_BOLD);
                cv.drawText(tr ? "Kısıtlanmış ayarlara izin ver" : "Allow restricted settings",
                    menu.left + 10 * d, menu.centerY() + 3.5f * d, p);
            } else {
                p.setColor(C_TEAL);
                cv.drawCircle(24 * d, h / 2f, 12 * d, p);
                p.setColor(C_GOLD);
                cv.drawCircle(24 * d, h / 2f, 4 * d, p);
                p.setColor(C_INK);
                p.setTextSize(12.5f * d);
                p.setTypeface(Typeface.DEFAULT_BOLD);
                cv.drawText("Yenge Sender", 46 * d, h / 2f + 4 * d, p);
                // Toggle ON
                float tx = w - 58 * d, ty = h / 2f - 11 * d;
                p.setColor(C_TEAL);
                cv.drawRoundRect(new RectF(tx, ty, tx + 42 * d, ty + 22 * d), 11 * d, 11 * d, p);
                p.setColor(C_GOLD);
                cv.drawCircle(tx + 31 * d, ty + 11 * d, 8 * d, p);
            }
        }
    }

    private static Button actionBtn(Context c, String label, int bg, int fg, int stroke) {
        Button b = new Button(c);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(13.5f);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setTextColor(fg);
        b.setMinHeight(dp(c, 44));
        b.setPadding(dp(c, 12), dp(c, 8), dp(c, 12), dp(c, 8));
        GradientDrawable d = new GradientDrawable();
        d.setColor(bg);
        d.setCornerRadius(dp(c, 12));
        if (stroke != 0) d.setStroke(dp(c, 1), stroke);
        b.setBackground(d);
        b.setStateListAnimator(null);
        return b;
    }

    private static View space(Context c, int dpVal) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, dpVal)));
        return v;
    }

    private static int dp(Context c, int value) {
        return Math.round(value * c.getResources().getDisplayMetrics().density);
    }
}
