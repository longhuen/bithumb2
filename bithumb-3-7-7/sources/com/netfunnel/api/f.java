package com.netfunnel.api;

import android.util.Log;
import com.xshield.dc;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f116470a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f116471b = ":netfunnel";

    public static String a(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        return dc.m990(1113150625) + stackTraceElement.getFileName().replace(dc.m998(2051875079), "") + dc.m991(-621027050) + stackTraceElement.getMethodName() + dc.m998(2052263175) + str;
    }

    public static final void b(String str) {
        if (f116470a) {
            Log.d(dc.m998(2051875023), a(str));
        }
    }

    public static final void c(String str) {
        if (f116470a) {
            Log.e(dc.m998(2051875023), a(str));
        }
    }

    public static final void d(String str) {
        if (f116470a) {
            Log.v(dc.m998(2051875023), a(str));
        }
    }

    public static final void e(String str) {
        if (f116470a) {
            Log.w(dc.m998(2051875023), a(str));
        }
    }

    public static final void f(String str) {
        if (f116470a) {
            Log.wtf(dc.m998(2051875023), a(str));
        }
    }
}
