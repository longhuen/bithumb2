package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class N4 extends V3 implements RandomAccess, R4, InterfaceC6123z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final N4 f95841d = new N4(new int[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f95842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f95843c;

    N4() {
        this(new int[10], 0, true);
    }

    public static N4 i() {
        return f95841d;
    }

    private final String l(int i7) {
        return "Index:" + i7 + ", Size:" + this.f95843c;
    }

    private final void o(int i7) {
        if (i7 < 0 || i7 >= this.f95843c) {
            throw new IndexOutOfBoundsException(l(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i8;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i7 < 0 || i7 > (i8 = this.f95843c)) {
            throw new IndexOutOfBoundsException(l(i7));
        }
        int[] iArr = this.f95842b;
        if (i8 < iArr.length) {
            System.arraycopy(iArr, i7, iArr, i7 + 1, i8 - i7);
        } else {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i7);
            System.arraycopy(this.f95842b, i7, iArr2, i7 + 1, this.f95843c - i7);
            this.f95842b = iArr2;
        }
        this.f95842b[i7] = iIntValue;
        this.f95843c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = U4.f95909d;
        collection.getClass();
        if (!(collection instanceof N4)) {
            return super.addAll(collection);
        }
        N4 n42 = (N4) collection;
        int i7 = n42.f95843c;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f95843c;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        int[] iArr = this.f95842b;
        if (i9 > iArr.length) {
            this.f95842b = Arrays.copyOf(iArr, i9);
        }
        System.arraycopy(n42.f95842b, 0, this.f95842b, this.f95843c, n42.f95843c);
        this.f95843c = i9;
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
        if (!(obj instanceof N4)) {
            return super.equals(obj);
        }
        N4 n42 = (N4) obj;
        if (this.f95843c != n42.f95843c) {
            return false;
        }
        int[] iArr = n42.f95842b;
        for (int i7 = 0; i7 < this.f95843c; i7++) {
            if (this.f95842b[i7] != iArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        o(i7);
        return Integer.valueOf(this.f95842b[i7]);
    }

    public final int h(int i7) {
        o(i7);
        return this.f95842b[i7];
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i7 = 1;
        for (int i8 = 0; i8 < this.f95843c; i8++) {
            i7 = (i7 * 31) + this.f95842b[i8];
        }
        return i7;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i7 = this.f95843c;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f95842b[i8] == iIntValue) {
                return i8;
            }
        }
        return -1;
    }

    public final void j(int i7) {
        b();
        int i8 = this.f95843c;
        int[] iArr = this.f95842b;
        if (i8 == iArr.length) {
            int[] iArr2 = new int[((i8 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            this.f95842b = iArr2;
        }
        int[] iArr3 = this.f95842b;
        int i9 = this.f95843c;
        this.f95843c = i9 + 1;
        iArr3[i9] = i7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        b();
        o(i7);
        int[] iArr = this.f95842b;
        int i8 = iArr[i7];
        if (i7 < this.f95843c - 1) {
            System.arraycopy(iArr, i7 + 1, iArr, i7, (r2 - i7) - 1);
        }
        this.f95843c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i8);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f95842b;
        System.arraycopy(iArr, i8, iArr, i7, this.f95843c - i8);
        this.f95843c -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        o(i7);
        int[] iArr = this.f95842b;
        int i8 = iArr[i7];
        iArr[i7] = iIntValue;
        return Integer.valueOf(i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f95843c;
    }

    @Override // com.google.android.gms.internal.measurement.T4
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final R4 y1(int i7) {
        if (i7 >= this.f95843c) {
            return new N4(Arrays.copyOf(this.f95842b, i7), this.f95843c, true);
        }
        throw new IllegalArgumentException();
    }

    private N4(int[] iArr, int i7, boolean z7) {
        super(z7);
        this.f95842b = iArr;
        this.f95843c = i7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        j(((Integer) obj).intValue());
        return true;
    }
}
