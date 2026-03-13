package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
final class Y0 extends AbstractBinderC5993l0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.M2 f95979l;

    Y0(com.google.android.gms.measurement.internal.M2 m22) {
        this.f95979l = m22;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6002m0
    public final void Z(String str, String str2, Bundle bundle, long j7) {
        this.f95979l.a(str, str2, bundle, j7);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6002m0
    public final int b() {
        return System.identityHashCode(this.f95979l);
    }
}
