package org.apache.commons.lang3.concurrent;

import androidx.lifecycle.E;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<T> f150970a = new AtomicReference<>();

    protected abstract T a() throws ConcurrentException;

    @Override // org.apache.commons.lang3.concurrent.f
    public T get() throws ConcurrentException {
        T t7 = this.f150970a.get();
        if (t7 != null) {
            return t7;
        }
        T tA = a();
        return !E.a(this.f150970a, null, tA) ? this.f150970a.get() : tA;
    }
}
