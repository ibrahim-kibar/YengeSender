package com.yenge.gonder;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Three-tab Guide dialog: structured Overview cards, interactive Formulas, and filterable Source viewer. */
final class GuideDialog {
    private static final int C_TEAL = 0xFF1F5C57;
    private static final int C_TEAL_DARK = 0xFF16433F;
    private static final int C_GOLD = 0xFFF2C14E;
    private static final int C_SURFACE = 0xFFFFFFFF;
    private static final int C_CARD = 0xFFF4F7F6;
    private static final int C_BORDER = 0xFFD8E3E0;
    private static final int C_INK = 0xFF132624;
    private static final int C_MUTED = 0xFF526663;
    private static final int C_OK_BG = 0xFFE1F3EC;
    private static final int C_OK_FG = 0xFF166149;
    private static final int C_GOLD_BG = 0xFFFDF5DF;
    private static final int C_GOLD_FG = 0xFF6B5010;

    private GuideDialog() {}

    static void show(final Context c) {
        final boolean tr = L.current(c) == 1;
        final String fullCode;
        try {
            fullCode = asset(c, "code.txt");
        } catch (IOException x) {
            Toast.makeText(c, L.get(c, L.FAIL), Toast.LENGTH_SHORT).show();
            return;
        }

        LinearLayout wrap = new LinearLayout(c);
        wrap.setOrientation(LinearLayout.VERTICAL);
        wrap.setPadding(dp(c, 14), dp(c, 10), dp(c, 14), dp(c, 4));

        LinearLayout tabs = new LinearLayout(c);
        tabs.setOrientation(LinearLayout.HORIZONTAL);
        final Button tabOverview = tabBtn(c, tr ? "Özet" : "Overview", true);
        final Button tabFormulas = tabBtn(c, tr ? "Formüller" : "Formulas", false);
        final Button tabSource = tabBtn(c, tr ? "Kaynak" : "Source", false);
        tabs.addView(tabOverview, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        tabs.addView(hSpace(c, 6));
        tabs.addView(tabFormulas, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        tabs.addView(hSpace(c, 6));
        tabs.addView(tabSource, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        wrap.addView(tabs);
        wrap.addView(space(c, 10));

        final ScrollView overviewPane = buildOverviewPane(c, tr);
        final ScrollView formulaPane = buildFormulaPane(c, tr);
        formulaPane.setVisibility(View.GONE);
        final LinearLayout sourcePane = buildSourcePane(c, tr, fullCode);
        sourcePane.setVisibility(View.GONE);

        FrameLayout content = new FrameLayout(c);
        content.addView(overviewPane);
        content.addView(formulaPane);
        content.addView(sourcePane);
        int maxH = Math.round(c.getResources().getDisplayMetrics().heightPixels * 0.62f);
        wrap.addView(content, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, maxH));

        tabOverview.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                overviewPane.setVisibility(View.VISIBLE);
                formulaPane.setVisibility(View.GONE);
                sourcePane.setVisibility(View.GONE);
                styleTab(c, tabOverview, true);
                styleTab(c, tabFormulas, false);
                styleTab(c, tabSource, false);
            }
        });
        tabFormulas.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                overviewPane.setVisibility(View.GONE);
                formulaPane.setVisibility(View.VISIBLE);
                sourcePane.setVisibility(View.GONE);
                styleTab(c, tabOverview, false);
                styleTab(c, tabFormulas, true);
                styleTab(c, tabSource, false);
            }
        });
        tabSource.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                overviewPane.setVisibility(View.GONE);
                formulaPane.setVisibility(View.GONE);
                sourcePane.setVisibility(View.VISIBLE);
                styleTab(c, tabOverview, false);
                styleTab(c, tabFormulas, false);
                styleTab(c, tabSource, true);
            }
        });

        new AlertDialog.Builder(c)
            .setTitle(L.get(c, L.GUIDE))
            .setView(wrap)
            .setPositiveButton(L.get(c, L.CLOSE), null)
            .show();
    }

    /** Structured card-based Overview (replaces plain-text wall). */
    private static ScrollView buildOverviewPane(Context c, boolean tr) {
        ScrollView sv = new ScrollView(c);
        LinearLayout col = new LinearLayout(c);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(0, 0, 0, dp(c, 12));
        sv.addView(col);

        // 1. Hero summary card + Kustom badges
        LinearLayout hero = card(c, C_TEAL, 0);
        TextView hTitle = new TextView(c);
        hTitle.setText(tr ? "Ne işe yarar?" : "What it does");
        hTitle.setTextSize(14);
        hTitle.setTypeface(Typeface.DEFAULT_BOLD);
        hTitle.setTextColor(Color.WHITE);
        hero.addView(hTitle);

        TextView hBody = new TextView(c);
        hBody.setText(tr
            ? "Bugünkü ekran süresini 5 dakikada bir Kustom uygulamalarına yollar. İnternet kullanmaz; yalnızca simge ve grafik PNG'lerini kendi özel klasöründe tutar."
            : "Sends today's screen time to Kustom apps every 5 minutes. Zero internet; stores only small icon and chart PNGs in its private folder.");
        hBody.setTextSize(12.5f);
        hBody.setTextColor(0xFFD6E6E4);
        hBody.setPadding(0, dp(c, 4), 0, dp(c, 10));
        hero.addView(hBody);

        LinearLayout pills = new LinearLayout(c);
        pills.setOrientation(LinearLayout.HORIZONTAL);
        pills.addView(badge(c, "KLWP", C_GOLD, C_INK));
        pills.addView(hSpace(c, 6));
        pills.addView(badge(c, "KWGT", C_GOLD, C_INK));
        pills.addView(hSpace(c, 6));
        pills.addView(badge(c, "KLCK", C_GOLD, C_INK));
        hero.addView(pills);
        col.addView(hero);
        col.addView(space(c, 10));

        // 2. 3-step setup card
        LinearLayout steps = card(c, C_CARD, C_BORDER);
        steps.addView(cardTitle(c, tr ? "3 adımda kurulum" : "Setup in 3 steps"));
        addStepRow(c, steps, "1",
            tr ? "Kullanım iznini aç" : "Grant usage access",
            tr ? "Ana ekrandaki düğmeyle görsel rehberi açıp izni etkinleştir." : "Use the main button to follow the visual guide and enable access.");
        addStepRow(c, steps, "2",
            tr ? "Şimdi gönder" : "Send now",
            tr ? "Geri dönüp ilk veriyi ve PNG dosyalarını oluştur." : "Return here to generate the first data and PNG files.");
        addStepRow(c, steps, "3",
            tr ? "Formülü yapıştır" : "Paste a formula",
            tr ? "KLWP, KWGT veya KLCK içinde metin veya resim öğesine ekle." : "Add it to any text or image item inside KLWP, KWGT, or KLCK.");
        col.addView(steps);
        col.addView(space(c, 10));

        // 3. Icon note card (Android 10+)
        LinearLayout note = card(c, C_GOLD_BG, 0xFFEAD49A);
        TextView nTitle = new TextView(c);
        nTitle.setText(tr ? "Simge stili notu (Android 10+)" : "Icon style note (Android 10+)");
        nTitle.setTextSize(12.5f);
        nTitle.setTypeface(Typeface.DEFAULT_BOLD);
        nTitle.setTextColor(C_GOLD_FG);
        note.addView(nTitle);

        TextView nBody = new TextView(c);
        nBody.setText(tr
            ? "Android 10+ uygulamaların simgesini tamamen gizlemesini engeller. \"Simge stili\" ile sade \"Usage Sync\" simgesine geçebilirsin; tam gizleme için başlatıcı ayarını veya Özel Alanı kullan."
            : "Android 10+ blocks apps from fully hiding their own icon. Switch to the subtle \"Usage Sync\" icon via \"Icon style\", or use your launcher's Hide Apps / Private Space.");
        nBody.setTextSize(12);
        nBody.setTextColor(C_GOLD_FG);
        nBody.setPadding(0, dp(c, 3), 0, 0);
        note.addView(nBody);
        col.addView(note);
        col.addView(space(c, 10));

        // 4. Architecture / Files card
        LinearLayout files = card(c, C_CARD, C_BORDER);
        files.addView(cardTitle(c, tr ? "Dosya yapısı" : "Project files"));
        addFileRow(c, files, "Send.java", tr ? "Süre hesabı, PNG üretimi ve Kustom yayını" : "Usage math, PNG rendering, Kustom broadcast");
        addFileRow(c, files, "IconProvider.java", tr ? "PNG simge/grafiği salt okunur sunar" : "Serves PNG icons and chart read-only");
        addFileRow(c, files, "Main.java", tr ? "Ana ekran ve durum kartları" : "Main screen and status cards");
        addFileRow(c, files, "GuideDialog.java", tr ? "3 sekmeli bu rehber penceresi" : "This 3-tab guide dialog");
        addFileRow(c, files, "RestrictedGuide.java", tr ? "Kısıtlanmış ayarlar görsel rehberi" : "Visual guide for Restricted settings");
        addFileRow(c, files, "IconTile.java", tr ? "Hızlı Ayarlar kutucuğu" : "Quick Settings tile");
        addFileRow(c, files, "L.java", tr ? "40 dil metinleri (varsayılan İngilizce)" : "40 languages (English default)");
        addFileRow(c, files, "gonder.p12", tr ? "İmza anahtarı (değiştirmeyin)" : "Signing key (keep for updates)");
        col.addView(files);
        return sv;
    }

    /** Interactive Formulas tab with a live 1–10 rank picker for per-app formulas. */
    private static ScrollView buildFormulaPane(final Context c, final boolean tr) {
        ScrollView sv = new ScrollView(c);
        LinearLayout list = new LinearLayout(c);
        list.setOrientation(LinearLayout.VERTICAL);
        list.setPadding(0, 0, 0, dp(c, 12));
        sv.addView(list);

        addSection(c, list, tr ? "GENEL" : "GENERAL");
        addFormulaRow(c, list, "$br(yenge, total)$", tr ? "Toplam süre (2 sa 15 dk)" : "Total time (2 h 15 m)");
        addFormulaRow(c, list, "$br(yenge, min)$", tr ? "Toplam dakika (135)" : "Total minutes (135)");
        addFormulaRow(c, list, "$br(yenge, hr)$", tr ? "Saat kısmı (2)" : "Hours part (2)");
        addFormulaRow(c, list, "$br(yenge, rm)$", tr ? "Kalan dakika (15)" : "Remaining minutes (15)");
        addFormulaRow(c, list, "$br(yenge, pct)$", tr ? "24 saatin yüzdesi (0–100)" : "Percent of 24h (0–100)");
        addFormulaRow(c, list, "$br(yenge, apps)$", tr ? "Açılan uygulama sayısı" : "Distinct apps used");
        addFormulaRow(c, list, "$br(yenge, unlocks)$", tr ? "Yaklaşık kilit açma" : "Approx unlocks today");
        addFormulaRow(c, list, "$br(yenge, first)$", tr ? "İlk kullanım saati" : "First usage time");
        addFormulaRow(c, list, "$br(yenge, last)$", tr ? "Son kullanım saati" : "Last usage time");
        addFormulaRow(c, list, "$br(yenge, time)$", tr ? "Son gönderim saati" : "Last update time");
        addFormulaRow(c, list, "$br(yenge, date)$", tr ? "Tarih (YYYY-AA-GG)" : "Date (YYYY-MM-DD)");
        addFormulaRow(c, list, "$br(yenge, day)$", tr ? "Gün adı" : "Weekday name");

        addSection(c, list, tr ? "1. UYGULAMA KISAYOLU" : "#1 APP SHORTCUTS");
        addFormulaRow(c, list, "$br(yenge, top)$", tr ? "En çok kullanılan ad" : "Most used app name");
        addFormulaRow(c, list, "$br(yenge, top_t)$", tr ? "Süresi" : "Formatted time");
        addFormulaRow(c, list, "$br(yenge, top_pct)$", tr ? "Payı (%)" : "Share (%)");
        addFormulaRow(c, list, "$br(yenge, top_pkg)$", tr ? "Paket adı" : "Package name");

        // Dynamic 1-10 rank selector
        addSection(c, list, tr ? "İLK 10 UYGULAMA — SIRA SEÇ" : "TOP 10 APPS — PICK RANK");
        HorizontalScrollView rankScroll = new HorizontalScrollView(c);
        rankScroll.setHorizontalScrollBarEnabled(false);
        LinearLayout rankRow = new LinearLayout(c);
        rankRow.setOrientation(LinearLayout.HORIZONTAL);
        rankScroll.addView(rankRow);
        list.addView(rankScroll);
        list.addView(space(c, 8));

        final LinearLayout rankBox = new LinearLayout(c);
        rankBox.setOrientation(LinearLayout.VERTICAL);
        list.addView(rankBox);

        final Button[] rankBtns = new Button[10];
        for (int i = 0; i < 10; i++) {
            final int rank = i + 1;
            Button rb = new Button(c);
            rb.setText("" + rank);
            rb.setAllCaps(false);
            rb.setTextSize(12);
            rb.setTypeface(Typeface.DEFAULT_BOLD);
            rb.setMinWidth(dp(c, 36));
            rb.setMinimumWidth(dp(c, 36));
            rb.setMinHeight(dp(c, 34));
            rb.setMinimumHeight(dp(c, 34));
            rb.setPadding(dp(c, 10), dp(c, 4), dp(c, 10), dp(c, 4));
            rb.setStateListAnimator(null);
            styleTab(c, rb, rank == 3);
            rankBtns[i] = rb;
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = dp(c, 6);
            rankRow.addView(rb, lp);
            rb.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    for (int j = 0; j < 10; j++) styleTab(c, rankBtns[j], j + 1 == rank);
                    renderRankRows(c, rankBox, rank, tr);
                }
            });
        }
        renderRankRows(c, rankBox, 3, tr);

        addSection(c, list, tr ? "GRAFİK PNG (Resim > Bitmap)" : "CHART PNG (Image > Bitmap)");
        addFormulaRow(c, list, "$br(yenge, chart)$", tr ? "İlk 5 grafik kartı (640×300)" : "Top 5 bar chart (640×300)");
        return sv;
    }

    private static void renderRankRows(Context c, LinearLayout box, int r, boolean tr) {
        box.removeAllViews();
        addFormulaRow(c, box, "$br(yenge, " + r + "app)$", tr ? r + ". uygulama adı" : "#" + r + " app name");
        addFormulaRow(c, box, "$br(yenge, " + r + "t)$", tr ? r + ". uygulama süresi" : "#" + r + " duration");
        addFormulaRow(c, box, "$br(yenge, " + r + "m)$", tr ? r + ". uygulama dakikası" : "#" + r + " minutes");
        addFormulaRow(c, box, "$br(yenge, " + r + "h)$", tr ? "Saat kısmı" : "Hours part");
        addFormulaRow(c, box, "$br(yenge, " + r + "rm)$", tr ? "Kalan dakika" : "Remaining minutes");
        addFormulaRow(c, box, "$br(yenge, " + r + "pct)$", tr ? "Toplam içindeki pay (%)" : "Share of total (%)");
        addFormulaRow(c, box, "$br(yenge, " + r + "pkg)$", tr ? "Paket adı" : "Package name");
        addFormulaRow(c, box, "$br(yenge, " + r + "png)$", tr ? r + ". uygulama PNG simgesi (96×96)" : "#" + r + " PNG icon (96×96)");
    }

    private static LinearLayout buildSourcePane(final Context c, boolean tr, final String fullCode) {
        LinearLayout box = new LinearLayout(c);
        box.setOrientation(LinearLayout.VERTICAL);

        final List<String> titles = new ArrayList<>();
        final List<String> bodies = new ArrayList<>();
        titles.add(tr ? "Tüm dosyalar" : "All files");
        bodies.add(fullCode);

        String[] chunks = fullCode.split("════ ");
        for (String ch : chunks) {
            if (ch.trim().isEmpty()) continue;
            int end = ch.indexOf(" ════");
            if (end > 0) {
                titles.add(ch.substring(0, end).trim());
                bodies.add(ch.substring(end + 5).trim());
            }
        }

        Spinner picker = new Spinner(c);
        picker.setAdapter(new ArrayAdapter<>(c, android.R.layout.simple_spinner_dropdown_item, titles));
        GradientDrawable spBg = new GradientDrawable();
        spBg.setColor(C_CARD);
        spBg.setCornerRadius(dp(c, 10));
        spBg.setStroke(dp(c, 1), C_BORDER);
        picker.setBackground(spBg);
        picker.setPadding(dp(c, 8), dp(c, 4), dp(c, 8), dp(c, 4));
        box.addView(picker, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, 40)));
        box.addView(space(c, 8));

        final ScrollView sv = new ScrollView(c);
        HorizontalScrollView hv = new HorizontalScrollView(c);
        hv.setFillViewport(true);
        final TextView codeView = new TextView(c);
        codeView.setText(fullCode);
        codeView.setTypeface(Typeface.MONOSPACE);
        codeView.setTextSize(10.5f);
        codeView.setTextColor(C_INK);
        codeView.setBackgroundColor(0xFFEEF3F2);
        codeView.setPadding(dp(c, 10), dp(c, 10), dp(c, 10), dp(c, 10));
        codeView.setHorizontallyScrolling(true);
        codeView.setTextIsSelectable(true);
        hv.addView(codeView);
        sv.addView(hv);
        box.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        picker.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                codeView.setText(bodies.get(pos));
                sv.scrollTo(0, 0);
            }
            public void onNothingSelected(AdapterView<?> parent) {}
        });
        return box;
    }

    private static LinearLayout card(Context c, int bg, int stroke) {
        LinearLayout ll = new LinearLayout(c);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(dp(c, 14), dp(c, 12), dp(c, 14), dp(c, 12));
        GradientDrawable d = new GradientDrawable();
        d.setColor(bg);
        d.setCornerRadius(dp(c, 14));
        if (stroke != 0) d.setStroke(dp(c, 1), stroke);
        ll.setBackground(d);
        return ll;
    }

    private static TextView cardTitle(Context c, String text) {
        TextView tv = new TextView(c);
        tv.setText(text);
        tv.setTextSize(13);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setTextColor(C_INK);
        tv.setPadding(0, 0, 0, dp(c, 6));
        return tv;
    }

    private static TextView badge(Context c, String text, int bg, int fg) {
        TextView tv = new TextView(c);
        tv.setText(text);
        tv.setTextSize(11);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setTextColor(fg);
        tv.setPadding(dp(c, 10), dp(c, 3), dp(c, 10), dp(c, 3));
        GradientDrawable d = new GradientDrawable();
        d.setColor(bg);
        d.setCornerRadius(dp(c, 99));
        tv.setBackground(d);
        return tv;
    }

    private static void addStepRow(Context c, LinearLayout parent, String num, String title, String desc) {
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(c, 4), 0, dp(c, 4));

        TextView n = new TextView(c);
        n.setText(num);
        n.setTextSize(11.5f);
        n.setTypeface(Typeface.DEFAULT_BOLD);
        n.setTextColor(Color.WHITE);
        n.setGravity(Gravity.CENTER);
        GradientDrawable nb = new GradientDrawable();
        nb.setColor(C_TEAL);
        nb.setCornerRadius(dp(c, 99));
        n.setBackground(nb);
        LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(dp(c, 22), dp(c, 22));
        nlp.rightMargin = dp(c, 10);
        row.addView(n, nlp);

        LinearLayout texts = new LinearLayout(c);
        texts.setOrientation(LinearLayout.VERTICAL);
        TextView t = new TextView(c);
        t.setText(title);
        t.setTextSize(12.5f);
        t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setTextColor(C_INK);
        texts.addView(t);

        TextView d = new TextView(c);
        d.setText(desc);
        d.setTextSize(11.5f);
        d.setTextColor(C_MUTED);
        texts.addView(d);
        row.addView(texts, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        parent.addView(row);
    }

    private static void addFileRow(Context c, LinearLayout parent, String file, String desc) {
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(0, dp(c, 3), 0, dp(c, 3));

        TextView pill = new TextView(c);
        pill.setText(file);
        pill.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        pill.setTextSize(10.5f);
        pill.setTextColor(C_TEAL_DARK);
        pill.setPadding(dp(c, 7), dp(c, 2), dp(c, 7), dp(c, 2));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(C_OK_BG);
        bg.setCornerRadius(dp(c, 6));
        pill.setBackground(bg);
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        plp.rightMargin = dp(c, 8);
        row.addView(pill, plp);

        TextView d = new TextView(c);
        d.setText(desc);
        d.setTextSize(11.5f);
        d.setTextColor(C_MUTED);
        row.addView(d, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        parent.addView(row);
    }

    private static void addSection(Context c, LinearLayout list, String title) {
        TextView tv = new TextView(c);
        tv.setText(title);
        tv.setTextSize(11.5f);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setTextColor(C_TEAL);
        tv.setPadding(dp(c, 2), dp(c, 10), 0, dp(c, 4));
        list.addView(tv);
    }

    private static void addFormulaRow(final Context c, LinearLayout list, final String formula, String desc) {
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(c, 10), dp(c, 8), dp(c, 8), dp(c, 8));
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(C_CARD);
        bg.setCornerRadius(dp(c, 10));
        bg.setStroke(dp(c, 1), C_BORDER);
        row.setBackground(bg);

        LinearLayout texts = new LinearLayout(c);
        texts.setOrientation(LinearLayout.VERTICAL);
        TextView f = new TextView(c);
        f.setText(formula);
        f.setTypeface(Typeface.MONOSPACE, Typeface.BOLD);
        f.setTextSize(12.5f);
        f.setTextColor(C_TEAL_DARK);
        texts.addView(f);

        TextView d = new TextView(c);
        d.setText(desc);
        d.setTextSize(11.5f);
        d.setTextColor(C_MUTED);
        texts.addView(d);
        row.addView(texts, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        Button copy = new Button(c);
        copy.setText(L.get(c, L.COPY));
        copy.setAllCaps(false);
        copy.setTextSize(11);
        copy.setTypeface(Typeface.DEFAULT_BOLD);
        copy.setTextColor(C_OK_FG);
        copy.setMinHeight(dp(c, 32));
        copy.setMinimumHeight(dp(c, 32));
        copy.setMinWidth(0);
        copy.setMinimumWidth(0);
        copy.setPadding(dp(c, 10), dp(c, 4), dp(c, 10), dp(c, 4));
        GradientDrawable cb = new GradientDrawable();
        cb.setColor(C_OK_BG);
        cb.setCornerRadius(dp(c, 99));
        copy.setBackground(cb);
        copy.setStateListAnimator(null);
        copy.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { copyText(c, formula); }
        });
        row.addView(copy);

        row.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { copyText(c, formula); }
        });

        list.addView(row);
        list.addView(space(c, 6));
    }

    private static void copyText(Context c, String value) {
        ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText("KLWP", value));
            Toast.makeText(c, L.get(c, L.COPIED) + ": " + value, Toast.LENGTH_SHORT).show();
        }
    }

    private static Button tabBtn(Context c, String label, boolean active) {
        Button b = new Button(c);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(12);
        b.setTypeface(Typeface.DEFAULT_BOLD);
        b.setMinHeight(dp(c, 36));
        b.setMinimumHeight(dp(c, 36));
        b.setPadding(dp(c, 8), dp(c, 6), dp(c, 8), dp(c, 6));
        b.setStateListAnimator(null);
        styleTab(c, b, active);
        return b;
    }

    private static void styleTab(Context c, Button b, boolean active) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(active ? C_TEAL : C_SURFACE);
        d.setCornerRadius(dp(c, 99));
        if (!active) d.setStroke(dp(c, 1), C_BORDER);
        b.setBackground(d);
        b.setTextColor(active ? Color.WHITE : C_INK);
    }

    private static String asset(Context c, String name) throws IOException {
        try (Scanner in = new Scanner(c.getAssets().open(name), "UTF-8")) {
            return in.useDelimiter("\\A").hasNext() ? in.next() : "";
        }
    }

    private static View space(Context c, int dpVal) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, dpVal)));
        return v;
    }

    private static View hSpace(Context c, int dpVal) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(dp(c, dpVal), 1));
        return v;
    }

    private static int dp(Context c, int value) {
        return Math.round(value * c.getResources().getDisplayMetrics().density);
    }
}
