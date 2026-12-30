package com.yenge.gonder;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/** Read-only provider serving generated PNG app icons and the top-apps bar chart to Kustom. */
public class IconProvider extends ContentProvider {
    static final String AUTHORITY = "com.yenge.gonder.icons";
    private static final Set<String> ALLOWED = new HashSet<>(Arrays.asList(
        "app_1.png", "app_2.png", "app_3.png", "app_4.png", "app_5.png",
        "app_6.png", "app_7.png", "app_8.png", "app_9.png", "app_10.png",
        "chart.png"
    ));

    static Uri uriFor(String fileName) {
        return Uri.parse("content://" + AUTHORITY + "/" + fileName);
    }

    static File iconDir(android.content.Context c) {
        File dir = new File(c.getFilesDir(), "icons");
        if (!dir.exists()) dir.mkdirs();
        return dir;
    }

    @Override public boolean onCreate() { return true; }

    @Override public String getType(Uri uri) { return "image/png"; }

    @Override public ParcelFileDescriptor openFile(Uri uri, String mode) throws FileNotFoundException {
        String name = uri.getLastPathSegment();
        if (name == null || !ALLOWED.contains(name) || getContext() == null) {
            throw new FileNotFoundException("Not found: " + uri);
        }
        File file = new File(iconDir(getContext()), name);
        if (!file.exists()) throw new FileNotFoundException("Missing file: " + name);
        return ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY);
    }

    @Override public Cursor query(Uri u, String[] p, String s, String[] a, String o) { return null; }
    @Override public Uri insert(Uri u, ContentValues v) { return null; }
    @Override public int delete(Uri u, String s, String[] a) { return 0; }
    @Override public int update(Uri u, ContentValues v, String s, String[] a) { return 0; }
}
