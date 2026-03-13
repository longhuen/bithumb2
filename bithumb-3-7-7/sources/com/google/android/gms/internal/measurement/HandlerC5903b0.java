package com.google.android.gms.internal.measurement;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class HandlerC5903b0 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f96011a;

    public HandlerC5903b0() {
        this.f96011a = Looper.getMainLooper();
    }

    public HandlerC5903b0(Looper looper) {
        super(looper);
        this.f96011a = Looper.getMainLooper();
    }
}
