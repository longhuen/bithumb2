package kotlin.reflect.jvm.internal.pcollections;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
final class a<E> implements Iterable<E> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a<Object> f144330d = new a<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final E f144331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a<E> f144332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f144333c;

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.pcollections.a$a, reason: collision with other inner class name */
    private static class C1297a<E> implements Iterator<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private a<E> f144334a;

        public C1297a(a<E> aVar) {
            this.f144334a = aVar;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return ((a) this.f144334a).f144333c > 0;
        }

        @Override // java.util.Iterator
        public E next() {
            a<E> aVar = this.f144334a;
            E e7 = aVar.f144331a;
            this.f144334a = aVar.f144332b;
            return e7;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private a() {
        this.f144333c = 0;
        this.f144331a = null;
        this.f144332b = null;
    }

    public static <E> a<E> h() {
        return (a<E>) f144330d;
    }

    private Iterator<E> i(int i7) {
        return new C1297a(p(i7));
    }

    private a<E> l(Object obj) {
        if (this.f144333c == 0) {
            return this;
        }
        if (this.f144331a.equals(obj)) {
            return this.f144332b;
        }
        a<E> aVarL = this.f144332b.l(obj);
        return aVarL == this.f144332b ? this : new a<>(this.f144331a, aVarL);
    }

    private a<E> p(int i7) {
        if (i7 < 0 || i7 > this.f144333c) {
            throw new IndexOutOfBoundsException();
        }
        return i7 == 0 ? this : this.f144332b.p(i7 - 1);
    }

    public E get(int i7) {
        if (i7 < 0 || i7 > this.f144333c) {
            throw new IndexOutOfBoundsException();
        }
        try {
            return i(i7).next();
        } catch (NoSuchElementException unused) {
            throw new IndexOutOfBoundsException("Index: " + i7);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        return i(0);
    }

    public a<E> j(int i7) {
        return l(get(i7));
    }

    public a<E> o(E e7) {
        return new a<>(e7, this);
    }

    public int size() {
        return this.f144333c;
    }

    private a(E e7, a<E> aVar) {
        this.f144331a = e7;
        this.f144332b = aVar;
        this.f144333c = aVar.f144333c + 1;
    }
}
