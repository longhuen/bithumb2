package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C5953g5 extends V3 implements RandomAccess, S4, InterfaceC6123z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final C5953g5 f96078d = new C5953g5(new long[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f96079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f96080c;

    C5953g5() {
        this(new long[10], 0, true);
    }

    public static C5953g5 h() {
        return f96078d;
    }

    private final String j(int i7) {
        return "Index:" + i7 + ", Size:" + this.f96080c;
    }

    private final void l(int i7) {
        if (i7 < 0 || i7 >= this.f96080c) {
            throw new IndexOutOfBoundsException(j(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.S4
    public final long T0(int i7) {
        l(i7);
        return this.f96079b[i7];
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i8;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i7 < 0 || i7 > (i8 = this.f96080c)) {
            throw new IndexOutOfBoundsException(j(i7));
        }
        long[] jArr = this.f96079b;
        if (i8 < jArr.length) {
            System.arraycopy(jArr, i7, jArr, i7 + 1, i8 - i7);
        } else {
            long[] jArr2 = new long[((i8 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            System.arraycopy(this.f96079b, i7, jArr2, i7 + 1, this.f96080c - i7);
            this.f96079b = jArr2;
        }
        this.f96079b[i7] = jLongValue;
        this.f96080c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = U4.f95909d;
        collection.getClass();
        if (!(collection instanceof C5953g5)) {
            return super.addAll(collection);
        }
        C5953g5 c5953g5 = (C5953g5) collection;
        int i7 = c5953g5.f96080c;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f96080c;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        long[] jArr = this.f96079b;
        if (i9 > jArr.length) {
            this.f96079b = Arrays.copyOf(jArr, i9);
        }
        System.arraycopy(c5953g5.f96079b, 0, this.f96079b, this.f96080c, c5953g5.f96080c);
        this.f96080c = i9;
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
        if (!(obj instanceof C5953g5)) {
            return super.equals(obj);
        }
        C5953g5 c5953g5 = (C5953g5) obj;
        if (this.f96080c != c5953g5.f96080c) {
            return false;
        }
        long[] jArr = c5953g5.f96079b;
        for (int i7 = 0; i7 < this.f96080c; i7++) {
            if (this.f96079b[i7] != jArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        l(i7);
        return Long.valueOf(this.f96079b[i7]);
    }

    @Override // com.google.android.gms.internal.measurement.T4
    /* JADX INFO: renamed from: h2, reason: merged with bridge method [inline-methods] */
    public final S4 y1(int i7) {
        if (i7 >= this.f96080c) {
            return new C5953g5(Arrays.copyOf(this.f96079b, i7), this.f96080c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.f96080c; i8++) {
            long j7 = this.f96079b[i8];
            byte[] bArr = U4.f95909d;
            i7 = (i7 * 31) + ((int) (j7 ^ (j7 >>> 32)));
        }
        return i7;
    }

    public final void i(long j7) {
        b();
        int i7 = this.f96080c;
        long[] jArr = this.f96079b;
        if (i7 == jArr.length) {
            long[] jArr2 = new long[((i7 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            this.f96079b = jArr2;
        }
        long[] jArr3 = this.f96079b;
        int i8 = this.f96080c;
        this.f96080c = i8 + 1;
        jArr3[i8] = j7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i7 = this.f96080c;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f96079b[i8] == jLongValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        b();
        l(i7);
        long[] jArr = this.f96079b;
        long j7 = jArr[i7];
        if (i7 < this.f96080c - 1) {
            System.arraycopy(jArr, i7 + 1, jArr, i7, (r3 - i7) - 1);
        }
        this.f96080c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f96079b;
        System.arraycopy(jArr, i8, jArr, i7, this.f96080c - i8);
        this.f96080c -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        l(i7);
        long[] jArr = this.f96079b;
        long j7 = jArr[i7];
        jArr[i7] = jLongValue;
        return Long.valueOf(j7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f96080c;
    }

    private C5953g5(long[] jArr, int i7, boolean z7) {
        super(z7);
        this.f96079b = jArr;
        this.f96080c = i7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        i(((Long) obj).longValue());
        return true;
    }
}
