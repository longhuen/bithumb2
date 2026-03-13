package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile T f150993a;

    protected abstract T a() throws ConcurrentException;

    @Override // org.apache.commons.lang3.concurrent.f
    public T get() throws ConcurrentException {
        T tA = this.f150993a;
        if (tA == null) {
            synchronized (this) {
                try {
                    tA = this.f150993a;
                    if (tA == null) {
                        tA = a();
                        this.f150993a = tA;
                    }
                } finally {
                }
            }
        }
        return tA;
    }
}
