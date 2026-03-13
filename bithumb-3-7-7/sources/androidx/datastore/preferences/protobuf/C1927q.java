package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.C1919n0;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1927q extends AbstractC1885c<Boolean> implements C1919n0.a, RandomAccess, Z0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1927q f21047e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean[] f21048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21049d;

    static {
        C1927q c1927q = new C1927q(new boolean[0], 0);
        f21047e = c1927q;
        c1927q.O();
    }

    C1927q() {
        this(new boolean[10], 0);
    }

    private void j(int i7, boolean z7) {
        int i8;
        b();
        if (i7 < 0 || i7 > (i8 = this.f21049d)) {
            throw new IndexOutOfBoundsException(q(i7));
        }
        boolean[] zArr = this.f21048c;
        if (i8 < zArr.length) {
            System.arraycopy(zArr, i7, zArr, i7 + 1, i8 - i7);
        } else {
            boolean[] zArr2 = new boolean[((i8 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            System.arraycopy(this.f21048c, i7, zArr2, i7 + 1, this.f21049d - i7);
            this.f21048c = zArr2;
        }
        this.f21048c[i7] = z7;
        this.f21049d++;
        ((AbstractList) this).modCount++;
    }

    public static C1927q l() {
        return f21047e;
    }

    private void o(int i7) {
        if (i7 < 0 || i7 >= this.f21049d) {
            throw new IndexOutOfBoundsException(q(i7));
        }
    }

    private String q(int i7) {
        return "Index:" + i7 + ", Size:" + this.f21049d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        b();
        C1919n0.d(collection);
        if (!(collection instanceof C1927q)) {
            return super.addAll(collection);
        }
        C1927q c1927q = (C1927q) collection;
        int i7 = c1927q.f21049d;
        if (i7 == 0) {
            return false;
        }
        int i8 = this.f21049d;
        if (Integer.MAX_VALUE - i8 < i7) {
            throw new OutOfMemoryError();
        }
        int i9 = i8 + i7;
        boolean[] zArr = this.f21048c;
        if (i9 > zArr.length) {
            this.f21048c = Arrays.copyOf(zArr, i9);
        }
        System.arraycopy(c1927q.f21048c, 0, this.f21048c, this.f21049d, c1927q.f21049d);
        this.f21049d = i9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.a
    public void b0(boolean z7) {
        b();
        int i7 = this.f21049d;
        boolean[] zArr = this.f21048c;
        if (i7 == zArr.length) {
            boolean[] zArr2 = new boolean[((i7 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i7);
            this.f21048c = zArr2;
        }
        boolean[] zArr3 = this.f21048c;
        int i8 = this.f21049d;
        this.f21049d = i8 + 1;
        zArr3[i8] = z7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1927q)) {
            return super.equals(obj);
        }
        C1927q c1927q = (C1927q) obj;
        if (this.f21049d != c1927q.f21049d) {
            return false;
        }
        boolean[] zArr = c1927q.f21048c;
        for (int i7 = 0; i7 < this.f21049d; i7++) {
            if (this.f21048c[i7] != zArr[i7]) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public void add(int i7, Boolean bool) {
        j(i7, bool.booleanValue());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iK = 1;
        for (int i7 = 0; i7 < this.f21049d; i7++) {
            iK = (iK * 31) + C1919n0.k(this.f21048c[i7]);
        }
        return iK;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        b0(bool.booleanValue());
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i7) {
        return Boolean.valueOf(x(i7));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i7) {
        b();
        o(i7);
        boolean[] zArr = this.f21048c;
        boolean z7 = zArr[i7];
        if (i7 < this.f21049d - 1) {
            System.arraycopy(zArr, i7 + 1, zArr, i7, (r2 - i7) - 1);
        }
        this.f21049d--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z7);
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i7, int i8) {
        b();
        if (i8 < i7) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f21048c;
        System.arraycopy(zArr, i8, zArr, i7, this.f21049d - i8);
        this.f21049d -= i8 - i7;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f21049d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i7, Boolean bool) {
        return Boolean.valueOf(u(i7, bool.booleanValue()));
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.a
    public boolean u(int i7, boolean z7) {
        b();
        o(i7);
        boolean[] zArr = this.f21048c;
        boolean z8 = zArr[i7];
        zArr[i7] = z7;
        return z8;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.a
    public boolean x(int i7) {
        o(i7);
        return this.f21048c[i7];
    }

    private C1927q(boolean[] zArr, int i7) {
        this.f21048c = zArr;
        this.f21049d = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.k, androidx.datastore.preferences.protobuf.C1919n0.b
    /* JADX INFO: renamed from: a */
    public C1919n0.k<Boolean> a2(int i7) {
        if (i7 >= this.f21049d) {
            return new C1927q(Arrays.copyOf(this.f21048c, i7), this.f21049d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        b();
        for (int i7 = 0; i7 < this.f21049d; i7++) {
            if (obj.equals(Boolean.valueOf(this.f21048c[i7]))) {
                boolean[] zArr = this.f21048c;
                System.arraycopy(zArr, i7 + 1, zArr, i7, (this.f21049d - i7) - 1);
                this.f21049d--;
                ((AbstractList) this).modCount++;
                return true;
            }
        }
        return false;
    }
}
