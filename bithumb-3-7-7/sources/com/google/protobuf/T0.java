package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class T0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final R0 f102781a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final R0 f102782b = new S0();

    T0() {
    }

    static R0 a() {
        return f102781a;
    }

    static R0 b() {
        return f102782b;
    }

    private static R0 c() {
        try {
            return (R0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
