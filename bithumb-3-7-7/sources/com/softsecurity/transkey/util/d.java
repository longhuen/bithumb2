package com.softsecurity.transkey.util;

import android.util.Log;
import com.softsecurity.transkey.C6897a;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f127316a = new d();

    public static void a(String str, String str2) {
        if (C6897a.f126416c) {
            StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.pattern.zhanghai.f.e("OHOHOHOHOU"));
            sbInsert.append(str2);
            sbInsert.append(a.h("<.!.!.!.!."));
            Log.w(str, e(String.format(sbInsert.toString(), new Object[0])));
        }
    }

    public static void b(String str, String str2) {
        if (C6897a.f126416c) {
            StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.pattern.zhanghai.f.e("OHOHOHOHOU"));
            sbInsert.append(str2);
            sbInsert.append(a.h("<.!.!.!.!."));
            Log.i(str, e(String.format(sbInsert.toString(), new Object[0])));
        }
    }

    public static void c(String str, String str2) {
        if (C6897a.f126416c) {
            StringBuilder sbInsert = new StringBuilder().insert(0, a.h("!.!.!.!.!3"));
            sbInsert.append(str2);
            sbInsert.append(com.softsecurity.transkey.pattern.zhanghai.f.e("RHOHOHOHOH"));
            Log.d(str, e(String.format(sbInsert.toString(), new Object[0])));
        }
    }

    public static void d(String str, String str2) {
        if (C6897a.f126416c) {
            StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.pattern.zhanghai.f.e("OHOHOHOHOU"));
            sbInsert.append(str2);
            sbInsert.append(a.h("<.!.!.!.!."));
            Log.v(str, e(String.format(sbInsert.toString(), new Object[0])));
        }
    }

    private static /* synthetic */ String e(String str) {
        return str == null ? "" : str;
    }

    public static void f(String str, String str2) {
        if (C6897a.f126416c) {
            StringBuilder sbInsert = new StringBuilder().insert(0, com.softsecurity.transkey.pattern.zhanghai.f.e("OHOHOHOHOU"));
            sbInsert.append(str2);
            sbInsert.append(a.h("<.!.!.!.!."));
            Log.e(str, e(String.format(sbInsert.toString(), new Object[0])));
        }
    }

    public static void g(String str, String str2, Throwable th) {
        if (C6897a.f126416c) {
            StringBuilder sbInsert = new StringBuilder().insert(0, a.h("!.!.!.!.!3"));
            sbInsert.append(str2);
            sbInsert.append(com.softsecurity.transkey.pattern.zhanghai.f.e("^U"));
            sbInsert.append(Log.getStackTraceString(th));
            sbInsert.append(a.h("<.!.!.!.!."));
            Log.d(str, e(String.format(sbInsert.toString(), new Object[0])));
        }
    }
}
