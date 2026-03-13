package androidx.constraintlayout.core;

import androidx.constraintlayout.core.e;
import androidx.constraintlayout.core.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b implements e.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final boolean f11942g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final boolean f11943h = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f11948e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f11944a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f11945b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f11946c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<i> f11947d = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f11949f = false;

    public interface a {
        void clear();

        int d();

        int e(i iVar);

        boolean f(i iVar);

        i g(int i7);

        void h(i iVar, float f7, boolean z7);

        float i(i iVar, boolean z7);

        void invert();

        int j();

        void k();

        float l(b bVar, boolean z7);

        void m(i iVar, float f7);

        float n(int i7);

        float o(i iVar);

        void p(float f7);
    }

    public b() {
    }

    private i B(boolean[] zArr, i iVar) {
        i.b bVar;
        int iD = this.f11948e.d();
        i iVar2 = null;
        float f7 = 0.0f;
        for (int i7 = 0; i7 < iD; i7++) {
            float fN = this.f11948e.n(i7);
            if (fN < 0.0f) {
                i iVarG = this.f11948e.g(i7);
                if ((zArr == null || !zArr[iVarG.f12064c]) && iVarG != iVar && (((bVar = iVarG.f12071j) == i.b.SLACK || bVar == i.b.ERROR) && fN < f7)) {
                    f7 = fN;
                    iVar2 = iVarG;
                }
            }
        }
        return iVar2;
    }

    private boolean z(i iVar, e eVar) {
        return iVar.f12074m <= 1;
    }

    public i A(i iVar) {
        return B(null, iVar);
    }

    void C(i iVar) {
        i iVar2 = this.f11944a;
        if (iVar2 != null) {
            this.f11948e.m(iVar2, -1.0f);
            this.f11944a.f12065d = -1;
            this.f11944a = null;
        }
        float fI = this.f11948e.i(iVar, true) * (-1.0f);
        this.f11944a = iVar;
        if (fI == 1.0f) {
            return;
        }
        this.f11945b /= fI;
        this.f11948e.p(fI);
    }

    public void D() {
        this.f11944a = null;
        this.f11948e.clear();
        this.f11945b = 0.0f;
        this.f11949f = false;
    }

    int E() {
        return (this.f11944a != null ? 4 : 0) + 8 + this.f11948e.j();
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    java.lang.String F() {
        /*
            Method dump skipped, instruction units count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.F():java.lang.String");
    }

    public void G(e eVar, i iVar, boolean z7) {
        if (iVar == null || !iVar.f12075n) {
            return;
        }
        float fO = this.f11948e.o(iVar);
        this.f11945b += iVar.f12077p * fO;
        this.f11948e.i(iVar, z7);
        if (z7) {
            iVar.g(this);
        }
        this.f11948e.h(eVar.f11981n.f11953d[iVar.f12076o], fO, z7);
        if (e.f11965x && this.f11948e.d() == 0) {
            this.f11949f = true;
            eVar.f11968a = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void a(e eVar, i iVar, boolean z7) {
        if (iVar == null || !iVar.f12068g) {
            return;
        }
        this.f11945b += iVar.f12067f * this.f11948e.o(iVar);
        this.f11948e.i(iVar, z7);
        if (z7) {
            iVar.g(this);
        }
        if (e.f11965x && this.f11948e.d() == 0) {
            this.f11949f = true;
            eVar.f11968a = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void b(e eVar) {
        if (eVar.f11974g.length == 0) {
            return;
        }
        boolean z7 = false;
        while (!z7) {
            int iD = this.f11948e.d();
            for (int i7 = 0; i7 < iD; i7++) {
                i iVarG = this.f11948e.g(i7);
                if (iVarG.f12065d != -1 || iVarG.f12068g || iVarG.f12075n) {
                    this.f11947d.add(iVarG);
                }
            }
            int size = this.f11947d.size();
            if (size > 0) {
                for (int i8 = 0; i8 < size; i8++) {
                    i iVar = this.f11947d.get(i8);
                    if (iVar.f12068g) {
                        a(eVar, iVar, true);
                    } else if (iVar.f12075n) {
                        G(eVar, iVar, true);
                    } else {
                        c(eVar, eVar.f11974g[iVar.f12065d], true);
                    }
                }
                this.f11947d.clear();
            } else {
                z7 = true;
            }
        }
        if (e.f11965x && this.f11944a != null && this.f11948e.d() == 0) {
            this.f11949f = true;
            eVar.f11968a = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void c(e eVar, b bVar, boolean z7) {
        this.f11945b += bVar.f11945b * this.f11948e.l(bVar, z7);
        if (z7) {
            bVar.f11944a.g(this);
        }
        if (e.f11965x && this.f11944a != null && this.f11948e.d() == 0) {
            this.f11949f = true;
            eVar.f11968a = true;
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public void clear() {
        this.f11948e.clear();
        this.f11944a = null;
        this.f11945b = 0.0f;
    }

    @Override // androidx.constraintlayout.core.e.a
    public void d(e.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f11944a = null;
            this.f11948e.clear();
            for (int i7 = 0; i7 < bVar.f11948e.d(); i7++) {
                this.f11948e.h(bVar.f11948e.g(i7), bVar.f11948e.n(i7), true);
            }
        }
    }

    @Override // androidx.constraintlayout.core.e.a
    public i e(e eVar, boolean[] zArr) {
        return B(zArr, null);
    }

    @Override // androidx.constraintlayout.core.e.a
    public void f(i iVar) {
        int i7 = iVar.f12066e;
        float f7 = 1.0f;
        if (i7 != 1) {
            if (i7 == 2) {
                f7 = 1000.0f;
            } else if (i7 == 3) {
                f7 = 1000000.0f;
            } else if (i7 == 4) {
                f7 = 1.0E9f;
            } else if (i7 == 5) {
                f7 = 1.0E12f;
            }
        }
        this.f11948e.m(iVar, f7);
    }

    public b g(e eVar, int i7) {
        this.f11948e.m(eVar.s(i7, "ep"), 1.0f);
        this.f11948e.m(eVar.s(i7, "em"), -1.0f);
        return this;
    }

    @Override // androidx.constraintlayout.core.e.a
    public i getKey() {
        return this.f11944a;
    }

    b h(i iVar, int i7) {
        this.f11948e.m(iVar, i7);
        return this;
    }

    boolean i(e eVar) {
        boolean z7;
        i iVarJ = j(eVar);
        if (iVarJ == null) {
            z7 = true;
        } else {
            C(iVarJ);
            z7 = false;
        }
        if (this.f11948e.d() == 0) {
            this.f11949f = true;
        }
        return z7;
    }

    @Override // androidx.constraintlayout.core.e.a
    public boolean isEmpty() {
        return this.f11944a == null && this.f11945b == 0.0f && this.f11948e.d() == 0;
    }

    i j(e eVar) {
        int iD = this.f11948e.d();
        i iVar = null;
        i iVar2 = null;
        boolean z7 = false;
        boolean z8 = false;
        float f7 = 0.0f;
        float f8 = 0.0f;
        for (int i7 = 0; i7 < iD; i7++) {
            float fN = this.f11948e.n(i7);
            i iVarG = this.f11948e.g(i7);
            if (iVarG.f12071j == i.b.UNRESTRICTED) {
                if (iVar == null || f7 > fN) {
                    boolean z9 = z(iVarG, eVar);
                    z7 = z9;
                    f7 = fN;
                    iVar = iVarG;
                } else if (!z7 && z(iVarG, eVar)) {
                    f7 = fN;
                    iVar = iVarG;
                    z7 = true;
                }
            } else if (iVar == null && fN < 0.0f) {
                if (iVar2 == null || f8 > fN) {
                    boolean z10 = z(iVarG, eVar);
                    z8 = z10;
                    f8 = fN;
                    iVar2 = iVarG;
                } else if (!z8 && z(iVarG, eVar)) {
                    f8 = fN;
                    iVar2 = iVarG;
                    z8 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    b k(i iVar, i iVar2, int i7, float f7, i iVar3, i iVar4, int i8) {
        if (iVar2 == iVar3) {
            this.f11948e.m(iVar, 1.0f);
            this.f11948e.m(iVar4, 1.0f);
            this.f11948e.m(iVar2, -2.0f);
            return this;
        }
        if (f7 == 0.5f) {
            this.f11948e.m(iVar, 1.0f);
            this.f11948e.m(iVar2, -1.0f);
            this.f11948e.m(iVar3, -1.0f);
            this.f11948e.m(iVar4, 1.0f);
            if (i7 > 0 || i8 > 0) {
                this.f11945b = (-i7) + i8;
            }
        } else if (f7 <= 0.0f) {
            this.f11948e.m(iVar, -1.0f);
            this.f11948e.m(iVar2, 1.0f);
            this.f11945b = i7;
        } else if (f7 >= 1.0f) {
            this.f11948e.m(iVar4, -1.0f);
            this.f11948e.m(iVar3, 1.0f);
            this.f11945b = -i8;
        } else {
            float f8 = 1.0f - f7;
            this.f11948e.m(iVar, f8 * 1.0f);
            this.f11948e.m(iVar2, f8 * (-1.0f));
            this.f11948e.m(iVar3, (-1.0f) * f7);
            this.f11948e.m(iVar4, 1.0f * f7);
            if (i7 > 0 || i8 > 0) {
                this.f11945b = ((-i7) * f8) + (i8 * f7);
            }
        }
        return this;
    }

    b l(i iVar, int i7) {
        this.f11944a = iVar;
        float f7 = i7;
        iVar.f12067f = f7;
        this.f11945b = f7;
        this.f11949f = true;
        return this;
    }

    b m(i iVar, i iVar2, float f7) {
        this.f11948e.m(iVar, -1.0f);
        this.f11948e.m(iVar2, f7);
        return this;
    }

    public b n(i iVar, i iVar2, i iVar3, i iVar4, float f7) {
        this.f11948e.m(iVar, -1.0f);
        this.f11948e.m(iVar2, 1.0f);
        this.f11948e.m(iVar3, f7);
        this.f11948e.m(iVar4, -f7);
        return this;
    }

    public b o(float f7, float f8, float f9, i iVar, int i7, i iVar2, int i8, i iVar3, int i9, i iVar4, int i10) {
        if (f8 == 0.0f || f7 == f9) {
            this.f11945b = ((-i7) - i8) + i9 + i10;
            this.f11948e.m(iVar, 1.0f);
            this.f11948e.m(iVar2, -1.0f);
            this.f11948e.m(iVar4, 1.0f);
            this.f11948e.m(iVar3, -1.0f);
        } else {
            float f10 = (f7 / f8) / (f9 / f8);
            this.f11945b = ((-i7) - i8) + (i9 * f10) + (i10 * f10);
            this.f11948e.m(iVar, 1.0f);
            this.f11948e.m(iVar2, -1.0f);
            this.f11948e.m(iVar4, f10);
            this.f11948e.m(iVar3, -f10);
        }
        return this;
    }

    public b p(float f7, float f8, float f9, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f11945b = 0.0f;
        if (f8 == 0.0f || f7 == f9) {
            this.f11948e.m(iVar, 1.0f);
            this.f11948e.m(iVar2, -1.0f);
            this.f11948e.m(iVar4, 1.0f);
            this.f11948e.m(iVar3, -1.0f);
        } else if (f7 == 0.0f) {
            this.f11948e.m(iVar, 1.0f);
            this.f11948e.m(iVar2, -1.0f);
        } else if (f9 == 0.0f) {
            this.f11948e.m(iVar3, 1.0f);
            this.f11948e.m(iVar4, -1.0f);
        } else {
            float f10 = (f7 / f8) / (f9 / f8);
            this.f11948e.m(iVar, 1.0f);
            this.f11948e.m(iVar2, -1.0f);
            this.f11948e.m(iVar4, f10);
            this.f11948e.m(iVar3, -f10);
        }
        return this;
    }

    public b q(i iVar, int i7) {
        if (i7 < 0) {
            this.f11945b = i7 * (-1);
            this.f11948e.m(iVar, 1.0f);
        } else {
            this.f11945b = i7;
            this.f11948e.m(iVar, -1.0f);
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.constraintlayout.core.b r(androidx.constraintlayout.core.i r4, androidx.constraintlayout.core.i r5, int r6) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r6 == 0) goto L1e
            if (r6 >= 0) goto Lc
            int r6 = r6 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r6 = (float) r6
            r3.f11945b = r6
            if (r2 != 0) goto L13
            goto L1e
        L13:
            androidx.constraintlayout.core.b$a r6 = r3.f11948e
            r6.m(r4, r0)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r5, r1)
            goto L28
        L1e:
            androidx.constraintlayout.core.b$a r6 = r3.f11948e
            r6.m(r4, r1)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r5, r0)
        L28:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.r(androidx.constraintlayout.core.i, androidx.constraintlayout.core.i, int):androidx.constraintlayout.core.b");
    }

    public b s(i iVar, int i7, i iVar2) {
        this.f11945b = i7;
        this.f11948e.m(iVar, -1.0f);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.constraintlayout.core.b t(androidx.constraintlayout.core.i r4, androidx.constraintlayout.core.i r5, androidx.constraintlayout.core.i r6, int r7) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r7 == 0) goto L23
            if (r7 >= 0) goto Lc
            int r7 = r7 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r7 = (float) r7
            r3.f11945b = r7
            if (r2 != 0) goto L13
            goto L23
        L13:
            androidx.constraintlayout.core.b$a r7 = r3.f11948e
            r7.m(r4, r0)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r5, r1)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r6, r1)
            goto L32
        L23:
            androidx.constraintlayout.core.b$a r7 = r3.f11948e
            r7.m(r4, r1)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r5, r0)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r6, r0)
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.t(androidx.constraintlayout.core.i, androidx.constraintlayout.core.i, androidx.constraintlayout.core.i, int):androidx.constraintlayout.core.b");
    }

    public String toString() {
        return F();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.constraintlayout.core.b u(androidx.constraintlayout.core.i r4, androidx.constraintlayout.core.i r5, androidx.constraintlayout.core.i r6, int r7) {
        /*
            r3 = this;
            r0 = 1065353216(0x3f800000, float:1.0)
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r7 == 0) goto L23
            if (r7 >= 0) goto Lc
            int r7 = r7 * (-1)
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            float r7 = (float) r7
            r3.f11945b = r7
            if (r2 != 0) goto L13
            goto L23
        L13:
            androidx.constraintlayout.core.b$a r7 = r3.f11948e
            r7.m(r4, r0)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r5, r1)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r6, r0)
            goto L32
        L23:
            androidx.constraintlayout.core.b$a r7 = r3.f11948e
            r7.m(r4, r1)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r5, r0)
            androidx.constraintlayout.core.b$a r4 = r3.f11948e
            r4.m(r6, r1)
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.b.u(androidx.constraintlayout.core.i, androidx.constraintlayout.core.i, androidx.constraintlayout.core.i, int):androidx.constraintlayout.core.b");
    }

    public b v(i iVar, i iVar2, i iVar3, i iVar4, float f7) {
        this.f11948e.m(iVar3, 0.5f);
        this.f11948e.m(iVar4, 0.5f);
        this.f11948e.m(iVar, -0.5f);
        this.f11948e.m(iVar2, -0.5f);
        this.f11945b = -f7;
        return this;
    }

    void w() {
        float f7 = this.f11945b;
        if (f7 < 0.0f) {
            this.f11945b = f7 * (-1.0f);
            this.f11948e.invert();
        }
    }

    boolean x() {
        i iVar = this.f11944a;
        return iVar != null && (iVar.f12071j == i.b.UNRESTRICTED || this.f11945b >= 0.0f);
    }

    boolean y(i iVar) {
        return this.f11948e.f(iVar);
    }

    public b(c cVar) {
        this.f11948e = new androidx.constraintlayout.core.a(this, cVar);
    }
}
