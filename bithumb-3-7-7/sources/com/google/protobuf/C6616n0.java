package com.google.protobuf;

import com.google.protobuf.C6619o0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6616n0 extends AbstractC6582c<Integer> implements C6619o0.g, RandomAccess, InterfaceC6578a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6616n0 f103116e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f103117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f103118d;

    static {
        C6616n0 c6616n0 = new C6616n0(new int[0], 0);
        f103116e = c6616n0;
        c6616n0.O();
    }

    C6616n0() {
        this(new int[10], 0);
    }

    private void j(int i7, int i8) {
        int i9;
        b();
        if (i7 < 0 || i7 > (i9 = this.f103118d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        int[] iArr = this.f103117c;
        if (i9 < iArr.length) {
            System.arraycopy(iArr, i7, iArr, i7 + 1, i9 - i7);
        } else {
            int[] iArr2 = new int[((i9 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            System.arraycopy(this.f103117c, i7, iArr2, i7 + 1, this.f103118d - i7);
            this.f103117c = iArr2;
        }
        this.f103117c[i7] = i8;
        this.f103118d++;
        ((AbstractList) this).modCount++;
    }

    public static C6616n0 l() {
        return f103116e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f103118d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f103118d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        b();
        C6619o0.d(collection);
        if (!(collection instanceof C6616n0)) {
            return super.addAll(collection);
        }
        C6616n0 c6616n0 = (C6616n0) collection;
        int i7 = c6616n0.f103118d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f103118d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        int[] iArr = this.f103117c;
        if (i9 > iArr.length) {
            this.f103117c = Arrays.copyOf(iArr, i9);
        }
        System.arraycopy(c6616n0.f103117c, 0, this.f103117c, this.f103118d, c6616n0.f103118d);
        this.f103118d = i9;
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
        if (!(obj instanceof C6616n0)) {
            return super.equals(obj);
        }
        C6616n0 c6616n0 = (C6616n0) obj;
        if (this.f103118d != c6616n0.f103118d) {
            return false;
        }
        int[] iArr = c6616n0.f103117c;
        for (int i7 = 0; i7 < this.f103118d; i7++) {
            if (this.f103117c[i7] != iArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.C6619o0.g
    public int getInt(int i7) {
        o(i7);
        return this.f103117c[i7];
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Integer num) {
        j(i7, num.intValue());
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.f103118d; i8++) {
            i7 = (i7 * 31) + this.f103117c[i8];
        }
        return i7;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        x0(num.intValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f103117c[i7] == iIntValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.C6619o0.g
    public int k(int i7, int i8) {
        b();
        o(i7);
        int[] iArr = this.f103117c;
        int i9 = iArr[i7];
        iArr[i7] = i8;
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer get(int i7) {
        return Integer.valueOf(getInt(i7));
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i7) {
        b();
        o(i7);
        int[] iArr = this.f103117c;
        int i8 = iArr[i7];
        if (i7 < this.f103118d - 1) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, (r2 - i7) - 1);
        }
        this.f103118d--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i8);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f103117c;
        System.arraycopy(iArr, i8, iArr, i7, this.f103118d - i8);
        this.f103118d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f103118d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer set(int i7, Integer num) {
        return Integer.valueOf(k(i7, num.intValue()));
    }

    @Override // com.google.protobuf.C6619o0.g
    public void x0(int i7) {
        b();
        int i8 = this.f103118d;
        int[] iArr = this.f103117c;
        if (i8 == iArr.length) {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            this.f103117c = iArr2;
        }
        int[] iArr3 = this.f103117c;
        int i9 = this.f103118d;
        this.f103118d = i9 + 1;
        iArr3[i9] = i7;
    }

    private C6616n0(int[] iArr, int i7) {
        this.f103117c = iArr;
        this.f103118d = i7;
    }

    @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
    /* JADX INFO: renamed from: a */
    public C6619o0.k<Integer> a2(int i7) {
        if (i7 >= this.f103118d) {
            return new C6616n0(Arrays.copyOf(this.f103117c, i7), this.f103118d);
        }
        throw new IllegalArgumentException();
    }
}
