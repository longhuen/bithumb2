package com.google.protobuf;

import com.google.protobuf.C6619o0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6624q extends AbstractC6582c<Boolean> implements C6619o0.a, RandomAccess, InterfaceC6578a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6624q f103148e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean[] f103149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f103150d;

    static {
        C6624q c6624q = new C6624q(new boolean[0], 0);
        f103148e = c6624q;
        c6624q.O();
    }

    C6624q() {
        this(new boolean[10], 0);
    }

    private void j(int i7, boolean z7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f103150d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        boolean[] zArr = this.f103149c;
        if (i8 < zArr.length) {
            System.arraycopy(zArr, i7, zArr, i7 + 1, i8 - i7);
        } else {
            boolean[] zArr2 = new boolean[((i8 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            System.arraycopy(this.f103149c, i7, zArr2, i7 + 1, this.f103150d - i7);
            this.f103149c = zArr2;
        }
        this.f103149c[i7] = z7;
        this.f103150d++;
        ((AbstractList) this).modCount++;
    }

    public static C6624q l() {
        return f103148e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f103150d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f103150d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        b();
        C6619o0.d(collection);
        if (!(collection instanceof C6624q)) {
            return super.addAll(collection);
        }
        C6624q c6624q = (C6624q) collection;
        int i7 = c6624q.f103150d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f103150d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        boolean[] zArr = this.f103149c;
        if (i9 > zArr.length) {
            this.f103149c = Arrays.copyOf(zArr, i9);
        }
        System.arraycopy(c6624q.f103149c, 0, this.f103149c, this.f103150d, c6624q.f103150d);
        this.f103150d = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.protobuf.C6619o0.a
    public void b0(boolean z7) {
        b();
        int i7 = this.f103150d;
        boolean[] zArr = this.f103149c;
        if (i7 == zArr.length) {
            boolean[] zArr2 = new boolean[((i7 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            this.f103149c = zArr2;
        }
        boolean[] zArr3 = this.f103149c;
        int i8 = this.f103150d;
        this.f103150d = i8 + 1;
        zArr3[i8] = z7;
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
        if (!(obj instanceof C6624q)) {
            return super.equals(obj);
        }
        C6624q c6624q = (C6624q) obj;
        if (this.f103150d != c6624q.f103150d) {
            return false;
        }
        boolean[] zArr = c6624q.f103149c;
        for (int i7 = 0; i7 < this.f103150d; i7++) {
            if (this.f103149c[i7] != zArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Boolean bool) {
        j(i7, bool.booleanValue());
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iK = 1;
        for (int i7 = 0; i7 < this.f103150d; i7++) {
            iK = (iK * 31) + C6619o0.k(this.f103149c[i7]);
        }
        return iK;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        b0(bool.booleanValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f103149c[i7] == zBooleanValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i7) {
        return Boolean.valueOf(x(i7));
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i7) {
        b();
        o(i7);
        boolean[] zArr = this.f103149c;
        boolean z7 = zArr[i7];
        if (i7 < this.f103150d - 1) {
            System.arraycopy(zArr, i7 + 1, zArr, i7, (r2 - i7) - 1);
        }
        this.f103150d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f103149c;
        System.arraycopy(zArr, i8, zArr, i7, this.f103150d - i8);
        this.f103150d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f103150d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i7, Boolean bool) {
        return Boolean.valueOf(u(i7, bool.booleanValue()));
    }

    @Override // com.google.protobuf.C6619o0.a
    public boolean u(int i7, boolean z7) {
        b();
        o(i7);
        boolean[] zArr = this.f103149c;
        boolean z8 = zArr[i7];
        zArr[i7] = z7;
        return z8;
    }

    @Override // com.google.protobuf.C6619o0.a
    public boolean x(int i7) {
        o(i7);
        return this.f103149c[i7];
    }

    private C6624q(boolean[] zArr, int i7) {
        this.f103149c = zArr;
        this.f103150d = i7;
    }

    @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
    /* JADX INFO: renamed from: a */
    public C6619o0.k<Boolean> a2(int i7) {
        if (i7 >= this.f103150d) {
            return new C6624q(Arrays.copyOf(this.f103149c, i7), this.f103150d);
        }
        throw new IllegalArgumentException();
    }
}
