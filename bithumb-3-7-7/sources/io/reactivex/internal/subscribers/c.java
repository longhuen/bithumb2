package io.reactivex.internal.subscribers;

import io.reactivex.InterfaceC7256q;
import java.util.concurrent.CountDownLatch;
import org.reactivestreams.w;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c<T> extends CountDownLatch implements InterfaceC7256q<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    T f137473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f137474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    w f137475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f137476d;

    public c() {
        super(1);
    }

    public final T a() {
        if (getCount() != 0) {
            try {
                io.reactivex.internal.util.e.b();
                await();
            } catch (InterruptedException e7) {
                w wVar = this.f137475c;
                this.f137475c = io.reactivex.internal.subscriptions.j.CANCELLED;
                if (wVar != null) {
                    wVar.cancel();
                }
                throw io.reactivex.internal.util.k.f(e7);
            }
        }
        Throwable th = this.f137474b;
        if (th == null) {
            return this.f137473a;
        }
        throw io.reactivex.internal.util.k.f(th);
    }

    @Override // org.reactivestreams.v
    public final void onComplete() {
        countDown();
    }

    @Override // io.reactivex.InterfaceC7256q, org.reactivestreams.v
    public final void v(w wVar) {
        if (io.reactivex.internal.subscriptions.j.m(this.f137475c, wVar)) {
            this.f137475c = wVar;
            if (this.f137476d) {
                return;
            }
            wVar.request(Long.MAX_VALUE);
            if (this.f137476d) {
                this.f137475c = io.reactivex.internal.subscriptions.j.CANCELLED;
                wVar.cancel();
            }
        }
    }
}
