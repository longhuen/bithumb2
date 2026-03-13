package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
final class E4 extends V3 implements RandomAccess, T4, InterfaceC6123z5 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final E4 f95658d = new E4(new float[0], 0, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f95659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f95660c;

    E4() {
        this(new float[10], 0, true);
    }

    private final String i(int i7) {
        return "Index:" + i7 + ", Size:" + this.f95660c;
    }

    private final void j(int i7) {
        if (i7 < 0 || i7 >= this.f95660c) {
            throw new IndexOutOfBoundsException(i(i7));
        }
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i7, Object obj) {
        int i8;
        float fFloatValue = ((Float) obj).floatValue();
        b();
        if (i7 < 0 || i7 > (i8 = this.f95660c)) {
            throw new IndexOutOfBoundsException(i(i7));
        }
        float[] fArr = this.f95659b;
        if (i8 < fArr.length) {
            System.arraycopy(fArr, i7, fArr, i7 + 1, i8 - i7);
        } else {
            float[] fArr2 = new float[((i8 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            System.arraycopy(this.f95659b, i7, fArr2, i7 + 1, this.f95660c - i7);
            this.f95659b = fArr2;
        }
        this.f95659b[i7] = fFloatValue;
        this.f95660c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        byte[] bArr = U4.f95909d;
        collection.getClass();
        if (!(collection instanceof E4)) {
            return super.addAll(collection);
        }
        E4 e42 = (E4) collection;
        int i7 = e42.f95660c;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f95660c;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        float[] fArr = this.f95659b;
        if (i9 > fArr.length) {
            this.f95659b = Arrays.copyOf(fArr, i9);
        }
        System.arraycopy(e42.f95659b, 0, this.f95659b, this.f95660c, e42.f95660c);
        this.f95660c = i9;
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
        if (!(obj instanceof E4)) {
            return super.equals(obj);
        }
        E4 e42 = (E4) obj;
        if (this.f95660c != e42.f95660c) {
            return false;
        }
        float[] fArr = e42.f95659b;
        for (int i7 = 0; i7 < this.f95660c; i7++) {
            if (Float.floatToIntBits(this.f95659b[i7]) != Float.floatToIntBits(fArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i7) {
        j(i7);
        return Float.valueOf(this.f95659b[i7]);
    }

    public final void h(float f7) {
        b();
        int i7 = this.f95660c;
        float[] fArr = this.f95659b;
        if (i7 == fArr.length) {
            float[] fArr2 = new float[((i7 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            this.f95659b = fArr2;
        }
        float[] fArr3 = this.f95659b;
        int i8 = this.f95660c;
        this.f95660c = i8 + 1;
        fArr3[i8] = f7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i7 = 0; i7 < this.f95660c; i7++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f95659b[i7]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i7 = this.f95660c;
        for (int i8 = 0; i8 < i7; i8++) {
            if (this.f95659b[i8] == fFloatValue) {
                return i8;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i7) {
        b();
        j(i7);
        float[] fArr = this.f95659b;
        float f7 = fArr[i7];
        if (i7 < this.f95660c - 1) {
            System.arraycopy(fArr, i7 + 1, fArr, i7, (r2 - i7) - 1);
        }
        this.f95660c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f7);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f95659b;
        System.arraycopy(fArr, i8, fArr, i7, this.f95660c - i8);
        this.f95660c -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i7, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        b();
        j(i7);
        float[] fArr = this.f95659b;
        float f7 = fArr[i7];
        fArr[i7] = fFloatValue;
        return Float.valueOf(f7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f95660c;
    }

    @Override // com.google.android.gms.internal.measurement.T4
    public final /* bridge */ /* synthetic */ T4 y1(int i7) {
        if (i7 >= this.f95660c) {
            return new E4(Arrays.copyOf(this.f95659b, i7), this.f95660c, true);
        }
        throw new IllegalArgumentException();
    }

    private E4(float[] fArr, int i7, boolean z7) {
        super(z7);
        this.f95659b = fArr;
        this.f95660c = i7;
    }

    @Override // com.google.android.gms.internal.measurement.V3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Float) obj).floatValue());
        return true;
    }
}
