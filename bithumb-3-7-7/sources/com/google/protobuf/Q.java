package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f102709a = "com.google.protobuf.ExtensionRegistry";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Class<?> f102710b = e();

    Q() {
    }

    public static S a() {
        S sC = c("newInstance");
        return sC != null ? sC : new S();
    }

    public static S b() {
        S sC = c("getEmptyRegistry");
        return sC != null ? sC : S.f102773f;
    }

    private static final S c(String str) {
        Class<?> cls = f102710b;
        if (cls == null) {
            return null;
        }
        try {
            return (S) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    static boolean d(S s7) {
        Class<?> cls = f102710b;
        return cls != null && cls.isAssignableFrom(s7.getClass());
    }

    static Class<?> e() {
        try {
            return Class.forName(f102709a);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
