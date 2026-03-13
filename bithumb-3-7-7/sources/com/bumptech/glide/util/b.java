package com.bumptech.glide.util;

/* JADX INFO: loaded from: classes.dex */
public final class b<K, V> extends androidx.collection.a<K, V> {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f92769n;

    @Override // androidx.collection.m, java.util.Map
    public void clear() {
        this.f92769n = 0;
        super.clear();
    }

    @Override // androidx.collection.m, java.util.Map
    public int hashCode() {
        if (this.f92769n == 0) {
            this.f92769n = super.hashCode();
        }
        return this.f92769n;
    }

    @Override // androidx.collection.m
    public void n(androidx.collection.m<? extends K, ? extends V> mVar) {
        this.f92769n = 0;
        super.n(mVar);
    }

    @Override // androidx.collection.m
    public V o(int i7) {
        this.f92769n = 0;
        return (V) super.o(i7);
    }

    @Override // androidx.collection.m
    public V p(int i7, V v7) {
        this.f92769n = 0;
        return (V) super.p(i7, v7);
    }

    @Override // androidx.collection.m, java.util.Map
    public V put(K k7, V v7) {
        this.f92769n = 0;
        return (V) super.put(k7, v7);
    }
}
