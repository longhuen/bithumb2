package io.reactivex.internal.subscribers;

/* JADX INFO: loaded from: classes5.dex */
public final class e<T> extends c<T> {
    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        this.f137473a = null;
        this.f137474b = th;
        countDown();
    }

    @Override // org.reactivestreams.v
    public void onNext(T t7) {
        this.f137473a = t7;
    }
}
