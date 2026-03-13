package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class B5 extends V3 implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final B5 f95564d = new B5(new Object[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object[] f95565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f95566c;

    B5() {
        this(new Object[10], 0, true);
    }

    public static B5 h() {
        return f95564d;
    }

    private final String i(int i7) {
        return "Index:" + i7 + ", Size:" + this.f95566c;
    }

    private final void j(int i7) {
        if (i7 < 0 || i7 >= this.f95566c) {
            throw new IndexOutOfBoundsException(i(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final void add(int i7, Object obj) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f95566c)) {
            throw new IndexOutOfBoundsException(i(i7));
        }
        Object[] objArr = this.f95565b;
        if (i8 < objArr.length) {
            System.arraycopy(objArr, i7, objArr, i7 + 1, i8 - i7);
        } else {
            Object[] objArr2 = new Object[((i8 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i7);
            System.arraycopy(this.f95565b, i7, objArr2, i7 + 1, this.f95566c - i7);
            this.f95565b = objArr2;
        }
        this.f95565b[i7] = obj;
        this.f95566c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i7) {
        j(i7);
        return this.f95565b[i7];
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final Object remove(int i7) {
        b();
        j(i7);
        Object[] objArr = this.f95565b;
        Object obj = objArr[i7];
        if (i7 < this.f95566c - 1) {
            System.arraycopy(objArr, i7 + 1, objArr, i7, (r2 - i7) - 1);
        }
        this.f95566c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final Object set(int i7, Object obj) {
        b();
        j(i7);
        Object[] objArr = this.f95565b;
        Object obj2 = objArr[i7];
        objArr[i7] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f95566c;
    }

    @Override // com.google.android.gms.internal.measurement.T4
    public final /* bridge */ /* synthetic */ T4 y1(int i7) {
        if (i7 >= this.f95566c) {
            return new B5(Arrays.copyOf(this.f95565b, i7), this.f95566c, true);
        }
        throw new IllegalArgumentException();
    }

    private B5(Object[] objArr, int i7, boolean z7) {
        super(z7);
        this.f95565b = objArr;
        this.f95566c = i7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        b();
        int i7 = this.f95566c;
        Object[] objArr = this.f95565b;
        if (i7 == objArr.length) {
            this.f95565b = Arrays.copyOf(objArr, ((i7 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f95565b;
        int i8 = this.f95566c;
        this.f95566c = i8 + 1;
        objArr2[i8] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
