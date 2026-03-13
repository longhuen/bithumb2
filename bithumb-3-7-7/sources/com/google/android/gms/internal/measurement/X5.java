package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
final class X5 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ListIterator f95974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f95975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Z5 f95976c;

    X5(Z5 z52, int i7) {
        this.f95976c = z52;
        this.f95975b = i7;
        this.f95974a = z52.f95995a.listIterator(i7);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f95974a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f95974a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f95974a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f95974a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f95974a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f95974a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
