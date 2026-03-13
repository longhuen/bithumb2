package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractC5944f5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC5944f5 f96064a = new C5908b5(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AbstractC5944f5 f96065b = new C5926d5(0 == true ? 1 : 0);

    /* synthetic */ AbstractC5944f5(C5935e5 c5935e5) {
    }

    static AbstractC5944f5 c() {
        return f96064a;
    }

    static AbstractC5944f5 d() {
        return f96065b;
    }

    abstract void a(Object obj, long j7);

    abstract void b(Object obj, Object obj2, long j7);
}
