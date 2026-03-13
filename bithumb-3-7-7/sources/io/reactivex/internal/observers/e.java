package io.reactivex.internal.observers;

import io.reactivex.I;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes5.dex */
public abstract class e<T> extends CountDownLatch implements I<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f132768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f132769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    io.reactivex.disposables.c f132770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f132771d;

    public e() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                await();
            } catch (InterruptedException e7) {
                h();
                throw io.reactivex.internal.util.k.f(e7);
            }
        }
        Throwable th = this.f132769b;
        if (th == null) {
            return this.f132768a;
        }
        throw io.reactivex.internal.util.k.f(th);
    }

    @Override // io.reactivex.disposables.c
    public final boolean b() {
        return this.f132771d;
    }

    @Override // io.reactivex.disposables.c
    public final void h() {
        this.f132771d = true;
        io.reactivex.disposables.c cVar = this.f132770c;
        if (cVar != null) {
            cVar.h();
        }
    }

    @Override // io.reactivex.I
    public final void i(io.reactivex.disposables.c cVar) {
        this.f132770c = cVar;
        if (this.f132771d) {
            cVar.h();
        }
    }

    @Override // io.reactivex.I
    public final void onComplete() {
        countDown();
    }
}
