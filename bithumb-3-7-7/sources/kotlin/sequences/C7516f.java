package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.sequences.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7516f<T> implements Sequence<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Sequence<T> f144536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Function1<T, Boolean> f144537b;

    /* JADX INFO: renamed from: kotlin.sequences.f$a */
    public static final class a implements Iterator<T>, K5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f144538a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f144539b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f144540c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C7516f<T> f144541d;

        a(C7516f<T> c7516f) {
            this.f144541d = c7516f;
            this.f144538a = ((C7516f) c7516f).f144536a.iterator();
        }

        private final void a() {
            while (this.f144538a.hasNext()) {
                T next = this.f144538a.next();
                if (!((Boolean) ((C7516f) this.f144541d).f144537b.invoke(next)).booleanValue()) {
                    this.f144540c = next;
                    this.f144539b = 1;
                    return;
                }
            }
            this.f144539b = 0;
        }

        public final int b() {
            return this.f144539b;
        }

        public final Iterator<T> d() {
            return this.f144538a;
        }

        public final T e() {
            return this.f144540c;
        }

        public final void f(int i7) {
            this.f144539b = i7;
        }

        public final void g(T t7) {
            this.f144540c = t7;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f144539b == -1) {
                a();
            }
            return this.f144539b == 1 || this.f144538a.hasNext();
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f144539b == -1) {
                a();
            }
            if (this.f144539b != 1) {
                return this.f144538a.next();
            }
            T t7 = this.f144540c;
            this.f144540c = null;
            this.f144539b = 0;
            return t7;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7516f(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        this.f144536a = sequence;
        this.f144537b = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<T> iterator() {
        return new a(this);
    }
}
