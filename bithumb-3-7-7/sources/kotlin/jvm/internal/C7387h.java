package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7387h<T> implements Iterator<T>, K5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final T[] f140422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140423b;

    public C7387h(@NotNull T[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140422a = array;
    }

    @NotNull
    public final T[] a() {
        return this.f140422a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140423b < this.f140422a.length;
    }

    @Override // java.util.Iterator
    public T next() {
        try {
            T[] tArr = this.f140422a;
            int i7 = this.f140423b;
            this.f140423b = i7 + 1;
            return tArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140423b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
