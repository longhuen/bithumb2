package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class Z5 extends AbstractList implements RandomAccess, Z4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Z4 f95995a;

    public Z5(Z4 z42) {
        this.f95995a = z42;
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final Object T2(int i7) {
        return this.f95995a.T2(i7);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final Z4 g() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i7) {
        return ((Y4) this.f95995a).get(i7);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new Y5(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i7) {
        return new X5(this, i7);
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final void o7(AbstractC5997l4 abstractC5997l4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f95995a.size();
    }

    @Override // com.google.android.gms.internal.measurement.Z4
    public final List zzh() {
        return this.f95995a.zzh();
    }
}
