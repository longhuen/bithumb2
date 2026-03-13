package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f103502a;

    protected b(h hVar) {
        this.f103502a = hVar;
    }

    public abstract b a(h hVar);

    public abstract com.google.zxing.common.b b() throws NotFoundException;

    public abstract com.google.zxing.common.a c(int i7, com.google.zxing.common.a aVar) throws NotFoundException;

    public final int d() {
        return this.f103502a.b();
    }

    public final h e() {
        return this.f103502a;
    }

    public final int f() {
        return this.f103502a.e();
    }
}
