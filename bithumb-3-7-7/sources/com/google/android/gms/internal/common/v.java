package com.google.android.gms.internal.common;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jspecify.nullness.NullMarked;
import y5.InterfaceC8296a;

/* JADX INFO: loaded from: classes4.dex */
@NullMarked
abstract class v implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @InterfaceC8296a
    private Object f95483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f95484b = 2;

    protected v() {
    }

    @InterfaceC8296a
    protected abstract Object a();

    @V3.a
    @InterfaceC8296a
    protected final Object b() {
        this.f95484b = 3;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i7 = this.f95484b;
        if (i7 == 4) {
            throw new IllegalStateException();
        }
        int i8 = i7 - 1;
        if (i7 == 0) {
            throw null;
        }
        if (i8 == 0) {
            return true;
        }
        if (i8 != 2) {
            this.f95484b = 4;
            this.f95483a = a();
            if (this.f95484b != 3) {
                this.f95484b = 1;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f95484b = 2;
        Object obj = this.f95483a;
        this.f95483a = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
