package androidx.collection;

import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
public final class i$b<T> implements Iterator<T>, K5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ h f11853b;

    i$b(h<T> hVar) {
        this.f11853b = hVar;
    }

    public final int a() {
        return this.f11852a;
    }

    public final void b(int i7) {
        this.f11852a = i7;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f11852a < this.f11853b.w();
    }

    @Override // java.util.Iterator
    public T next() {
        h hVar = this.f11853b;
        int i7 = this.f11852a;
        this.f11852a = i7 + 1;
        return (T) hVar.x(i7);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
