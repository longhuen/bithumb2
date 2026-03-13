package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.sequences.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7519i<T, R, E> implements Sequence<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Sequence<T> f144550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Function1<T, R> f144551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Function1<R, Iterator<E>> f144552c;

    /* JADX INFO: renamed from: kotlin.sequences.i$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f144553a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f144554b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f144555c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f144556d = 2;

        private a() {
        }
    }

    /* JADX INFO: renamed from: kotlin.sequences.i$b */
    public static final class b implements Iterator<E>, K5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f144557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Iterator<? extends E> f144558b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f144559c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ C7519i<T, R, E> f144560d;

        b(C7519i<T, R, E> c7519i) {
            this.f144560d = c7519i;
            this.f144557a = ((C7519i) c7519i).f144550a.iterator();
        }

        private final boolean a() {
            Iterator<? extends E> it = this.f144558b;
            if (it != null && it.hasNext()) {
                this.f144559c = 1;
                return true;
            }
            while (this.f144557a.hasNext()) {
                Iterator<? extends E> it2 = (Iterator) ((C7519i) this.f144560d).f144552c.invoke(((C7519i) this.f144560d).f144551b.invoke(this.f144557a.next()));
                if (it2.hasNext()) {
                    this.f144558b = it2;
                    this.f144559c = 1;
                    return true;
                }
            }
            this.f144559c = 2;
            this.f144558b = null;
            return false;
        }

        public final Iterator<E> b() {
            return this.f144558b;
        }

        public final Iterator<T> d() {
            return this.f144557a;
        }

        public final int e() {
            return this.f144559c;
        }

        public final void f(Iterator<? extends E> it) {
            this.f144558b = it;
        }

        public final void g(int i7) {
            this.f144559c = i7;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i7 = this.f144559c;
            if (i7 == 1) {
                return true;
            }
            if (i7 == 2) {
                return false;
            }
            return a();
        }

        @Override // java.util.Iterator
        public E next() {
            int i7 = this.f144559c;
            if (i7 == 2) {
                throw new NoSuchElementException();
            }
            if (i7 == 0 && !a()) {
                throw new NoSuchElementException();
            }
            this.f144559c = 0;
            Iterator<? extends E> it = this.f144558b;
            Intrinsics.m(it);
            return it.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7519i(@NotNull Sequence<? extends T> sequence, @NotNull Function1<? super T, ? extends R> transformer, @NotNull Function1<? super R, ? extends Iterator<? extends E>> iterator) {
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        Intrinsics.checkNotNullParameter(transformer, "transformer");
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        this.f144550a = sequence;
        this.f144551b = transformer;
        this.f144552c = iterator;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<E> iterator() {
        return new b(this);
    }
}
