package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class Y5 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f95984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Z5 f95985b;

    Y5(Z5 z52) {
        this.f95985b = z52;
        this.f95984a = z52.f95995a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f95984a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f95984a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
