package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.protobuf.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6587d1<E> extends AbstractC6582c<E> implements RandomAccess {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final C6587d1<Object> f102979e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private E[] f102980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f102981d;

    static {
        C6587d1<Object> c6587d1 = new C6587d1<>(new Object[0], 0);
        f102979e = c6587d1;
        c6587d1.O();
    }

    C6587d1() {
        this(new Object[10], 0);
    }

    private static <E> E[] h(int i7) {
        return (E[]) new Object[i7];
    }

    public static <E> C6587d1<E> i() {
        return (C6587d1<E>) f102979e;
    }

    private void j(int i7) {
        if (i7 < 0 || i7 >= this.f102981d) {
            throw new IndexOutOfBoundsException(l(i7));
        }
    }

    private String l(int i7) {
        return "Index:" + i7 + ", Size:" + this.f102981d;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e7) {
        b();
        int i7 = this.f102981d;
        E[] eArr = this.f102980c;
        if (i7 == eArr.length) {
            this.f102980c = (E[]) Arrays.copyOf(eArr, ((i7 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f102980c;
        int i8 = this.f102981d;
        this.f102981d = i8 + 1;
        eArr2[i8] = e7;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i7) {
        j(i7);
        return this.f102980c[i7];
    }

    @Override // com.google.protobuf.C6619o0.k, com.google.protobuf.C6619o0.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public C6587d1<E> a(int i7) {
        if (i7 >= this.f102981d) {
            return new C6587d1<>(Arrays.copyOf(this.f102980c, i7), this.f102981d);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    public E remove(int i7) {
        b();
        j(i7);
        E[] eArr = this.f102980c;
        E e7 = eArr[i7];
        if (i7 < this.f102981d - 1) {
            System.arraycopy(eArr, i7 + 1, eArr, i7, (r2 - i7) - 1);
        }
        this.f102981d--;
        ((AbstractList) this).modCount++;
        return e7;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    public E set(int i7, E e7) {
        b();
        j(i7);
        E[] eArr = this.f102980c;
        E e8 = eArr[i7];
        eArr[i7] = e7;
        ((AbstractList) this).modCount++;
        return e8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f102981d;
    }

    private C6587d1(E[] eArr, int i7) {
        this.f102980c = eArr;
        this.f102981d = i7;
    }

    @Override // com.google.protobuf.AbstractC6582c, java.util.AbstractList, java.util.List
    public void add(int i7, E e7) {
        int i8;
        b();
        if (i7 >= 0 && i7 <= (i8 = this.f102981d)) {
            E[] eArr = this.f102980c;
            if (i8 < eArr.length) {
                System.arraycopy(eArr, i7, eArr, i7 + 1, i8 - i7);
            } else {
                E[] eArr2 = (E[]) h(((i8 * 3) / 2) + 1);
                System.arraycopy(this.f102980c, 0, eArr2, 0, i7);
                System.arraycopy(this.f102980c, i7, eArr2, i7 + 1, this.f102981d - i7);
                this.f102980c = eArr2;
            }
            this.f102980c[i7] = e7;
            this.f102981d++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(l(i7));
    }
}
