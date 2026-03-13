package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1943x0 extends AbstractC1885c<Long> implements C1919n0.i, RandomAccess, Z0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1943x0 f21177e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f21178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21179d;

    static {
        C1943x0 c1943x0 = new C1943x0(new long[0], 0);
        f21177e = c1943x0;
        c1943x0.O();
    }

    C1943x0() {
        this(new long[10], 0);
    }

    private void j(int i7, long j7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f21179d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        long[] jArr = this.f21178c;
        if (i8 < jArr.length) {
            System.arraycopy(jArr, i7, jArr, i7 + 1, i8 - i7);
        } else {
            long[] jArr2 = new long[((i8 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            System.arraycopy(this.f21178c, i7, jArr2, i7 + 1, this.f21179d - i7);
            this.f21178c = jArr2;
        }
        this.f21178c[i7] = j7;
        this.f21179d++;
        ((AbstractList) this).modCount++;
    }

    public static C1943x0 l() {
        return f21177e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f21179d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f21179d;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.i
    public long D(int i7, long j7) {
        b();
        o(i7);
        long[] jArr = this.f21178c;
        long j8 = jArr[i7];
        jArr[i7] = j7;
        return j8;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.i
    public void D0(long j7) {
        b();
        int i7 = this.f21179d;
        long[] jArr = this.f21178c;
        if (i7 == jArr.length) {
            long[] jArr2 = new long[((i7 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i7);
            this.f21178c = jArr2;
        }
        long[] jArr3 = this.f21178c;
        int i8 = this.f21179d;
        this.f21179d = i8 + 1;
        jArr3[i8] = j7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        b();
        C1919n0.d(collection);
        if (!(collection instanceof C1943x0)) {
            return super.addAll(collection);
        }
        C1943x0 c1943x0 = (C1943x0) collection;
        int i7 = c1943x0.f21179d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f21179d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        long[] jArr = this.f21178c;
        if (i9 > jArr.length) {
            this.f21178c = Arrays.copyOf(jArr, i9);
        }
        System.arraycopy(c1943x0.f21178c, 0, this.f21178c, this.f21179d, c1943x0.f21179d);
        this.f21179d = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1943x0)) {
            return super.equals(obj);
        }
        C1943x0 c1943x0 = (C1943x0) obj;
        if (this.f21179d != c1943x0.f21179d) {
            return false;
        }
        long[] jArr = c1943x0.f21178c;
        for (int i7 = 0; i7 < this.f21179d; i7++) {
            if (this.f21178c[i7] != jArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.i
    public long getLong(int i7) {
        o(i7);
        return this.f21178c[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Long l7) {
        j(i7, l7.longValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iS = 1;
        for (int i7 = 0; i7 < this.f21179d; i7++) {
            iS = (iS * 31) + C1919n0.s(this.f21178c[i7]);
        }
        return iS;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l7) {
        D0(l7.longValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Long get(int i7) {
        return Long.valueOf(getLong(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Long remove(int i7) {
        b();
        o(i7);
        long[] jArr = this.f21178c;
        long j7 = jArr[i7];
        if (i7 < this.f21179d - 1) {
            System.arraycopy(jArr, i7 + 1, jArr, i7, (r3 - i7) - 1);
        }
        this.f21179d--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f21178c;
        System.arraycopy(jArr, i8, jArr, i7, this.f21179d - i8);
        this.f21179d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21179d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long set(int i7, Long l7) {
        return Long.valueOf(D(i7, l7.longValue()));
    }

    private C1943x0(long[] jArr, int i7) {
        this.f21178c = jArr;
        this.f21179d = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.k, androidx.datastore.preferences.protobuf.C1919n0.b
    /* JADX INFO: renamed from: a */
    public C1919n0.k<Long> a2(int i7) {
        if (i7 >= this.f21179d) {
            return new C1943x0(Arrays.copyOf(this.f21178c, i7), this.f21179d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i7 = 0; i7 < this.f21179d; i7++) {
            if (obj.equals(Long.valueOf(this.f21178c[i7]))) {
                long[] jArr = this.f21178c;
                System.arraycopy(jArr, i7 + 1, jArr, i7, (this.f21179d - i7) - 1);
                this.f21179d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
