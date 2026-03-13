package kotlin.reflect.jvm.internal.pcollections;

/* JADX INFO: loaded from: classes5.dex */
final class d<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d<Object> f144344b = new d<>(c.f144338f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<V> f144345a;

    private d(c<V> cVar) {
        this.f144345a = cVar;
    }

    public static <V> d<V> a() {
        return (d<V>) f144344b;
    }

    private d<V> e(c<V> cVar) {
        return cVar == this.f144345a ? this : new d<>(cVar);
    }

    public V b(int i7) {
        return this.f144345a.a(i7);
    }

    public d<V> c(int i7) {
        return e(this.f144345a.c(i7));
    }

    public d<V> d(int i7, V v7) {
        return e(this.f144345a.d(i7, v7));
    }
}
