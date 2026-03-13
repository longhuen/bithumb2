package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f104286f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f104287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f104288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f104290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f104291e = -1;

    d(int i7, int i8, int i9, int i10) {
        this.f104287a = i7;
        this.f104288b = i8;
        this.f104289c = i9;
        this.f104290d = i10;
    }

    int a() {
        return this.f104289c;
    }

    int b() {
        return this.f104288b;
    }

    int c() {
        return this.f104291e;
    }

    int d() {
        return this.f104287a;
    }

    int e() {
        return this.f104290d;
    }

    int f() {
        return this.f104288b - this.f104287a;
    }

    boolean g() {
        return h(this.f104291e);
    }

    boolean h(int i7) {
        return i7 != -1 && this.f104289c == (i7 % 3) * 3;
    }

    void i(int i7) {
        this.f104291e = i7;
    }

    void j() {
        this.f104291e = ((this.f104290d / 30) * 3) + (this.f104289c / 3);
    }

    public String toString() {
        return this.f104291e + "|" + this.f104290d;
    }
}
