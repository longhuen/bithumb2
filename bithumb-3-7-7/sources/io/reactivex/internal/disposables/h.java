package io.reactivex.internal.disposables;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f132711a = -754898800686245608L;

    public h() {
    }

    public boolean a(io.reactivex.disposables.c cVar) {
        return d.d(this, cVar);
    }

    @Override // io.reactivex.disposables.c
    public boolean b() {
        return d.c(get());
    }

    public boolean c(io.reactivex.disposables.c cVar) {
        return d.f(this, cVar);
    }

    @Override // io.reactivex.disposables.c
    public void h() {
        d.a(this);
    }

    public h(io.reactivex.disposables.c cVar) {
        lazySet(cVar);
    }
}
