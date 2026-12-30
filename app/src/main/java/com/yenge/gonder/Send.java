package com.yenge.gonder;

import android.app.AlarmManager;
import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.*;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.*;

public class Send extends BroadcastReceiver {
    private static final int TOP_LIMIT = 10;
    private static final String[] KUSTOM_PACKAGES = {
        "org.kustom.wallpaper", "org.kustom.widget", "org.kustom.lockscreen"
    };

    static final class AppEntry {
        final String label, duration, pkg;
        final long ms;
        AppEntry(String label, String duration, long ms, String pkg) {
            this.label = label; this.duration = duration; this.ms = ms; this.pkg = pkg;
        }
    }

    static final class Result {
        final boolean granted;
        final long totalMs;
        final String status, sentAt, totalText;
        final List<AppEntry> top;
        Result(boolean granted, long totalMs, String totalText, String status, String sentAt, List<AppEntry> top) {
            this.granted = granted; this.totalMs = totalMs; this.totalText = totalText;
            this.status = status; this.sentAt = sentAt; this.top = top;
        }
    }

    @Override public void onReceive(Context c, Intent i) { run(c); }

    static boolean hasUsageAccess(Context c) {
        AppOpsManager ops = (AppOpsManager) c.getSystemService(Context.APP_OPS_SERVICE);
        if (ops == null) return false;
        int mode = Build.VERSION.SDK_INT >= 29
            ? ops.unsafeCheckOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), c.getPackageName())
            : ops.checkOpNoThrow(AppOpsManager.OPSTR_GET_USAGE_STATS, Process.myUid(), c.getPackageName());
        return mode == AppOpsManager.MODE_ALLOWED;
    }

    /** Schedules the next cycle, sums today's usage, exports PNG assets, and broadcasts to Kustom. */
    static Result run(Context c) {
        schedule(c);
        Date nowDate = new Date();
        SimpleDateFormat hm = new SimpleDateFormat("HH:mm", Locale.US);
        String sentAt = hm.format(nowDate);
        String dateStr = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(nowDate);
        String dayName = new SimpleDateFormat("EEEE", L.current(c) == 1 ? new Locale("tr", "TR") : Locale.US).format(nowDate);

        if (!hasUsageAccess(c)) {
            return new Result(false, 0, text(c, 0), L.get(c, L.NODATA), sentAt, Collections.<AppEntry>emptyList());
        }

        UsageStatsManager usm = (UsageStatsManager) c.getSystemService(Context.USAGE_STATS_SERVICE);
        if (usm == null) {
            return new Result(false, 0, text(c, 0), L.get(c, L.NODATA), sentAt, Collections.<AppEntry>emptyList());
        }

        Calendar day = Calendar.getInstance();
        day.set(Calendar.HOUR_OF_DAY, 0); day.set(Calendar.MINUTE, 0); day.set(Calendar.SECOND, 0); day.set(Calendar.MILLISECOND, 0);
        long start = day.getTimeInMillis(), now = System.currentTimeMillis();

        UsageEvents events;
        try {
            events = usm.queryEvents(start - 21600000L, now);
        } catch (SecurityException | IllegalStateException x) {
            return new Result(false, 0, text(c, 0), L.get(c, L.NODATA), sentAt, Collections.<AppEntry>emptyList());
        }
        if (events == null) {
            return new Result(true, 0, text(c, 0), L.get(c, L.NODATA), sentAt, Collections.<AppEntry>emptyList());
        }

        final Map<String, Long> used = new HashMap<>();
        UsageEvents.Event e = new UsageEvents.Event();
        String pkg = null, cls = null; long since = 0;
        long firstOpen = 0, lastActive = 0;
        int unlocks = 0;

        while (events.hasNextEvent() && events.getNextEvent(e)) {
            int t = e.getEventType();
            long ts = e.getTimeStamp();
            if (ts >= start && t == UsageEvents.Event.KEYGUARD_HIDDEN) unlocks++;
            boolean resumed = t == UsageEvents.Event.ACTIVITY_RESUMED;
            if (ts >= start && resumed) {
                if (firstOpen == 0) firstOpen = ts;
                lastActive = ts;
            }
            boolean screenOffOrLock = t == UsageEvents.Event.SCREEN_NON_INTERACTIVE
                || t == UsageEvents.Event.KEYGUARD_SHOWN
                || t == UsageEvents.Event.DEVICE_SHUTDOWN;
            boolean closed = (t == UsageEvents.Event.ACTIVITY_PAUSED || t == UsageEvents.Event.ACTIVITY_STOPPED)
                && Objects.equals(e.getPackageName(), pkg) && Objects.equals(e.getClassName(), cls);
            if ((resumed || screenOffOrLock || closed) && pkg != null) {
                add(used, pkg, ts - Math.max(since, start));
                pkg = null;
            }
            if (resumed) {
                pkg = e.getPackageName();
                cls = e.getClassName();
                since = ts;
            }
        }
        if (pkg != null) add(used, pkg, now - Math.max(since, start));

        PackageManager pm = c.getPackageManager();
        Intent home = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME);
        for (ResolveInfo r : pm.queryIntentActivities(home, 0)) {
            if (r.activityInfo != null) used.remove(r.activityInfo.packageName);
        }

        List<String> sorted = new ArrayList<>(used.keySet());
        Collections.sort(sorted, new Comparator<String>() {
            public int compare(String a, String b) { return used.get(b).compareTo(used.get(a)); }
        });

        long total = 0;
        for (long v : used.values()) total += v;
        long totalMin = total / 60000L;
        String totalText = text(c, total);
        long pct = Math.min(100L, total * 100L / 86400000L);

        List<String> names = new ArrayList<>(), values = new ArrayList<>();
        put(names, values, "total", totalText);
        put(names, values, "min", "" + totalMin);
        put(names, values, "hr", "" + (totalMin / 60));
        put(names, values, "rm", "" + (totalMin % 60));
        put(names, values, "pct", "" + pct);
        put(names, values, "time", sentAt);
        put(names, values, "date", dateStr);
        put(names, values, "day", dayName);
        put(names, values, "apps", "" + sorted.size());
        put(names, values, "unlocks", "" + unlocks);
        put(names, values, "first", firstOpen == 0 ? "" : hm.format(new Date(firstOpen)));
        put(names, values, "last", lastActive == 0 ? "" : hm.format(new Date(lastActive)));

        File iconDir = IconProvider.iconDir(c);
        List<AppEntry> top = new ArrayList<>();
        for (int n = 0; n < TOP_LIMIT; n++) {
            int idx = n + 1;
            String p = n < sorted.size() ? sorted.get(n) : null;
            String label = "";
            String pngUri = "";
            if (p != null) {
                try { label = pm.getApplicationLabel(pm.getApplicationInfo(p, 0)).toString(); }
                catch (Exception x) { label = p; }
                String fileName = "app_" + idx + ".png";
                if (saveAppIconPng(pm, p, new File(iconDir, fileName))) {
                    pngUri = IconProvider.uriFor(fileName).toString();
                }
            }
            long v = p == null ? 0 : used.get(p);
            long m = v / 60000L;
            long share = (total > 0 && p != null) ? Math.min(100L, Math.round(v * 100.0 / total)) : 0L;
            String dur = p == null ? "" : text(c, v);

            put(names, values, idx + "app", label);
            put(names, values, idx + "t", dur);
            put(names, values, idx + "m", "" + m);
            put(names, values, idx + "h", "" + (m / 60));
            put(names, values, idx + "rm", "" + (m % 60));
            put(names, values, idx + "pct", "" + share);
            put(names, values, idx + "pkg", p == null ? "" : p);
            put(names, values, idx + "png", pngUri);

            if (p != null) top.add(new AppEntry(label, dur, v, p));
        }

        if (!top.isEmpty()) {
            AppEntry first = top.get(0);
            long topShare = total > 0 ? Math.min(100L, Math.round(first.ms * 100.0 / total)) : 0L;
            put(names, values, "top", first.label);
            put(names, values, "top_t", first.duration);
            put(names, values, "top_pkg", first.pkg);
            put(names, values, "top_pct", "" + topShare);
        } else {
            put(names, values, "top", "");
            put(names, values, "top_t", "");
            put(names, values, "top_pkg", "");
            put(names, values, "top_pct", "0");
        }

        String chartUri = "";
        if (saveChartPng(c, totalText, top, new File(iconDir, "chart.png"))) {
            chartUri = IconProvider.uriFor("chart.png").toString();
        }
        put(names, values, "chart", chartUri);

        grantProviderAccess(c);
        for (String target : KUSTOM_PACKAGES) {
            c.sendBroadcast(new Intent("org.kustom.action.SEND_VAR").setPackage(target)
                .putExtra("org.kustom.action.EXT_NAME", "yenge")
                .putExtra("org.kustom.action.VAR_NAME_ARRAY", names.toArray(new String[0]))
                .putExtra("org.kustom.action.VAR_VALUE_ARRAY", values.toArray(new String[0])));
        }

        String msg = total == 0 ? L.get(c, L.NODATA) : L.get(c, L.SENT) + totalText;
        List<AppEntry> preview = top.size() > 6 ? top.subList(0, 6) : top;
        return new Result(true, total, totalText, msg, sentAt, preview);
    }

    private static void grantProviderAccess(Context c) {
        Uri base = Uri.parse("content://" + IconProvider.AUTHORITY + "/");
        for (String target : KUSTOM_PACKAGES) {
            try { c.grantUriPermission(target, base, Intent.FLAG_GRANT_READ_URI_PERMISSION); }
            catch (Exception ignored) {}
        }
    }

    private static boolean saveAppIconPng(PackageManager pm, String pkg, File out) {
        try {
            Drawable d = pm.getApplicationIcon(pkg);
            int size = 96;
            Bitmap bmp = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
            Canvas cv = new Canvas(bmp);
            d.setBounds(0, 0, size, size);
            d.draw(cv);
            try (FileOutputStream fos = new FileOutputStream(out)) {
                bmp.compress(Bitmap.CompressFormat.PNG, 100, fos);
            }
            bmp.recycle();
            return true;
        } catch (Exception x) {
            return false;
        }
    }

    private static boolean saveChartPng(Context c, String totalText, List<AppEntry> top, File out) {
        try {
            int w = 640, h = 300;
            Bitmap bmp = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
            Canvas cv = new Canvas(bmp);
            Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

            // Card background matching ic.xml palette
            p.setColor(0xFF1F5C57);
            cv.drawRoundRect(new RectF(0, 0, w, h), 28, 28, p);

            p.setColor(0xFFD6E6E4);
            p.setTextSize(20);
            p.setTypeface(Typeface.DEFAULT);
            cv.drawText(L.get(c, L.TODAY), 30, 42, p);

            p.setColor(0xFFFFFFFF);
            p.setTextSize(34);
            p.setTypeface(Typeface.DEFAULT_BOLD);
            cv.drawText(totalText, 30, 82, p);

            int count = Math.min(5, top.size());
            long maxMs = count > 0 ? Math.max(1L, top.get(0).ms) : 1L;
            float y = 114;
            for (int i = 0; i < count; i++) {
                AppEntry a = top.get(i);
                String name = a.label.length() > 18 ? a.label.substring(0, 17) + "…" : a.label;
                p.setColor(0xFFFFFFFF);
                p.setTextSize(19);
                p.setTypeface(Typeface.DEFAULT);
                cv.drawText(name, 30, y + 16, p);

                p.setColor(0xFFD6E6E4);
                p.setTextAlign(Paint.Align.RIGHT);
                cv.drawText(a.duration, w - 30, y + 16, p);
                p.setTextAlign(Paint.Align.LEFT);

                float barX = 240, barW = w - 240 - 130;
                p.setColor(0x33FFFFFF);
                cv.drawRoundRect(new RectF(barX, y + 4, barX + barW, y + 18), 7, 7, p);
                float ratio = Math.max(0.05f, (float) a.ms / (float) maxMs);
                p.setColor(i == 0 ? 0xFFF2C14E : 0xFF9AD3CC);
                cv.drawRoundRect(new RectF(barX, y + 4, barX + barW * ratio, y + 18), 7, 7, p);
                y += 35;
            }

            try (FileOutputStream fos = new FileOutputStream(out)) {
                bmp.compress(Bitmap.CompressFormat.PNG, 100, fos);
            }
            bmp.recycle();
            return true;
        } catch (Exception x) {
            return false;
        }
    }

    private static void add(Map<String, Long> m, String key, long ms) {
        if (key != null && ms > 0) m.put(key, (m.containsKey(key) ? m.get(key) : 0L) + ms);
    }
    private static void put(List<String> n, List<String> v, String name, String value) { n.add(name); v.add(value); }
    static String text(Context c, long ms) {
        long m = Math.max(0, ms) / 60000;
        String h = " " + L.get(c, L.H) + " ", min = " " + L.get(c, L.M);
        return m >= 60 ? (m / 60) + h + (m % 60) + min : m + min;
    }

    /** Non-wakeup alarm every 5 minutes while the device is awake. */
    private static void schedule(Context c) {
        AlarmManager a = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
        if (a == null) return;
        PendingIntent p = PendingIntent.getBroadcast(c, 0, new Intent(c, Send.class),
            PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        long at = SystemClock.elapsedRealtime() + 300000;
        try { a.setExact(AlarmManager.ELAPSED_REALTIME, at, p); }
        catch (SecurityException x) { a.set(AlarmManager.ELAPSED_REALTIME, at, p); }
    }
}
