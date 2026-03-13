package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1916m0 extends AbstractC1885c<Integer> implements C1919n0.g, RandomAccess, Z0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1916m0 f20971e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f20972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20973d;

    static {
        C1916m0 c1916m0 = new C1916m0(new int[0], 0);
        f20971e = c1916m0;
        c1916m0.O();
    }

    C1916m0() {
        this(new int[10], 0);
    }

    private void j(int i7, int i8) {
        int i9;
        b();
        if (i7 < 0 || i7 > (i9 = this.f20973d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        int[] iArr = this.f20972c;
        if (i9 < iArr.length) {
            System.arraycopy(iArr, i7, iArr, i7 + 1, i9 - i7);
        } else {
            int[] iArr2 = new int[((i9 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            System.arraycopy(this.f20972c, i7, iArr2, i7 + 1, this.f20973d - i7);
            this.f20972c = iArr2;
        }
        this.f20972c[i7] = i8;
        this.f20973d++;
        ((AbstractList) this).modCount++;
    }

    public static C1916m0 l() {
        return f20971e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f20973d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f20973d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        b();
        C1919n0.d(collection);
        if (!(collection instanceof C1916m0)) {
            return super.addAll(collection);
        }
        C1916m0 c1916m0 = (C1916m0) collection;
        int i7 = c1916m0.f20973d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f20973d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        int[] iArr = this.f20972c;
        if (i9 > iArr.length) {
            this.f20972c = Arrays.copyOf(iArr, i9);
        }
        System.arraycopy(c1916m0.f20972c, 0, this.f20972c, this.f20973d, c1916m0.f20973d);
        this.f20973d = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1916m0)) {
            return super.equals(obj);
        }
        C1916m0 c1916m0 = (C1916m0) obj;
        if (this.f20973d != c1916m0.f20973d) {
            return false;
        }
        int[] iArr = c1916m0.f20972c;
        for (int i7 = 0; i7 < this.f20973d; i7++) {
            if (this.f20972c[i7] != iArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.g
    public int getInt(int i7) {
        o(i7);
        return this.f20972c[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Integer num) {
        j(i7, num.intValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.f20973d; i8++) {
            i7 = (i7 * 31) + this.f20972c[i8];
        }
        return i7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        x0(num.intValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.g
    public int k(int i7, int i8) {
        b();
        o(i7);
        int[] iArr = this.f20972c;
        int i9 = iArr[i7];
        iArr[i7] = i8;
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer get(int i7) {
        return Integer.valueOf(getInt(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i7) {
        b();
        o(i7);
        int[] iArr = this.f20972c;
        int i8 = iArr[i7];
        if (i7 < this.f20973d - 1) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, (r2 - i7) - 1);
        }
        this.f20973d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i8);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f20972c;
        System.arraycopy(iArr, i8, iArr, i7, this.f20973d - i8);
        this.f20973d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20973d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer set(int i7, Integer num) {
        return Integer.valueOf(k(i7, num.intValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.g
    public void x0(int i7) {
        b();
        int i8 = this.f20973d;
        int[] iArr = this.f20972c;
        if (i8 == iArr.length) {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            this.f20972c = iArr2;
        }
        int[] iArr3 = this.f20972c;
        int i9 = this.f20973d;
        this.f20973d = i9 + 1;
        iArr3[i9] = i7;
    }

    private C1916m0(int[] iArr, int i7) {
        this.f20972c = iArr;
        this.f20973d = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.k, androidx.datastore.preferences.protobuf.C1919n0.b
    /* JADX INFO: renamed from: a */
    public C1919n0.k<Integer> a2(int i7) {
        if (i7 >= this.f20973d) {
            return new C1916m0(Arrays.copyOf(this.f20972c, i7), this.f20973d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i7 = 0; i7 < this.f20973d; i7++) {
            if (obj.equals(Integer.valueOf(this.f20972c[i7]))) {
                int[] iArr = this.f20972c;
                System.arraycopy(iArr, i7 + 1, iArr, i7, (this.f20973d - i7) - 1);
                this.f20973d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
