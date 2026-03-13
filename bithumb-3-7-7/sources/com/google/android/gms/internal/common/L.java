package com.google.android.gms.internal.common;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.NoSuchElementException;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes4.dex */
@NullMarked
abstract class L extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f95461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f95462b;

    protected L(int i7, int i8) {
        E.b(i8, i7, FirebaseAnalytics.Param.INDEX);
        this.f95461a = i7;
        this.f95462b = i8;
    }

    protected abstract Object a(int i7);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f95462b < this.f95461a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f95462b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f95462b;
        this.f95462b = i7 + 1;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f95462b;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i7 = this.f95462b - 1;
        this.f95462b = i7;
        return a(i7);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f95462b - 1;
    }
}
