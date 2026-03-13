package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6054s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f96229a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C6072u f96230b;

    C6054s(C6072u c6072u) {
        this.f96230b = c6072u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f96229a < this.f96230b.f96250a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i7 = this.f96229a;
        if (i7 >= this.f96230b.f96250a.length()) {
            throw new NoSuchElementException();
        }
        this.f96229a = i7 + 1;
        return new C6072u(String.valueOf(i7));
    }
}
