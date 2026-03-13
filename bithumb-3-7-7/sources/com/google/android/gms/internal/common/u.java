package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class u extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Looper f95482a;

    public u() {
        this.f95482a = Looper.getMainLooper();
    }

    public u(Looper looper) {
        super(looper);
        this.f95482a = Looper.getMainLooper();
    }

    public u(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f95482a = Looper.getMainLooper();
    }
}
