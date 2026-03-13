package com.scichart.core.utility;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f125595a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f125596b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f125597c = false;

    public static q e() {
        q qVar = new q();
        qVar.d();
        return qVar;
    }

    public long a() {
        return this.f125596b;
    }

    public boolean b() {
        return this.f125597c;
    }

    public void c() {
        this.f125596b = 0L;
        this.f125595a = 0L;
        this.f125597c = false;
    }

    public void d() {
        if (this.f125597c) {
            return;
        }
        this.f125595a = System.currentTimeMillis();
        this.f125597c = true;
    }

    public void f() {
        if (this.f125597c) {
            this.f125596b = System.currentTimeMillis() - this.f125595a;
            this.f125597c = false;
        }
    }
}
