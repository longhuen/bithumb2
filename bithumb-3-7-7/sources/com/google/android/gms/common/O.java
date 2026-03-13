package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
abstract class O extends M {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final WeakReference f94272n = new WeakReference(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private WeakReference f94273m;

    O(byte[] bArr) {
        super(bArr);
        this.f94273m = f94272n;
    }

    protected abstract byte[] I3();

    @Override // com.google.android.gms.common.M
    final byte[] T2() {
        byte[] bArrI3;
        synchronized (this) {
            try {
                bArrI3 = (byte[]) this.f94273m.get();
                if (bArrI3 == null) {
                    bArrI3 = I3();
                    this.f94273m = new WeakReference(bArrI3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrI3;
    }
}
