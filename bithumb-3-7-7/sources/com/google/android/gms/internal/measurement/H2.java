package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public final class H2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static HashMap f95690f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object f95695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static boolean f95696l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f95685a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f95686b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f95687c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f95688d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f95689e = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final HashMap f95691g = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final HashMap f95692h = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final HashMap f95693i = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashMap f95694j = new HashMap(16, 1.0f);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String[] f95697m = new String[0];

    public static String a(ContentResolver contentResolver, String str, String str2) {
        synchronized (H2.class) {
            try {
                String str3 = null;
                if (f95690f == null) {
                    f95689e.set(false);
                    f95690f = new HashMap(16, 1.0f);
                    f95695k = new Object();
                    f95696l = false;
                    contentResolver.registerContentObserver(f95685a, true, new F2(null));
                } else if (f95689e.getAndSet(false)) {
                    f95690f.clear();
                    f95691g.clear();
                    f95692h.clear();
                    f95693i.clear();
                    f95694j.clear();
                    f95695k = new Object();
                    f95696l = false;
                }
                Object obj = f95695k;
                if (f95690f.containsKey(str)) {
                    String str4 = (String) f95690f.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                int length = f95697m.length;
                Cursor cursorQuery = contentResolver.query(f95685a, null, null, new String[]{str}, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (!cursorQuery.moveToFirst()) {
                        c(obj, str, null);
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    if (string != null && string.equals(null)) {
                        string = null;
                    }
                    c(obj, str, string);
                    if (string != null) {
                        return string;
                    }
                    return null;
                } finally {
                    cursorQuery.close();
                }
            } finally {
            }
        }
    }

    private static void c(Object obj, String str, String str2) {
        synchronized (H2.class) {
            try {
                if (obj == f95695k) {
                    f95690f.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
