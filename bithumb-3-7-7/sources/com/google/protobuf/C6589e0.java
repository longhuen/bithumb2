package com.google.protobuf;

import com.google.protobuf.C6619o0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6589e0 extends AbstractC6582c<Float> implements C6619o0.f, RandomAccess, InterfaceC6578a1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6589e0 f102984e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f102985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f102986d;

    static {
        C6589e0 c6589e0 = new C6589e0(new float[0], 0);
        f102984e = c6589e0;
        c6589e0.O();
    }

    C6589e0() {
        this(new float[10], 0);
    }

    private void j(int i7, float f7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f102986d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        float[] fArr = this.f102985c;
        if (i8 < fArr.length) {
            System.arraycopy(fArr, i7, fArr, i7 + 1, i8 - i7);
        } else {
            float[] fArr2 = new float[((i8 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            System.arraycopy(this.f102985c, i7, fArr2, i7 + 1, this.f102986d - i7);
            this.f102985c = fArr2;
        }
        this.f102985c[i7] = f7;
        this.f102986d++;
        ((AbstractList) this).modCount++;
    }

    public static C6589e0 l() {
        return f102984e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f102986d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f102986d;
    }

    @Override // com.google.protobuf.C6619o0.f
    public void L(float f7) {
        b();
        int i7 = this.f102986d;
        float[] fArr = this.f102985c;
        if (i7 == fArr.length) {
            float[] fArr2 = new float[((i7 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            this.f102985c = fArr2;
        }
        float[] fArr3 = this.f102985c;
        int i8 = this.f102986d;
        this.f102986d = i8 + 1;
        fArr3[i8] = f7;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        b();
        C6619o0.d(collection);
        if (!(collection instanceof C6589e0)) {
            return super.addAll(collection);
        }
        C6589e0 c6589e0 = (C6589e0) collection;
        int i7 = c6589e0.f102986d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f102986d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        float[] fArr = this.f102985c;
        if (i9 > fArr.length) {
            this.f102985c = Arrays.copyOf(fArr, i9);
        }
        System.arraycopy(c6589e0.f102985c, 0, this.f102985c, this.f102986d, c6589e0.f102986d);
        this.f102986d = i9;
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
        if (!(obj instanceof C6589e0)) {
            return super.equals(obj);
        }
        C6589e0 c6589e0 = (C6589e0) obj;
        if (this.f102986d != c6589e0.f102986d) {
            return false;
        }
        float[] fArr = c6589e0.f102985c;
        for (int i7 = 0; i7 < this.f102986d; i7++) {
            if (Float.floatToIntBits(this.f102985c[i7]) != Float.floatToIntBits(fArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.C6619o0.f
    public float getFloat(int i7) {
        o(i7);
        return this.f102985c[i7];
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Float f7) {
        j(i7, f7.floatValue());
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i7 = 0; i7 < this.f102986d; i7++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f102985c[i7]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f7) {
        L(f7.floatValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i7 = 0; i7 < size; i7++) {
            if (this.f102985c[i7] == fFloatValue) {
                return i7;
            }
        }
        return -1;
    }

    @Override // com.google.protobuf.C6619o0.f
    public float n(int i7, float f7) {
        b();
        o(i7);
        float[] fArr = this.f102985c;
        float f8 = fArr[i7];
        fArr[i7] = f7;
        return f8;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Float get(int i7) {
        return Float.valueOf(getFloat(i7));
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float remove(int i7) {
        b();
        o(i7);
        float[] fArr = this.f102985c;
        float f7 = fArr[i7];
        if (i7 < this.f102986d - 1) {
            System.arraycopy(fArr, i7 + 1, fArr, i7, (r2 - i7) - 1);
        }
        this.f102986d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f102985c;
        System.arraycopy(fArr, i8, fArr, i7, this.f102986d - i8);
        this.f102986d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f102986d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float set(int i7, Float f7) {
        return Float.valueOf(n(i7, f7.floatValue()));
    }

    private C6589e0(float[] fArr, int i7) {
        this.f102985c = fArr;
        this.f102986d = i7;
    }

    @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
    /* JADX INFO: renamed from: a */
    public C6619o0.k<Float> a2(int i7) {
        if (i7 >= this.f102986d) {
            return new C6589e0(Arrays.copyOf(this.f102985c, i7), this.f102986d);
        }
        throw new IllegalArgumentException();
    }
}
