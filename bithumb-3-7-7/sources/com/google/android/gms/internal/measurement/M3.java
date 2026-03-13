package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
final class M3 extends R3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f95749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Object f95750b;

    M3(Object obj) {
        this.f95750b = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f95749a;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f95749a) {
            throw new NoSuchElementException();
        }
        this.f95749a = true;
        return this.f95750b;
    }
}
