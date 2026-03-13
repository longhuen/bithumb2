package com.google.protobuf;

import com.google.protobuf.C6619o0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class B extends AbstractC6582c<Double> implements C6619o0.b, RandomAccess, InterfaceC6578a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final B f102567e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f102568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f102569d;

    static {
        B b7 = new B(new double[0], 0);
        f102567e = b7;
        b7.O();
    }

    B() {
        this(new double[10], 0);
    }

    private void j(int i7, double d7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f102569d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        double[] dArr = this.f102568c;
        if (i8 < dArr.length) {
            System.arraycopy(dArr, i7, dArr, i7 + 1, i8 - i7);
        } else {
            double[] dArr2 = new double[((i8 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            System.arraycopy(this.f102568c, i7, dArr2, i7 + 1, this.f102569d - i7);
            this.f102568c = dArr2;
        }
        this.f102568c[i7] = d7;
        this.f102569d++;
        ((AbstractList) this).modCount++;
    }

    public static B l() {
        return f102567e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f102569d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f102569d;
    }

    @Override // com.google.protobuf.C6619o0.b
    public void P0(double d7) {
        b();
        int i7 = this.f102569d;
        double[] dArr = this.f102568c;
        if (i7 == dArr.length) {
            double[] dArr2 = new double[((i7 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            this.f102568c = dArr2;
        }
        double[] dArr3 = this.f102568c;
        int i8 = this.f102569d;
        this.f102569d = i8 + 1;
        dArr3[i8] = d7;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        b();
        C6619o0.d(collection);
        if (!(collection instanceof B)) {
            return super.addAll(collection);
        }
        B b7 = (B) collection;
        int i7 = b7.f102569d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f102569d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        double[] dArr = this.f102568c;
        if (i9 > dArr.length) {
            this.f102568c = Arrays.copyOf(dArr, i9);
        }
        System.arraycopy(b7.f102568c, 0, this.f102568c, this.f102569d, b7.f102569d);
        this.f102569d = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return super.equals(obj);
        }
        B b7 = (B) obj;
        if (this.f102569d != b7.f102569d) {
            return false;
        }
        double[] dArr = b7.f102568c;
        for (int i7 = 0; i7 < this.f102569d; i7++) {
            if (Double.doubleToLongBits(this.f102568c[i7]) != Double.doubleToLongBits(dArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.C6619o0.b
    public double getDouble(int i7) {
        o(i7);
        return this.f102568c[i7];
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Double d7) {
        j(i7, d7.doubleValue());
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i7 = 0; i7 < this.f102569d; i7++) {
            iS = (iS * 31) + C6619o0.s(Double.doubleToLongBits(this.f102568c[i7]));
        }
        return iS;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d7) {
        P0(d7.doubleValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f102568c[i7] == dDoubleValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Double get(int i7) {
        return Double.valueOf(getDouble(i7));
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Double remove(int i7) {
        b();
        o(i7);
        double[] dArr = this.f102568c;
        double d7 = dArr[i7];
        if (i7 < this.f102569d - 1) {
            System.arraycopy(dArr, i7 + 1, dArr, i7, (r3 - i7) - 1);
        }
        this.f102569d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f102568c;
        System.arraycopy(dArr, i8, dArr, i7, this.f102569d - i8);
        this.f102569d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f102569d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double set(int i7, Double d7) {
        return Double.valueOf(w(i7, d7.doubleValue()));
    }

    @Override // com.google.protobuf.C6619o0.b
    public double w(int i7, double d7) {
        b();
        o(i7);
        double[] dArr = this.f102568c;
        double d8 = dArr[i7];
        dArr[i7] = d7;
        return d8;
    }

    private B(double[] dArr, int i7) {
        this.f102568c = dArr;
        this.f102569d = i7;
    }

    @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C6619o0.k<Double> a2(int i7) {
        if (i7 >= this.f102569d) {
            return new B(Arrays.copyOf(this.f102568c, i7), this.f102569d);
        }
        throw new IllegalArgumentException();
    }
}
