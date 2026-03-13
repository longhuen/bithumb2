package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6176i1 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Object f96913h = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f96914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC6158f1 f96915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f96916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f96917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f96918e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.B("overrideLock")
    private volatile Object f96919f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.B("cachingLock")
    private volatile Object f96920g = null;

    /* synthetic */ C6176i1(String str, Object obj, Object obj2, InterfaceC6158f1 interfaceC6158f1, C6170h1 c6170h1) {
        this.f96914a = str;
        this.f96916c = obj;
        this.f96917d = obj2;
        this.f96915b = interfaceC6158f1;
    }

    public final Object a(Object obj) {
        synchronized (this.f96918e) {
        }
        if (obj != null) {
            return obj;
        }
        if (C6164g1.f96876a == null) {
            return this.f96916c;
        }
        synchronized (f96913h) {
            try {
                if (C6138c.a()) {
                    return this.f96920g == null ? this.f96916c : this.f96920g;
                }
                try {
                    for (C6176i1 c6176i1 : C6182j1.f96971a) {
                        if (C6138c.a()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object objZza = null;
                        try {
                            InterfaceC6158f1 interfaceC6158f1 = c6176i1.f96915b;
                            if (interfaceC6158f1 != null) {
                                objZza = interfaceC6158f1.zza();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f96913h) {
                            c6176i1.f96920g = objZza;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC6158f1 interfaceC6158f12 = this.f96915b;
                if (interfaceC6158f12 == null) {
                    return this.f96916c;
                }
                try {
                    return interfaceC6158f12.zza();
                } catch (IllegalStateException unused3) {
                    return this.f96916c;
                } catch (SecurityException unused4) {
                    return this.f96916c;
                }
            } finally {
            }
        }
    }

    public final String b() {
        return this.f96914a;
    }
}
