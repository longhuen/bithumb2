package dagger.internal;

/* JADX INFO: loaded from: classes5.dex */
public final class v {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements t<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ B5.c f128928a;

        a(final B5.c val$provider) {
            this.f128928a = val$provider;
        }

        @Override // B5.c, x5.c
        public T get() {
            return (T) this.f128928a.get();
        }
    }

    private v() {
    }

    public static <T> t<T> a(final B5.c<T> provider) {
        s.b(provider);
        return provider instanceof t ? (t) provider : new a(provider);
    }
}
