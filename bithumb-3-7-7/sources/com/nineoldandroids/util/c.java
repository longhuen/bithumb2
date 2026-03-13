package com.nineoldandroids.util;

/* JADX INFO: loaded from: classes4.dex */
public abstract class c<T, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f118215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<V> f118216b;

    public c(Class<V> cls, String str) {
        this.f118215a = str;
        this.f118216b = cls;
    }

    public static <T, V> c<T, V> e(Class<T> cls, Class<V> cls2, String str) {
        return new d(cls, cls2, str);
    }

    public abstract V a(T t7);

    public String b() {
        return this.f118215a;
    }

    public Class<V> c() {
        return this.f118216b;
    }

    public boolean d() {
        return false;
    }

    public void f(T t7, V v7) {
        throw new UnsupportedOperationException("Property " + b() + " is read-only");
    }
}
