package com.google.android.play.core.splitinstall;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReference f101260a = new AtomicReference(null);

    @androidx.annotation.P
    static f0 a() {
        return (f0) f101260a.get();
    }

    public static void b(f0 f0Var) {
        androidx.lifecycle.E.a(f101260a, null, f0Var);
    }
}
