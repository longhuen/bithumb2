package org.reactivestreams;

/* JADX INFO: loaded from: classes6.dex */
public interface v<T> {
    void onComplete();

    void onError(Throwable th);

    void onNext(T t7);

    void v(w wVar);
}
