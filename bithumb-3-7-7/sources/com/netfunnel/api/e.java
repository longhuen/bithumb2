package com.netfunnel.api;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f116464a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private k f116465b = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private k f116466c = new k();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f116467d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f116468e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f116469f = 0.0f;

    public void a(k kVar) {
        if (this.f116467d == 0) {
            this.f116465b = kVar.clone();
        }
        this.f116466c = kVar.clone();
        this.f116467d++;
    }

    public void b() {
        this.f116468e++;
    }

    public void c() {
        this.f116467d = 0;
        this.f116468e = 0;
        this.f116469f = 0.0f;
        this.f116465b.b();
        this.f116466c.b();
    }

    public int d() {
        return this.f116468e;
    }

    public k e() {
        return this.f116466c;
    }

    public int f() {
        return this.f116466c.g();
    }

    public float g() {
        return this.f116466c.i();
    }

    public int h() {
        return this.f116466c.m();
    }

    public float i() {
        if (this.f116465b.m() < 1 || this.f116466c.m() >= this.f116465b.m()) {
            return 0.0f;
        }
        float fM = ((this.f116465b.m() - this.f116466c.m()) * 100) / this.f116465b.m();
        if (fM > 100.0f) {
            return 100.0f;
        }
        return fM;
    }

    public float j() {
        float fH = h() / (g() > 0.0f ? g() : 1.0f);
        if (this.f116469f == 0.0f) {
            this.f116469f = fH;
        }
        float f7 = this.f116469f;
        return fH > f7 ? f7 : fH;
    }

    public k k() {
        return this.f116465b;
    }

    public int l() {
        return this.f116467d;
    }

    public void m(i iVar) {
        this.f116464a = iVar;
    }
}
