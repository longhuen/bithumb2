package kotlin.collections;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kotlin.collections.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC7289c<T> implements Iterator<T>, K5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f140000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private T f140001b;

    private final boolean e() {
        this.f140000a = 3;
        a();
        return this.f140000a == 1;
    }

    protected abstract void a();

    protected final void b() {
        this.f140000a = 2;
    }

    protected final void d(T t7) {
        this.f140001b = t7;
        this.f140000a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i7 = this.f140000a;
        if (i7 == 0) {
            return e();
        }
        if (i7 == 1) {
            return true;
        }
        if (i7 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public T next() {
        int i7 = this.f140000a;
        if (i7 == 1) {
            this.f140000a = 0;
            return this.f140001b;
        }
        if (i7 == 2 || !e()) {
            throw new NoSuchElementException();
        }
        this.f140000a = 0;
        return this.f140001b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
