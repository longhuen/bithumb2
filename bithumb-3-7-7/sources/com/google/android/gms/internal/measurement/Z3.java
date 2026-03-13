package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class Z3 extends V3 implements RandomAccess, T4, InterfaceC6123z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Z3 f95992d = new Z3(new boolean[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f95993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f95994c;

    Z3() {
        this(new boolean[10], 0, true);
    }

    private final String i(int i7) {
        return "Index:" + i7 + ", Size:" + this.f95994c;
    }

    private final void j(int i7) {
        if (i7 < 0 || i7 >= this.f95994c) {
            throw new IndexOutOfBoundsException(i(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i8;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        if (i7 < 0 || i7 > (i8 = this.f95994c)) {
            throw new IndexOutOfBoundsException(i(i7));
        }
        boolean[] zArr = this.f95993b;
        if (i8 < zArr.length) {
            System.arraycopy(zArr, i7, zArr, i7 + 1, i8 - i7);
        } else {
            boolean[] zArr2 = new boolean[((i8 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            System.arraycopy(this.f95993b, i7, zArr2, i7 + 1, this.f95994c - i7);
            this.f95993b = zArr2;
        }
        this.f95993b[i7] = zBooleanValue;
        this.f95994c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = U4.f95909d;
        collection.getClass();
        if (!(collection instanceof Z3)) {
            return super.addAll(collection);
        }
        Z3 z32 = (Z3) collection;
        int i7 = z32.f95994c;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f95994c;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        boolean[] zArr = this.f95993b;
        if (i9 > zArr.length) {
            this.f95993b = Arrays.copyOf(zArr, i9);
        }
        System.arraycopy(z32.f95993b, 0, this.f95993b, this.f95994c, z32.f95994c);
        this.f95994c = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z3)) {
            return super.equals(obj);
        }
        Z3 z32 = (Z3) obj;
        if (this.f95994c != z32.f95994c) {
            return false;
        }
        boolean[] zArr = z32.f95993b;
        for (int i7 = 0; i7 < this.f95994c; i7++) {
            if (this.f95993b[i7] != zArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        j(i7);
        return Boolean.valueOf(this.f95993b[i7]);
    }

    public final void h(boolean z7) {
        b();
        int i7 = this.f95994c;
        boolean[] zArr = this.f95993b;
        if (i7 == zArr.length) {
            boolean[] zArr2 = new boolean[((i7 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            this.f95993b = zArr2;
        }
        boolean[] zArr3 = this.f95993b;
        int i8 = this.f95994c;
        this.f95994c = i8 + 1;
        zArr3[i8] = z7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i7 = 0; i7 < this.f95994c; i7++) {
            iA = (iA * 31) + U4.a(this.f95993b[i7]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i7 = this.f95994c;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f95993b[i8] == zBooleanValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        b();
        j(i7);
        boolean[] zArr = this.f95993b;
        boolean z7 = zArr[i7];
        if (i7 < this.f95994c - 1) {
            System.arraycopy(zArr, i7 + 1, zArr, i7, (r2 - i7) - 1);
        }
        this.f95994c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f95993b;
        System.arraycopy(zArr, i8, zArr, i7, this.f95994c - i8);
        this.f95994c -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b();
        j(i7);
        boolean[] zArr = this.f95993b;
        boolean z7 = zArr[i7];
        zArr[i7] = zBooleanValue;
        return Boolean.valueOf(z7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f95994c;
    }

    @Override // com.google.android.gms.internal.measurement.T4
    public final /* bridge */ /* synthetic */ T4 y1(int i7) {
        if (i7 >= this.f95994c) {
            return new Z3(Arrays.copyOf(this.f95993b, i7), this.f95994c, true);
        }
        throw new IllegalArgumentException();
    }

    private Z3(boolean[] zArr, int i7, boolean z7) {
        super(z7);
        this.f95993b = zArr;
        this.f95994c = i7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Boolean) obj).booleanValue());
        return true;
    }
}
