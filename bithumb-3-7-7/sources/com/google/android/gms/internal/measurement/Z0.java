package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class Z0 extends AbstractBinderC5993l0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.N2 f95990l;

    Z0(com.google.android.gms.measurement.internal.N2 n22) {
        this.f95990l = n22;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6002m0
    public final void Z(String str, String str2, Bundle bundle, long j7) {
        this.f95990l.onEvent(str, str2, bundle, j7);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6002m0
    public final int b() {
        return System.identityHashCode(this.f95990l);
    }
}
