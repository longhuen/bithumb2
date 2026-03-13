package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC7257s;

/* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC7131a<T, R> extends AbstractC7257s<R> implements w5.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final io.reactivex.y<T> f134899a;

    AbstractC7131a(io.reactivex.y<T> yVar) {
        this.f134899a = yVar;
    }

    @Override // w5.f
    public final io.reactivex.y<T> source() {
        return this.f134899a;
    }
}
