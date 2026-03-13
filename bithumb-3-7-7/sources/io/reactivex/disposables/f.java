package io.reactivex.disposables;

import com.xshield.dc;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
abstract class f<T> extends AtomicReference<T> implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f132685a = 6537757548749041217L;

    f(T t7) {
        super(io.reactivex.internal.functions.b.g(t7, dc.m990(1115412121)));
    }

    protected abstract void a(@u5.f T t7);

    @Override // io.reactivex.disposables.c
    public final boolean b() {
        return get() == null;
    }

    @Override // io.reactivex.disposables.c
    public final void h() {
        T andSet;
        if (get() == null || (andSet = getAndSet(null)) == null) {
            return;
        }
        a(andSet);
    }
}
