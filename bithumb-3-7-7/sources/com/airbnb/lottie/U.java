package com.airbnb.lottie;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class U<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.P
    private final V f33919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.P
    private final Throwable f33920b;

    public U(V v7) {
        this.f33919a = v7;
        this.f33920b = null;
    }

    @androidx.annotation.P
    public Throwable a() {
        return this.f33920b;
    }

    @androidx.annotation.P
    public V b() {
        return this.f33919a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return false;
        }
        U u7 = (U) obj;
        if (b() != null && b().equals(u7.b())) {
            return true;
        }
        if (a() == null || u7.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public U(Throwable th) {
        this.f33920b = th;
        this.f33919a = null;
    }
}
