package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1889d0 extends AbstractC1885c<Float> implements C1919n0.f, RandomAccess, Z0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1889d0 f20863e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f20864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20865d;

    static {
        C1889d0 c1889d0 = new C1889d0(new float[0], 0);
        f20863e = c1889d0;
        c1889d0.O();
    }

    C1889d0() {
        this(new float[10], 0);
    }

    private void j(int i7, float f7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f20865d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        float[] fArr = this.f20864c;
        if (i8 < fArr.length) {
            System.arraycopy(fArr, i7, fArr, i7 + 1, i8 - i7);
        } else {
            float[] fArr2 = new float[((i8 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            System.arraycopy(this.f20864c, i7, fArr2, i7 + 1, this.f20865d - i7);
            this.f20864c = fArr2;
        }
        this.f20864c[i7] = f7;
        this.f20865d++;
        ((AbstractList) this).modCount++;
    }

    public static C1889d0 l() {
        return f20863e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f20865d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f20865d;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.f
    public void L(float f7) {
        b();
        int i7 = this.f20865d;
        float[] fArr = this.f20864c;
        if (i7 == fArr.length) {
            float[] fArr2 = new float[((i7 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i7);
            this.f20864c = fArr2;
        }
        float[] fArr3 = this.f20864c;
        int i8 = this.f20865d;
        this.f20865d = i8 + 1;
        fArr3[i8] = f7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        b();
        C1919n0.d(collection);
        if (!(collection instanceof C1889d0)) {
            return super.addAll(collection);
        }
        C1889d0 c1889d0 = (C1889d0) collection;
        int i7 = c1889d0.f20865d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f20865d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        float[] fArr = this.f20864c;
        if (i9 > fArr.length) {
            this.f20864c = Arrays.copyOf(fArr, i9);
        }
        System.arraycopy(c1889d0.f20864c, 0, this.f20864c, this.f20865d, c1889d0.f20865d);
        this.f20865d = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1889d0)) {
            return super.equals(obj);
        }
        C1889d0 c1889d0 = (C1889d0) obj;
        if (this.f20865d != c1889d0.f20865d) {
            return false;
        }
        float[] fArr = c1889d0.f20864c;
        for (int i7 = 0; i7 < this.f20865d; i7++) {
            if (Float.floatToIntBits(this.f20864c[i7]) != Float.floatToIntBits(fArr[i7])) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.f
    public float getFloat(int i7) {
        o(i7);
        return this.f20864c[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Float f7) {
        j(i7, f7.floatValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i7 = 0; i7 < this.f20865d; i7++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f20864c[i7]);
        }
        return iFloatToIntBits;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f7) {
        L(f7.floatValue());
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.f
    public float n(int i7, float f7) {
        b();
        o(i7);
        float[] fArr = this.f20864c;
        float f8 = fArr[i7];
        fArr[i7] = f7;
        return f8;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Float get(int i7) {
        return Float.valueOf(getFloat(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float remove(int i7) {
        b();
        o(i7);
        float[] fArr = this.f20864c;
        float f7 = fArr[i7];
        if (i7 < this.f20865d - 1) {
            System.arraycopy(fArr, i7 + 1, fArr, i7, (r2 - i7) - 1);
        }
        this.f20865d--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f20864c;
        System.arraycopy(fArr, i8, fArr, i7, this.f20865d - i8);
        this.f20865d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20865d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float set(int i7, Float f7) {
        return Float.valueOf(n(i7, f7.floatValue()));
    }

    private C1889d0(float[] fArr, int i7) {
        this.f20864c = fArr;
        this.f20865d = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.k, androidx.datastore.preferences.protobuf.C1919n0.b
    /* JADX INFO: renamed from: a */
    public C1919n0.k<Float> a2(int i7) {
        if (i7 >= this.f20865d) {
            return new C1889d0(Arrays.copyOf(this.f20864c, i7), this.f20865d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i7 = 0; i7 < this.f20865d; i7++) {
            if (obj.equals(Float.valueOf(this.f20864c[i7]))) {
                float[] fArr = this.f20864c;
                System.arraycopy(fArr, i7 + 1, fArr, i7, (this.f20865d - i7) - 1);
                this.f20865d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
