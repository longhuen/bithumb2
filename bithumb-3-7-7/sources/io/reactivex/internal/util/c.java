package io.reactivex.internal.util;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends AtomicReference<Throwable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f137624a = 3949248817947090603L;

    public boolean a(Throwable th) {
        return k.a(this, th);
    }

    public boolean b() {
        return get() == k.f137633a;
    }

    public Throwable c() {
        return k.c(this);
    }
}
