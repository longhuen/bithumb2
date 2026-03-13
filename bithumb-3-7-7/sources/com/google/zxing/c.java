package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f103503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.zxing.common.b f103504b;

    public c(b bVar) {
        if (bVar == null) {
            throw new IllegalArgumentException("Binarizer must be non-null.");
        }
        this.f103503a = bVar;
    }

    public c a(int i7, int i8, int i9, int i10) {
        return new c(this.f103503a.a(this.f103503a.e().a(i7, i8, i9, i10)));
    }

    public com.google.zxing.common.b b() throws NotFoundException {
        if (this.f103504b == null) {
            this.f103504b = this.f103503a.b();
        }
        return this.f103504b;
    }

    public com.google.zxing.common.a c(int i7, com.google.zxing.common.a aVar) throws NotFoundException {
        return this.f103503a.c(i7, aVar);
    }

    public int d() {
        return this.f103503a.d();
    }

    public int e() {
        return this.f103503a.f();
    }

    public boolean f() {
        return this.f103503a.e().g();
    }

    public boolean g() {
        return this.f103503a.e().h();
    }

    public c h() {
        return new c(this.f103503a.a(this.f103503a.e().i()));
    }

    public c i() {
        return new c(this.f103503a.a(this.f103503a.e().j()));
    }

    public String toString() {
        try {
            return b().toString();
        } catch (NotFoundException unused) {
            return "";
        }
    }
}
