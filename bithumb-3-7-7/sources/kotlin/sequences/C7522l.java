package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.sequences.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7522l<T1, T2, V> implements Sequence<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Sequence<T1> f144569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Sequence<T2> f144570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Function2<T1, T2, V> f144571c;

    /* JADX INFO: renamed from: kotlin.sequences.l$a */
    public static final class a implements Iterator<V>, K5.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T1> f144572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<T2> f144573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ C7522l<T1, T2, V> f144574c;

        a(C7522l<T1, T2, V> c7522l) {
            this.f144574c = c7522l;
            this.f144572a = ((C7522l) c7522l).f144569a.iterator();
            this.f144573b = ((C7522l) c7522l).f144570b.iterator();
        }

        public final Iterator<T1> a() {
            return this.f144572a;
        }

        public final Iterator<T2> b() {
            return this.f144573b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f144572a.hasNext() && this.f144573b.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            return (V) ((C7522l) this.f144574c).f144571c.invoke(this.f144572a.next(), this.f144573b.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C7522l(@NotNull Sequence<? extends T1> sequence1, @NotNull Sequence<? extends T2> sequence2, @NotNull Function2<? super T1, ? super T2, ? extends V> transform) {
        Intrinsics.checkNotNullParameter(sequence1, "sequence1");
        Intrinsics.checkNotNullParameter(sequence2, "sequence2");
        Intrinsics.checkNotNullParameter(transform, "transform");
        this.f144569a = sequence1;
        this.f144570b = sequence2;
        this.f144571c = transform;
    }

    @Override // kotlin.sequences.Sequence
    @NotNull
    public Iterator<V> iterator() {
        return new a(this);
    }
}
