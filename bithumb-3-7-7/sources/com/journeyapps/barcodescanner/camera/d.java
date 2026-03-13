package com.journeyapps.barcodescanner.camera;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f106288a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f106289b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f106290c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f106291d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f106292e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f106293f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f106294g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f106295h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f106296i = a.AUTO;

    public enum a {
        AUTO,
        CONTINUOUS,
        INFINITY,
        MACRO
    }

    public a a() {
        return this.f106296i;
    }

    public int b() {
        return this.f106288a;
    }

    public boolean c() {
        return this.f106292e;
    }

    public boolean d() {
        return this.f106295h;
    }

    public boolean e() {
        return this.f106290c;
    }

    public boolean f() {
        return this.f106293f;
    }

    public boolean g() {
        return this.f106294g;
    }

    public boolean h() {
        return this.f106291d;
    }

    public boolean i() {
        return this.f106289b;
    }

    public void j(boolean z7) {
        this.f106292e = z7;
        if (z7 && this.f106293f) {
            this.f106296i = a.CONTINUOUS;
        } else if (z7) {
            this.f106296i = a.AUTO;
        } else {
            this.f106296i = null;
        }
    }

    public void k(boolean z7) {
        this.f106295h = z7;
    }

    public void l(boolean z7) {
        this.f106290c = z7;
    }

    public void m(boolean z7) {
        this.f106293f = z7;
        if (z7) {
            this.f106296i = a.CONTINUOUS;
        } else if (this.f106292e) {
            this.f106296i = a.AUTO;
        } else {
            this.f106296i = null;
        }
    }

    public void n(boolean z7) {
        this.f106294g = z7;
    }

    public void o(a aVar) {
        this.f106296i = aVar;
    }

    public void p(boolean z7) {
        this.f106291d = z7;
    }

    public void q(int i7) {
        this.f106288a = i7;
    }

    public void r(boolean z7) {
        this.f106289b = z7;
    }
}
