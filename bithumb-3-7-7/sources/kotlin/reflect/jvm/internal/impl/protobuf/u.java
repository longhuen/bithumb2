package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes5.dex */
public class u extends AbstractList<String> implements RandomAccess, m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f143273a;

    class a implements ListIterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator<String> f143274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f143275b;

        a(int i7) {
            this.f143275b = i7;
            this.f143274a = u.this.f143273a.listIterator(i7);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f143274a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f143274a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f143274a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f143274a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f143274a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f143274a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator<String> f143277a;

        b() {
            this.f143277a = u.this.f143273a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f143277a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f143277a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public u(m mVar) {
        this.f143273a = mVar;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public m E() {
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public void f7(d dVar) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i7) {
        return new a(i7);
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public List<?> m() {
        return this.f143273a.m();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.m
    public d s(int i7) {
        return this.f143273a.s(i7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f143273a.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public String get(int i7) {
        return this.f143273a.get(i7);
    }
}
