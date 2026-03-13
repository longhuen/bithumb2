package com.google.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class E0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0 f102605a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0 f102606b = new D0();

    E0() {
    }

    static C0 a() {
        return f102605a;
    }

    static C0 b() {
        return f102606b;
    }

    private static C0 c() {
        try {
            return (C0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
