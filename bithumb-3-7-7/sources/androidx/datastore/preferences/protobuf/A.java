package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class A extends AbstractC1885c<Double> implements C1919n0.b, RandomAccess, Z0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final A f20448e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double[] f20449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20450d;

    static {
        A a7 = new A(new double[0], 0);
        f20448e = a7;
        a7.O();
    }

    A() {
        this(new double[10], 0);
    }

    private void j(int i7, double d7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f20450d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        double[] dArr = this.f20449c;
        if (i8 < dArr.length) {
            System.arraycopy(dArr, i7, dArr, i7 + 1, i8 - i7);
        } else {
            double[] dArr2 = new double[((i8 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            System.arraycopy(this.f20449c, i7, dArr2, i7 + 1, this.f20450d - i7);
            this.f20449c = dArr2;
        }
        this.f20449c[i7] = d7;
        this.f20450d++;
        ((AbstractList) this).modCount++;
    }

    public static A l() {
        return f20448e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f20450d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f20450d;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.b
    public void P0(double d7) {
        b();
        int i7 = this.f20450d;
        double[] dArr = this.f20449c;
        if (i7 == dArr.length) {
            double[] dArr2 = new double[((i7 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i7);
            this.f20449c = dArr2;
        }
        double[] dArr3 = this.f20449c;
        int i8 = this.f20450d;
        this.f20450d = i8 + 1;
        dArr3[i8] = d7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        b();
        C1919n0.d(collection);
        if (!(collection instanceof A)) {
            return super.addAll(collection);
        }
        A a7 = (A) collection;
        int i7 = a7.f20450d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f20450d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        double[] dArr = this.f20449c;
        if (i9 > dArr.length) {
            this.f20449c = Arrays.copyOf(dArr, i9);
        }
        System.arraycopy(a7.f20449c, 0, this.f20449c, this.f20450d, a7.f20450d);
        this.f20450d = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return super.equals(obj);
        }
        A a7 = (A) obj;
        if (this.f20450d != a7.f20450d) {
            return false;
        }
        double[] dArr = a7.f20449c;
        for (int i7 = 0; i7 < this.f20450d; i7++) {
            if (Double.doubleToLongBits(this.f20449c[i7]) != Double.doubleToLongBits(dArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.b
    public double getDouble(int i7) {
        o(i7);
        return this.f20449c[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Double d7) {
        j(i7, d7.doubleValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i7 = 0; i7 < this.f20450d; i7++) {
            iS = (iS * 31) + C1919n0.s(Double.doubleToLongBits(this.f20449c[i7]));
        }
        return iS;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d7) {
        P0(d7.doubleValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Double get(int i7) {
        return Double.valueOf(getDouble(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Double remove(int i7) {
        b();
        o(i7);
        double[] dArr = this.f20449c;
        double d7 = dArr[i7];
        if (i7 < this.f20450d - 1) {
            System.arraycopy(dArr, i7 + 1, dArr, i7, (r3 - i7) - 1);
        }
        this.f20450d--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f20449c;
        System.arraycopy(dArr, i8, dArr, i7, this.f20450d - i8);
        this.f20450d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20450d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double set(int i7, Double d7) {
        return Double.valueOf(w(i7, d7.doubleValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.b
    public double w(int i7, double d7) {
        b();
        o(i7);
        double[] dArr = this.f20449c;
        double d8 = dArr[i7];
        dArr[i7] = d7;
        return d8;
    }

    private A(double[] dArr, int i7) {
        this.f20449c = dArr;
        this.f20450d = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.k, androidx.datastore.preferences.protobuf.C1919n0.b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1919n0.k<Double> a2(int i7) {
        if (i7 >= this.f20450d) {
            return new A(Arrays.copyOf(this.f20449c, i7), this.f20450d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i7 = 0; i7 < this.f20450d; i7++) {
            if (obj.equals(Double.valueOf(this.f20449c[i7]))) {
                double[] dArr = this.f20449c;
                System.arraycopy(dArr, i7 + 1, dArr, i7, (this.f20450d - i7) - 1);
                this.f20450d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
