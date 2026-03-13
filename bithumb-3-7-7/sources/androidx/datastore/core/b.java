package androidx.datastore.core;

/* JADX INFO: loaded from: classes.dex */
final class b<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f20248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20249b;

    public b(T t7, int i7) {
        super(null);
        this.f20248a = t7;
        this.f20249b = i7;
    }

    public final void a() {
        T t7 = this.f20248a;
        if (!((t7 != null ? t7.hashCode() : 0) == this.f20249b)) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.".toString());
        }
    }

    public final int b() {
        return this.f20249b;
    }

    public final T c() {
        return this.f20248a;
    }
}
