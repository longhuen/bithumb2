package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6025o5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C6016n5 f96189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C6016n5 f96190b;

    static {
        C6016n5 c6016n5 = null;
        try {
            c6016n5 = (C6016n5) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f96189a = c6016n5;
        f96190b = new C6016n5();
    }

    static C6016n5 a() {
        return f96189a;
    }

    static C6016n5 b() {
        return f96190b;
    }
}
