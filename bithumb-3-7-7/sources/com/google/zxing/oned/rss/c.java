package com.google.zxing.oned.rss;

import com.google.zxing.p;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f104153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f104154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p[] f104155c;

    public c(int i7, int[] iArr, int i8, int i9, int i10) {
        this.f104153a = i7;
        this.f104154b = iArr;
        float f7 = i8;
        float f8 = i10;
        this.f104155c = new p[]{new p(f7, f8), new p(i9, f8)};
    }

    public p[] a() {
        return this.f104155c;
    }

    public int[] b() {
        return this.f104154b;
    }

    public int c() {
        return this.f104153a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof c) && this.f104153a == ((c) obj).f104153a;
    }

    public int hashCode() {
        return this.f104153a;
    }
}
