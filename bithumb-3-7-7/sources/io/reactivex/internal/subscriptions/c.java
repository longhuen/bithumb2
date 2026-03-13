package io.reactivex.internal.subscriptions;

import com.xshield.dc;
import java.util.concurrent.atomic.AtomicInteger;
import w5.l;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c<T> extends AtomicInteger implements l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f137585a = -6671519529404341862L;

    @Override // w5.o
    public final boolean K(T t7, T t8) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // w5.o
    public final boolean offer(T t7) {
        throw new UnsupportedOperationException(dc.m991(-624411834));
    }
}
