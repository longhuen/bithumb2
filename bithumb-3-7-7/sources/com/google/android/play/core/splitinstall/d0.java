package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public enum d0 implements V {
    INSTANCE;


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicReference f101254b = new AtomicReference(null);

    public final void a(W w7) {
        f101254b.set(w7);
    }

    @Override // com.google.android.play.core.splitinstall.V
    @androidx.annotation.P
    public final W zza() {
        return (W) f101254b.get();
    }
}
