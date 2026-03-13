package io.reactivex.internal.observers;

import io.reactivex.I;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class s<T> extends AtomicReference<io.reactivex.disposables.c> implements I<T>, io.reactivex.disposables.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f132811f = -5417183359794346637L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final t<T> f132812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f132813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    w5.o<T> f132814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f132815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f132816e;

    public s(t<T> tVar, int i7) {
        this.f132812a = tVar;
        this.f132813b = i7;
    }

    public int a() {
        return this.f132816e;
    }

    @Override // io.reactivex.disposables.c
    public boolean b() {
        return io.reactivex.internal.disposables.d.c(get());
    }

    public boolean c() {
        return this.f132815d;
    }

    public w5.o<T> d() {
        return this.f132814c;
    }

    public void e() {
        this.f132815d = true;
    }

    @Override // io.reactivex.disposables.c
    public void h() {
        io.reactivex.internal.disposables.d.a(this);
    }

    @Override // io.reactivex.I
    public void i(io.reactivex.disposables.c cVar) {
        if (io.reactivex.internal.disposables.d.g(this, cVar)) {
            if (cVar instanceof w5.j) {
                w5.j jVar = (w5.j) cVar;
                int iC = jVar.C(3);
                if (iC == 1) {
                    this.f132816e = iC;
                    this.f132814c = jVar;
                    this.f132815d = true;
                    this.f132812a.e(this);
                    return;
                }
                if (iC == 2) {
                    this.f132816e = iC;
                    this.f132814c = jVar;
                    return;
                }
            }
            this.f132814c = io.reactivex.internal.util.v.c(-this.f132813b);
        }
    }

    @Override // io.reactivex.I
    public void onComplete() {
        this.f132812a.e(this);
    }

    @Override // io.reactivex.I
    public void onError(Throwable th) {
        this.f132812a.d(this, th);
    }

    @Override // io.reactivex.I
    public void onNext(T t7) {
        if (this.f132816e == 0) {
            this.f132812a.f(this, t7);
        } else {
            this.f132812a.c();
        }
    }
}
