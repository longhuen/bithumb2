package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6063t implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f96241a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C6072u f96242b;

    C6063t(C6072u c6072u) {
        this.f96242b = c6072u;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f96241a < this.f96242b.f96250a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i7 = this.f96241a;
        C6072u c6072u = this.f96242b;
        if (i7 >= c6072u.f96250a.length()) {
            throw new NoSuchElementException();
        }
        String str = c6072u.f96250a;
        this.f96241a = i7 + 1;
        return new C6072u(String.valueOf(str.charAt(i7)));
    }
}
