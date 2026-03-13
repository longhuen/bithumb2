package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5992l implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f96137a;

    C5992l(Iterator it) {
        this.f96137a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f96137a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C6072u((String) this.f96137a.next());
    }
}
