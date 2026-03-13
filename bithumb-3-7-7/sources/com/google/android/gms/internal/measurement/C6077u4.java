package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6077u4 extends V3 implements RandomAccess, T4, InterfaceC6123z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C6077u4 f96256d = new C6077u4(new double[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f96257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f96258c;

    C6077u4() {
        this(new double[10], 0, true);
    }

    private final String i(int i7) {
        return "Index:" + i7 + ", Size:" + this.f96258c;
    }

    private final void j(int i7) {
        if (i7 < 0 || i7 >= this.f96258c) {
            throw new IndexOutOfBoundsException(i(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i8;
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        if (i7 < 0 || i7 > (i8 = this.f96258c)) {
            throw new IndexOutOfBoundsException(i(i7));
        }
        double[] dArr = this.f96257b;
        if (i8 < dArr.length) {
            System.arraycopy(dArr, i7, dArr, i7 + 1, i8 - i7);
        } else {
            double[] dArr2 = new double[((i8 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            System.arraycopy(this.f96257b, i7, dArr2, i7 + 1, this.f96258c - i7);
            this.f96257b = dArr2;
        }
        this.f96257b[i7] = dDoubleValue;
        this.f96258c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = U4.f95909d;
        collection.getClass();
        if (!(collection instanceof C6077u4)) {
            return super.addAll(collection);
        }
        C6077u4 c6077u4 = (C6077u4) collection;
        int i7 = c6077u4.f96258c;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f96258c;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        double[] dArr = this.f96257b;
        if (i9 > dArr.length) {
            this.f96257b = Arrays.copyOf(dArr, i9);
        }
        System.arraycopy(c6077u4.f96257b, 0, this.f96257b, this.f96258c, c6077u4.f96258c);
        this.f96258c = i9;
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
        if (!(obj instanceof C6077u4)) {
            return super.equals(obj);
        }
        C6077u4 c6077u4 = (C6077u4) obj;
        if (this.f96258c != c6077u4.f96258c) {
            return false;
        }
        double[] dArr = c6077u4.f96257b;
        for (int i7 = 0; i7 < this.f96258c; i7++) {
            if (Double.doubleToLongBits(this.f96257b[i7]) != Double.doubleToLongBits(dArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        j(i7);
        return Double.valueOf(this.f96257b[i7]);
    }

    public final void h(double d7) {
        b();
        int i7 = this.f96258c;
        double[] dArr = this.f96257b;
        if (i7 == dArr.length) {
            double[] dArr2 = new double[((i7 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            this.f96257b = dArr2;
        }
        double[] dArr3 = this.f96257b;
        int i8 = this.f96258c;
        this.f96258c = i8 + 1;
        dArr3[i8] = d7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.f96258c; i8++) {
            long jDoubleToLongBits = Double.doubleToLongBits(this.f96257b[i8]);
            byte[] bArr = U4.f95909d;
            i7 = (i7 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i7 = this.f96258c;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f96257b[i8] == dDoubleValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        b();
        j(i7);
        double[] dArr = this.f96257b;
        double d7 = dArr[i7];
        if (i7 < this.f96258c - 1) {
            System.arraycopy(dArr, i7 + 1, dArr, i7, (r3 - i7) - 1);
        }
        this.f96258c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f96257b;
        System.arraycopy(dArr, i8, dArr, i7, this.f96258c - i8);
        this.f96258c -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        b();
        j(i7);
        double[] dArr = this.f96257b;
        double d7 = dArr[i7];
        dArr[i7] = dDoubleValue;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f96258c;
    }

    @Override // com.google.android.gms.internal.measurement.T4
    public final /* bridge */ /* synthetic */ T4 y1(int i7) {
        if (i7 >= this.f96258c) {
            return new C6077u4(Arrays.copyOf(this.f96257b, i7), this.f96258c, true);
        }
        throw new IllegalArgumentException();
    }

    private C6077u4(double[] dArr, int i7, boolean z7) {
        super(z7);
        this.f96257b = dArr;
        this.f96258c = i7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Double) obj).doubleValue());
        return true;
    }
}
