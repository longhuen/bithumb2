package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5926d5 extends AbstractC5944f5 {
    /* synthetic */ C5926d5(C5917c5 c5917c5) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5944f5
    final void a(Object obj, long j7) {
        ((T4) C5936e6.k(obj, j7)).zzb();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC5944f5
    final void b(Object obj, Object obj2, long j7) {
        T4 t4Y1 = (T4) C5936e6.k(obj, j7);
        T4 t42 = (T4) C5936e6.k(obj2, j7);
        int size = t4Y1.size();
        int size2 = t42.size();
        if (size > 0 && size2 > 0) {
            if (!t4Y1.zzc()) {
                t4Y1 = t4Y1.y1(size2 + size);
            }
            t4Y1.addAll(t42);
        }
        if (size > 0) {
            t42 = t4Y1;
        }
        C5936e6.x(obj, j7, t42);
    }

    private C5926d5() {
        super(null);
    }
}
