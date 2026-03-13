package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes5.dex */
public final class g<T> extends e<T> {
    @Override // io.reactivex.I
    public void onError(Throwable th) {
        this.f132768a = null;
        this.f132769b = th;
        countDown();
    }

    @Override // io.reactivex.I
    public void onNext(T t7) {
        this.f132768a = t7;
    }
}
