package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
final class M2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ N2 f95748a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    M2(N2 n22, Handler handler) {
        super(null);
        this.f95748a = n22;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z7) {
        this.f95748a.e();
    }
}
