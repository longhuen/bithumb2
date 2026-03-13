package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
final class A4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC6113y4 f95537a = new C6122z4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC6113y4 f95538b;

    static {
        AbstractC6113y4 abstractC6113y4 = null;
        try {
            abstractC6113y4 = (AbstractC6113y4) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f95538b = abstractC6113y4;
    }

    static AbstractC6113y4 a() {
        AbstractC6113y4 abstractC6113y4 = f95538b;
        if (abstractC6113y4 != null) {
            return abstractC6113y4;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static AbstractC6113y4 b() {
        return f95537a;
    }
}
