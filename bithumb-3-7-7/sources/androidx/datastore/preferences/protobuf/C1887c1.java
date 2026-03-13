package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.c1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1887c1<E> extends AbstractC1885c<E> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C1887c1<Object> f20855e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private E[] f20856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f20857d;

    static {
        C1887c1<Object> c1887c1 = new C1887c1<>(new Object[0], 0);
        f20855e = c1887c1;
        c1887c1.O();
    }

    C1887c1() {
        this(new Object[10], 0);
    }

    private static <E> E[] h(int i7) {
        return (E[]) new Object[i7];
    }

    public static <E> C1887c1<E> i() {
        return (C1887c1<E>) f20855e;
    }

    private void j(int i7) {
        if (i7 < 0 || i7 >= this.f20857d) {
            throw new IndexOutOfBoundsException(l(i7));
        }
    }

    private String l(int i7) {
        return "Index:" + i7 + ", Size:" + this.f20857d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e7) {
        b();
        int i7 = this.f20857d;
        E[] eArr = this.f20856c;
        if (i7 == eArr.length) {
            this.f20856c = (E[]) Arrays.copyOf(eArr, ((i7 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f20856c;
        int i8 = this.f20857d;
        this.f20857d = i8 + 1;
        eArr2[i8] = e7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i7) {
        j(i7);
        return this.f20856c[i7];
    }

    @Override // androidx.datastore.preferences.protobuf.C1919n0.k, androidx.datastore.preferences.protobuf.C1919n0.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C1887c1<E> a(int i7) {
        if (i7 >= this.f20857d) {
            return new C1887c1<>(Arrays.copyOf(this.f20856c, i7), this.f20857d);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    public E remove(int i7) {
        b();
        j(i7);
        E[] eArr = this.f20856c;
        E e7 = eArr[i7];
        if (i7 < this.f20857d - 1) {
            System.arraycopy(eArr, i7 + 1, eArr, i7, (r2 - i7) - 1);
        }
        this.f20857d--;
        ((AbstractList) this).modCount++;
        return e7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    public E set(int i7, E e7) {
        b();
        j(i7);
        E[] eArr = this.f20856c;
        E e8 = eArr[i7];
        eArr[i7] = e7;
        ((AbstractList) this).modCount++;
        return e8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20857d;
    }

    private C1887c1(E[] eArr, int i7) {
        this.f20856c = eArr;
        this.f20857d = i7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1885c, java.util.AbstractList, java.util.List
    public void add(int i7, E e7) {
        int i8;
        b();
        if (i7 >= 0 && i7 <= (i8 = this.f20857d)) {
            E[] eArr = this.f20856c;
            if (i8 < eArr.length) {
                System.arraycopy(eArr, i7, eArr, i7 + 1, i8 - i7);
            } else {
                E[] eArr2 = (E[]) h(((i8 * 3) / 2) + 1);
                System.arraycopy(this.f20856c, 0, eArr2, 0, i7);
                System.arraycopy(this.f20856c, i7, eArr2, i7 + 1, this.f20857d - i7);
                this.f20856c = eArr2;
            }
            this.f20856c[i7] = e7;
            this.f20857d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(l(i7));
    }
}
