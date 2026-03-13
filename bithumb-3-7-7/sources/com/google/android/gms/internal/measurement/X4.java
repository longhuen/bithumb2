package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes4.dex */
public class X4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C6104x4 f95971c = C6104x4.f96342d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile InterfaceC6060s5 f95972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile AbstractC5997l4 f95973b;

    public final int a() {
        if (this.f95973b != null) {
            return ((C5961h4) this.f95973b).f96088e.length;
        }
        if (this.f95972a != null) {
            return this.f95972a.a();
        }
        return 0;
    }

    public final AbstractC5997l4 b() {
        if (this.f95973b != null) {
            return this.f95973b;
        }
        synchronized (this) {
            try {
                if (this.f95973b != null) {
                    return this.f95973b;
                }
                if (this.f95972a == null) {
                    this.f95973b = AbstractC5997l4.f96142b;
                } else {
                    this.f95973b = this.f95972a.e();
                }
                return this.f95973b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void c(InterfaceC6060s5 interfaceC6060s5) {
        if (this.f95972a != null) {
            return;
        }
        synchronized (this) {
            if (this.f95972a == null) {
                try {
                    this.f95972a = interfaceC6060s5;
                    this.f95973b = AbstractC5997l4.f96142b;
                } catch (zzll unused) {
                    this.f95972a = interfaceC6060s5;
                    this.f95973b = AbstractC5997l4.f96142b;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof X4)) {
            return false;
        }
        X4 x42 = (X4) obj;
        InterfaceC6060s5 interfaceC6060s5 = this.f95972a;
        InterfaceC6060s5 interfaceC6060s52 = x42.f95972a;
        if (interfaceC6060s5 == null && interfaceC6060s52 == null) {
            return b().equals(x42.b());
        }
        if (interfaceC6060s5 != null && interfaceC6060s52 != null) {
            return interfaceC6060s5.equals(interfaceC6060s52);
        }
        if (interfaceC6060s5 != null) {
            x42.c(interfaceC6060s5.d());
            return interfaceC6060s5.equals(x42.f95972a);
        }
        c(interfaceC6060s52.d());
        return this.f95972a.equals(interfaceC6060s52);
    }

    public int hashCode() {
        return 1;
    }
}
