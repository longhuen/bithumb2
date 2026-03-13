package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class Q<T> implements Sequence<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Sequence<T> f144511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Function1<T, Boolean> f144512b;

    public static final class a implements Iterator<T>, K5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f144513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f144514b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f144515c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Q<T> f144516d;

        a(Q<T> q7) {
            this.f144516d = q7;
            this.f144513a = ((Q) q7).f144511a.iterator();
        }

        private final void a() {
            if (this.f144513a.hasNext()) {
                T next = this.f144513a.next();
                if (((Boolean) ((Q) this.f144516d).f144512b.invoke(next)).booleanValue()) {
                    this.f144514b = 1;
                    this.f144515c = next;
                    return;
                }
            }
            this.f144514b = 0;
        }

        public final Iterator<T> b() {
            return this.f144513a;
        }

        public final T d() {
            return this.f144515c;
        }

        public final int e() {
            return this.f144514b;
        }

        public final void f(T t7) {
            this.f144515c = t7;
        }

        public final void g(int i7) {
            this.f144514b = i7;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f144514b == -1) {
                a();
            }
            return this.f144514b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f144514b == -1) {
                a();
            }
            if (this.f144514b == 0) {
                throw new NoSuchElementException();
            }
            T t7 = this.f144515c;
            this.f144515c = null;
            this.f144514b = -1;
            return t7;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Q(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f144511a = sequence;
        this.f144512b = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
