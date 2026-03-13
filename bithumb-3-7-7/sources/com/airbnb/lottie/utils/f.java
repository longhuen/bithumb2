package com.airbnb.lottie.utils;

import com.airbnb.lottie.Q;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Q f36351a = new e();

    public static void a(String str) {
        f36351a.c(str);
    }

    public static void b(String str, Throwable th) {
        f36351a.e(str, th);
    }

    public static void c(String str, Throwable th) {
        f36351a.b(str, th);
    }

    public static void d(Q q7) {
        f36351a = q7;
    }

    public static void e(String str) {
        f36351a.a(str);
    }

    public static void f(String str, Throwable th) {
        f36351a.d(str, th);
    }
}
