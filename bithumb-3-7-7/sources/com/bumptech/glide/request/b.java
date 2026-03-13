package com.bumptech.glide.request;

import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @P
    private final e f92605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f92606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f92607c;

    public b(@P e eVar) {
        this.f92605a = eVar;
    }

    private boolean n(d dVar) {
        return dVar.equals(this.f92606b) || (this.f92606b.f() && dVar.equals(this.f92607c));
    }

    private boolean o() {
        e eVar = this.f92605a;
        return eVar == null || eVar.m(this);
    }

    private boolean p() {
        e eVar = this.f92605a;
        return eVar == null || eVar.c(this);
    }

    private boolean q() {
        e eVar = this.f92605a;
        return eVar == null || eVar.e(this);
    }

    private boolean r() {
        e eVar = this.f92605a;
        return eVar != null && eVar.b();
    }

    @Override // com.bumptech.glide.request.d
    public void a() {
        this.f92606b.a();
        this.f92607c.a();
    }

    @Override // com.bumptech.glide.request.e
    public boolean b() {
        return r() || d();
    }

    @Override // com.bumptech.glide.request.e
    public boolean c(d dVar) {
        return p() && n(dVar);
    }

    @Override // com.bumptech.glide.request.d
    public void clear() {
        this.f92606b.clear();
        if (this.f92607c.isRunning()) {
            this.f92607c.clear();
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean d() {
        return (this.f92606b.f() ? this.f92607c : this.f92606b).d();
    }

    @Override // com.bumptech.glide.request.e
    public boolean e(d dVar) {
        return q() && n(dVar);
    }

    @Override // com.bumptech.glide.request.d
    public boolean f() {
        return this.f92606b.f() && this.f92607c.f();
    }

    @Override // com.bumptech.glide.request.d
    public boolean g() {
        return (this.f92606b.f() ? this.f92607c : this.f92606b).g();
    }

    @Override // com.bumptech.glide.request.d
    public boolean h() {
        return (this.f92606b.f() ? this.f92607c : this.f92606b).h();
    }

    @Override // com.bumptech.glide.request.e
    public void i(d dVar) {
        if (!dVar.equals(this.f92607c)) {
            if (this.f92607c.isRunning()) {
                return;
            }
            this.f92607c.k();
        } else {
            e eVar = this.f92605a;
            if (eVar != null) {
                eVar.i(this);
            }
        }
    }

    @Override // com.bumptech.glide.request.d
    public boolean isRunning() {
        return (this.f92606b.f() ? this.f92607c : this.f92606b).isRunning();
    }

    @Override // com.bumptech.glide.request.d
    public boolean j(d dVar) {
        if (!(dVar instanceof b)) {
            return false;
        }
        b bVar = (b) dVar;
        return this.f92606b.j(bVar.f92606b) && this.f92607c.j(bVar.f92607c);
    }

    @Override // com.bumptech.glide.request.d
    public void k() {
        if (this.f92606b.isRunning()) {
            return;
        }
        this.f92606b.k();
    }

    @Override // com.bumptech.glide.request.e
    public void l(d dVar) {
        e eVar = this.f92605a;
        if (eVar != null) {
            eVar.l(this);
        }
    }

    @Override // com.bumptech.glide.request.e
    public boolean m(d dVar) {
        return o() && n(dVar);
    }

    public void s(d dVar, d dVar2) {
        this.f92606b = dVar;
        this.f92607c = dVar2;
    }
}
