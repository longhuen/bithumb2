package org.apache.commons.lang3.concurrent;

import androidx.lifecycle.E;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<b<T>> f150971a = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<T> f150972b = new AtomicReference<>();

    protected abstract T a() throws ConcurrentException;

    @Override // org.apache.commons.lang3.concurrent.f
    public final T get() throws ConcurrentException {
        while (true) {
            T t7 = this.f150972b.get();
            if (t7 != null) {
                return t7;
            }
            if (E.a(this.f150971a, null, this)) {
                this.f150972b.set(a());
            }
        }
    }
}
