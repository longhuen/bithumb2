package com.google.android.gms.internal.measurement;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
abstract class B3 extends S3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f95562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f95563b;

    protected B3(int i7, int i8) {
        C6058s3.b(i8, i7, FirebaseAnalytics.Param.INDEX);
        this.f95562a = i7;
        this.f95563b = i8;
    }

    protected abstract Object a(int i7);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f95563b < this.f95562a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f95563b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f95563b;
        this.f95563b = i7 + 1;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f95563b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f95563b - 1;
        this.f95563b = i7;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f95563b - 1;
    }
}
