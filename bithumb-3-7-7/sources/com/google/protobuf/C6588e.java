package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6588e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?> f102982a = a("libcore.io.Memory");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f102983b;

    static {
        f102983b = a("org.robolectric.Robolectric") != null;
    }

    C6588e() {
    }

    private static <T> Class<T> a(String str) {
        try {
            return (Class<T>) Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> b() {
        return f102982a;
    }

    static boolean c() {
        return (f102982a == null || f102983b) ? false : true;
    }
}
