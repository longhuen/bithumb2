package io.reactivex.internal.schedulers;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
abstract class a extends AtomicReference<Future<?>> implements io.reactivex.disposables.c, io.reactivex.schedulers.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f137310c = 1811839108042568751L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final FutureTask<Void> f137311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected static final FutureTask<Void> f137312e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Runnable f137313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Thread f137314b;

    static {
        Runnable runnable = io.reactivex.internal.functions.a.f132713b;
        f137311d = new FutureTask<>(runnable, null);
        f137312e = new FutureTask<>(runnable, null);
    }

    a(Runnable runnable) {
        this.f137313a = runnable;
    }

    @Override // io.reactivex.schedulers.a
    public Runnable a() {
        return this.f137313a;
    }

    @Override // io.reactivex.disposables.c
    public final boolean b() {
        Future<?> future = get();
        return future == f137311d || future == f137312e;
    }

    public final void c(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f137311d) {
                return;
            }
            if (future2 == f137312e) {
                future.cancel(this.f137314b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    @Override // io.reactivex.disposables.c
    public final void h() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f137311d || future == (futureTask = f137312e) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f137314b != Thread.currentThread());
    }
}
