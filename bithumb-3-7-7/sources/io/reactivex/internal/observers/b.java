package io.reactivex.internal.observers;

import com.xshield.dc;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b<T> extends AtomicInteger implements w5.j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f132765a = -1001730202384742097L;

    @Override // w5.o
    public final boolean K(T t7, T t8) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // w5.o
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException(dc.m991(-622167346));
    }
}
