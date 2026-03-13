package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
final class r implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f97208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzas f97209b;

    r(zzas zzasVar) {
        this.f97209b = zzasVar;
        this.f97208a = zzasVar.f97340a.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f97208a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f97208a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
