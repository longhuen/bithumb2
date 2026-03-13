package io.reactivex.internal.subscribers;

import io.reactivex.InterfaceC7256q;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: loaded from: classes5.dex */
public final class k<T> extends AtomicReference<w> implements InterfaceC7256q<T>, w {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f137499h = 22876611072430776L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final l<T> f137500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f137501b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f137502c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile w5.o<T> f137503d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile boolean f137504e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f137505f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f137506g;

    public k(l<T> lVar, int i7) {
        this.f137500a = lVar;
        this.f137501b = i7;
        this.f137502c = i7 - (i7 >> 2);
    }

    public boolean a() {
        return this.f137504e;
    }

    public w5.o<T> b() {
        return this.f137503d;
    }

    public void c() {
        if (this.f137506g != 1) {
            long j7 = this.f137505f + 1;
            if (j7 != this.f137502c) {
                this.f137505f = j7;
            } else {
                this.f137505f = 0L;
                get().request(j7);
            }
        }
    }

    @Override // org.reactivestreams.w
    public void cancel() {
        io.reactivex.internal.subscriptions.j.a(this);
    }

    public void d() {
        this.f137504e = true;
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        this.f137500a.b(this);
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        this.f137500a.d(this, th);
    }

    @Override // org.reactivestreams.v
    public void onNext(T t7) {
        if (this.f137506g == 0) {
            this.f137500a.a(this, t7);
        } else {
            this.f137500a.c();
        }
    }

    @Override // org.reactivestreams.w
    public void request(long j7) {
        if (this.f137506g != 1) {
            long j8 = this.f137505f + j7;
            if (j8 < this.f137502c) {
                this.f137505f = j8;
            } else {
                this.f137505f = 0L;
                get().request(j8);
            }
        }
    }

    @Override // io.reactivex.InterfaceC7256q, org.reactivestreams.v
    public void v(w wVar) {
        if (io.reactivex.internal.subscriptions.j.h(this, wVar)) {
            if (wVar instanceof w5.l) {
                w5.l lVar = (w5.l) wVar;
                int iC = lVar.C(3);
                if (iC == 1) {
                    this.f137506g = iC;
                    this.f137503d = lVar;
                    this.f137504e = true;
                    this.f137500a.b(this);
                    return;
                }
                if (iC == 2) {
                    this.f137506g = iC;
                    this.f137503d = lVar;
                    io.reactivex.internal.util.v.j(wVar, this.f137501b);
                    return;
                }
            }
            this.f137503d = io.reactivex.internal.util.v.c(this.f137501b);
            io.reactivex.internal.util.v.j(wVar, this.f137501b);
        }
    }
}
