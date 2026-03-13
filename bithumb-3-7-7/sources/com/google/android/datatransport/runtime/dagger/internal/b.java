package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class b<T> implements B5.c<T>, j3.d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f93334c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ boolean f93335d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile B5.c<T> f93336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f93337b = f93334c;

    private b(B5.c<T> cVar) {
        this.f93336a = cVar;
    }

    public static <P extends B5.c<T>, T> j3.d<T> a(P p7) {
        return p7 instanceof j3.d ? (j3.d) p7 : new b((B5.c) e.b(p7));
    }

    public static <P extends B5.c<T>, T> B5.c<T> b(P p7) {
        e.b(p7);
        return p7 instanceof b ? p7 : new b(p7);
    }

    private static Object c(Object obj, Object obj2) {
        if (obj == f93334c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // B5.c, x5.c
    public T get() {
        T t7 = (T) this.f93337b;
        Object obj = f93334c;
        if (t7 == obj) {
            synchronized (this) {
                try {
                    t7 = (T) this.f93337b;
                    if (t7 == obj) {
                        t7 = this.f93336a.get();
                        this.f93337b = c(this.f93337b, t7);
                        this.f93336a = null;
                    }
                } finally {
                }
            }
        }
        return t7;
    }
}
