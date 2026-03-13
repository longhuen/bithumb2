package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;

/* JADX INFO: loaded from: classes4.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.zxing.common.b f104277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f104278b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p f104279c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p f104280d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p f104281e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f104282f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f104283g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f104284h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f104285i;

    c(com.google.zxing.common.b bVar, p pVar, p pVar2, p pVar3, p pVar4) throws NotFoundException {
        if ((pVar == null && pVar3 == null) || ((pVar2 == null && pVar4 == null) || ((pVar != null && pVar2 == null) || (pVar3 != null && pVar4 == null)))) {
            throw NotFoundException.a();
        }
        k(bVar, pVar, pVar2, pVar3, pVar4);
    }

    private void b() {
        if (this.f104278b == null) {
            this.f104278b = new p(0.0f, this.f104280d.d());
            this.f104279c = new p(0.0f, this.f104281e.d());
        } else if (this.f104280d == null) {
            this.f104280d = new p(this.f104277a.l() - 1, this.f104278b.d());
            this.f104281e = new p(this.f104277a.l() - 1, this.f104279c.d());
        }
        this.f104282f = (int) Math.min(this.f104278b.c(), this.f104279c.c());
        this.f104283g = (int) Math.max(this.f104280d.c(), this.f104281e.c());
        this.f104284h = (int) Math.min(this.f104278b.d(), this.f104280d.d());
        this.f104285i = (int) Math.max(this.f104279c.d(), this.f104281e.d());
    }

    private void k(com.google.zxing.common.b bVar, p pVar, p pVar2, p pVar3, p pVar4) {
        this.f104277a = bVar;
        this.f104278b = pVar;
        this.f104279c = pVar2;
        this.f104280d = pVar3;
        this.f104281e = pVar4;
        b();
    }

    static c l(c cVar, c cVar2) throws NotFoundException {
        return cVar == null ? cVar2 : cVar2 == null ? cVar : new c(cVar.f104277a, cVar.f104278b, cVar.f104279c, cVar2.f104280d, cVar2.f104281e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    com.google.zxing.pdf417.decoder.c a(int r13, int r14, boolean r15) throws com.google.zxing.NotFoundException {
        /*
            r12 = this;
            com.google.zxing.p r0 = r12.f104278b
            com.google.zxing.p r1 = r12.f104279c
            com.google.zxing.p r2 = r12.f104280d
            com.google.zxing.p r3 = r12.f104281e
            if (r13 <= 0) goto L2a
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.d()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            com.google.zxing.p r13 = new com.google.zxing.p
            float r4 = r4.c()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L27
            r8 = r13
        L25:
            r10 = r2
            goto L2c
        L27:
            r10 = r13
            r8 = r0
            goto L2c
        L2a:
            r8 = r0
            goto L25
        L2c:
            if (r14 <= 0) goto L5d
            if (r15 == 0) goto L33
            com.google.zxing.p r13 = r12.f104279c
            goto L35
        L33:
            com.google.zxing.p r13 = r12.f104281e
        L35:
            float r0 = r13.d()
            int r0 = (int) r0
            int r0 = r0 + r14
            com.google.zxing.common.b r14 = r12.f104277a
            int r14 = r14.h()
            if (r0 < r14) goto L4b
            com.google.zxing.common.b r14 = r12.f104277a
            int r14 = r14.h()
            int r0 = r14 + (-1)
        L4b:
            com.google.zxing.p r14 = new com.google.zxing.p
            float r13 = r13.c()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L5a
            r9 = r14
        L58:
            r11 = r3
            goto L5f
        L5a:
            r11 = r14
            r9 = r1
            goto L5f
        L5d:
            r9 = r1
            goto L58
        L5f:
            r12.b()
            com.google.zxing.pdf417.decoder.c r13 = new com.google.zxing.pdf417.decoder.c
            com.google.zxing.common.b r7 = r12.f104277a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.c.a(int, int, boolean):com.google.zxing.pdf417.decoder.c");
    }

    p c() {
        return this.f104279c;
    }

    p d() {
        return this.f104281e;
    }

    int e() {
        return this.f104283g;
    }

    int f() {
        return this.f104285i;
    }

    int g() {
        return this.f104282f;
    }

    int h() {
        return this.f104284h;
    }

    p i() {
        return this.f104278b;
    }

    p j() {
        return this.f104280d;
    }

    c(c cVar) {
        k(cVar.f104277a, cVar.f104278b, cVar.f104279c, cVar.f104280d, cVar.f104281e);
    }
}
