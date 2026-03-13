package com.google.protobuf;

import com.google.protobuf.C6619o0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6643y0 extends AbstractC6582c<Long> implements C6619o0.i, RandomAccess, InterfaceC6578a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6643y0 f103301e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f103302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f103303d;

    static {
        C6643y0 c6643y0 = new C6643y0(new long[0], 0);
        f103301e = c6643y0;
        c6643y0.O();
    }

    C6643y0() {
        this(new long[10], 0);
    }

    private void j(int i7, long j7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f103303d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        long[] jArr = this.f103302c;
        if (i8 < jArr.length) {
            System.arraycopy(jArr, i7, jArr, i7 + 1, i8 - i7);
        } else {
            long[] jArr2 = new long[((i8 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            System.arraycopy(this.f103302c, i7, jArr2, i7 + 1, this.f103303d - i7);
            this.f103302c = jArr2;
        }
        this.f103302c[i7] = j7;
        this.f103303d++;
        ((AbstractList) this).modCount++;
    }

    public static C6643y0 l() {
        return f103301e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f103303d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f103303d;
    }

    @Override // com.google.protobuf.C6619o0.i
    public long D(int i7, long j7) {
        b();
        o(i7);
        long[] jArr = this.f103302c;
        long j8 = jArr[i7];
        jArr[i7] = j7;
        return j8;
    }

    @Override // com.google.protobuf.C6619o0.i
    public void D0(long j7) {
        b();
        int i7 = this.f103303d;
        long[] jArr = this.f103302c;
        if (i7 == jArr.length) {
            long[] jArr2 = new long[((i7 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            this.f103302c = jArr2;
        }
        long[] jArr3 = this.f103302c;
        int i8 = this.f103303d;
        this.f103303d = i8 + 1;
        jArr3[i8] = j7;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        b();
        C6619o0.d(collection);
        if (!(collection instanceof C6643y0)) {
            return super.addAll(collection);
        }
        C6643y0 c6643y0 = (C6643y0) collection;
        int i7 = c6643y0.f103303d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f103303d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        long[] jArr = this.f103302c;
        if (i9 > jArr.length) {
            this.f103302c = Arrays.copyOf(jArr, i9);
        }
        System.arraycopy(c6643y0.f103302c, 0, this.f103302c, this.f103303d, c6643y0.f103303d);
        this.f103303d = i9;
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
        if (!(obj instanceof C6643y0)) {
            return super.equals(obj);
        }
        C6643y0 c6643y0 = (C6643y0) obj;
        if (this.f103303d != c6643y0.f103303d) {
            return false;
        }
        long[] jArr = c6643y0.f103302c;
        for (int i7 = 0; i7 < this.f103303d; i7++) {
            if (this.f103302c[i7] != jArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.C6619o0.i
    public long getLong(int i7) {
        o(i7);
        return this.f103302c[i7];
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Long l7) {
        j(i7, l7.longValue());
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i7 = 0; i7 < this.f103303d; i7++) {
            iS = (iS * 31) + C6619o0.s(this.f103302c[i7]);
        }
        return iS;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l7) {
        D0(l7.longValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f103302c[i7] == jLongValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Long get(int i7) {
        return Long.valueOf(getLong(i7));
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Long remove(int i7) {
        b();
        o(i7);
        long[] jArr = this.f103302c;
        long j7 = jArr[i7];
        if (i7 < this.f103303d - 1) {
            System.arraycopy(jArr, i7 + 1, jArr, i7, (r3 - i7) - 1);
        }
        this.f103303d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f103302c;
        System.arraycopy(jArr, i8, jArr, i7, this.f103303d - i8);
        this.f103303d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f103303d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long set(int i7, Long l7) {
        return Long.valueOf(D(i7, l7.longValue()));
    }

    private C6643y0(long[] jArr, int i7) {
        this.f103302c = jArr;
        this.f103303d = i7;
    }

    @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
    /* JADX INFO: renamed from: a */
    public C6619o0.k<Long> a2(int i7) {
        if (i7 >= this.f103303d) {
            return new C6643y0(Arrays.copyOf(this.f103302c, i7), this.f103303d);
        }
        throw new IllegalArgumentException();
    }
}
