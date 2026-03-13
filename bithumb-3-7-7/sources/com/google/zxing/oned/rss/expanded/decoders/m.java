package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes4.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f104210a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f104211b = a.NUMERIC;

    private enum a {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    m() {
    }

    int a() {
        return this.f104210a;
    }

    void b(int i7) {
        this.f104210a += i7;
    }

    boolean c() {
        return this.f104211b == a.ALPHA;
    }

    boolean d() {
        return this.f104211b == a.ISO_IEC_646;
    }

    boolean e() {
        return this.f104211b == a.NUMERIC;
    }

    void f() {
        this.f104211b = a.ALPHA;
    }

    void g() {
        this.f104211b = a.ISO_IEC_646;
    }

    void h() {
        this.f104211b = a.NUMERIC;
    }

    void i(int i7) {
        this.f104210a = i7;
    }
}
