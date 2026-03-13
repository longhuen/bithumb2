package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6114y5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C6105x5 f96354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C6105x5 f96355b;

    static {
        C6105x5 c6105x5 = null;
        try {
            c6105x5 = (C6105x5) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f96354a = c6105x5;
        f96355b = new C6105x5();
    }

    static C6105x5 a() {
        return f96354a;
    }

    static C6105x5 b() {
        return f96355b;
    }
}
