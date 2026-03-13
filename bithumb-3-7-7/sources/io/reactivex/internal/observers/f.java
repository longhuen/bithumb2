package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes5.dex */
public final class f<T> extends e<T> {
    @Override // io.reactivex.I
    public void onError(Throwable th) {
        if (this.f132768a == null) {
            this.f132769b = th;
        }
        countDown();
    }

    @Override // io.reactivex.I
    public void onNext(T t7) {
        if (this.f132768a == null) {
            this.f132768a = t7;
            this.f132770c.h();
            countDown();
        }
    }
}
