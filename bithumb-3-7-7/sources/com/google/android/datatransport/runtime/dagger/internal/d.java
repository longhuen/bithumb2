package com.google.android.datatransport.runtime.dagger.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class d<T> implements c<T>, j3.d<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d<Object> f93338b = new d<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f93339a;

    private d(T t7) {
        this.f93339a = t7;
    }

    public static <T> c<T> a(T t7) {
        return new d(e.c(t7, "instance cannot be null"));
    }

    public static <T> c<T> b(T t7) {
        return t7 == null ? c() : new d(t7);
    }

    private static <T> d<T> c() {
        return (d<T>) f93338b;
    }

    @Override // B5.c, x5.c
    public T get() {
        return this.f93339a;
    }
}
