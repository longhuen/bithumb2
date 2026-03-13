package f4;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;

/* JADX INFO: renamed from: f4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6963c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f130472h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f130473i = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f130474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f130475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f130476c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f130477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f130478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f130479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f130480g;

    public C6963c(com.google.zxing.common.b bVar) throws NotFoundException {
        this(bVar, 10, bVar.l() / 2, bVar.h() / 2);
    }

    private p[] a(p pVar, p pVar2, p pVar3, p pVar4) {
        float fC = pVar.c();
        float fD = pVar.d();
        float fC2 = pVar2.c();
        float fD2 = pVar2.d();
        float fC3 = pVar3.c();
        float fD3 = pVar3.d();
        float fC4 = pVar4.c();
        float fD4 = pVar4.d();
        return fC < ((float) this.f130476c) / 2.0f ? new p[]{new p(fC4 - 1.0f, fD4 + 1.0f), new p(fC2 + 1.0f, fD2 + 1.0f), new p(fC3 - 1.0f, fD3 - 1.0f), new p(fC + 1.0f, fD - 1.0f)} : new p[]{new p(fC4 + 1.0f, fD4 + 1.0f), new p(fC2 + 1.0f, fD2 - 1.0f), new p(fC3 - 1.0f, fD3 + 1.0f), new p(fC - 1.0f, fD - 1.0f)};
    }

    private boolean b(int i7, int i8, int i9, boolean z7) {
        if (z7) {
            while (i7 <= i8) {
                if (this.f130474a.e(i7, i9)) {
                    return true;
                }
                i7++;
            }
            return false;
        }
        while (i7 <= i8) {
            if (this.f130474a.e(i9, i7)) {
                return true;
            }
            i7++;
        }
        return false;
    }

    private p d(float f7, float f8, float f9, float f10) {
        int iC = C6961a.c(C6961a.a(f7, f8, f9, f10));
        float f11 = iC;
        float f12 = (f9 - f7) / f11;
        float f13 = (f10 - f8) / f11;
        for (int i7 = 0; i7 < iC; i7++) {
            float f14 = i7;
            int iC2 = C6961a.c((f14 * f12) + f7);
            int iC3 = C6961a.c((f14 * f13) + f8);
            if (this.f130474a.e(iC2, iC3)) {
                return new p(iC2, iC3);
            }
        }
        return null;
    }

    public p[] c() throws NotFoundException {
        int i7 = this.f130477d;
        int i8 = this.f130478e;
        int i9 = this.f130480g;
        int i10 = this.f130479f;
        boolean z7 = false;
        boolean z8 = true;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (z8) {
            boolean zB = true;
            boolean z14 = false;
            while (true) {
                if ((!zB && z9) || i8 >= this.f130476c) {
                    break;
                }
                zB = b(i9, i10, i8, false);
                if (zB) {
                    i8++;
                    z9 = true;
                    z14 = true;
                } else if (!z9) {
                    i8++;
                }
            }
            if (i8 < this.f130476c) {
                boolean zB2 = true;
                while (true) {
                    if ((!zB2 && z10) || i10 >= this.f130475b) {
                        break;
                    }
                    zB2 = b(i7, i8, i10, true);
                    if (zB2) {
                        i10++;
                        z10 = true;
                        z14 = true;
                    } else if (!z10) {
                        i10++;
                    }
                }
                if (i10 < this.f130475b) {
                    boolean zB3 = true;
                    while (true) {
                        if ((!zB3 && z11) || i7 < 0) {
                            break;
                        }
                        zB3 = b(i9, i10, i7, false);
                        if (zB3) {
                            i7--;
                            z11 = true;
                            z14 = true;
                        } else if (!z11) {
                            i7--;
                        }
                    }
                    if (i7 >= 0) {
                        z8 = z14;
                        boolean zB4 = true;
                        while (true) {
                            if ((!zB4 && z13) || i9 < 0) {
                                break;
                            }
                            zB4 = b(i7, i8, i9, true);
                            if (zB4) {
                                i9--;
                                z8 = true;
                                z13 = true;
                            } else if (!z13) {
                                i9--;
                            }
                        }
                        if (i9 >= 0) {
                            if (z8) {
                                z12 = true;
                            }
                        }
                    }
                }
            }
            z7 = true;
            break;
        }
        if (z7 || !z12) {
            throw NotFoundException.a();
        }
        int i11 = i8 - i7;
        p pVarD = null;
        p pVarD2 = null;
        for (int i12 = 1; pVarD2 == null && i12 < i11; i12++) {
            pVarD2 = d(i7, i10 - i12, i7 + i12, i10);
        }
        if (pVarD2 == null) {
            throw NotFoundException.a();
        }
        p pVarD3 = null;
        for (int i13 = 1; pVarD3 == null && i13 < i11; i13++) {
            pVarD3 = d(i7, i9 + i13, i7 + i13, i9);
        }
        if (pVarD3 == null) {
            throw NotFoundException.a();
        }
        p pVarD4 = null;
        for (int i14 = 1; pVarD4 == null && i14 < i11; i14++) {
            pVarD4 = d(i8, i9 + i14, i8 - i14, i9);
        }
        if (pVarD4 == null) {
            throw NotFoundException.a();
        }
        for (int i15 = 1; pVarD == null && i15 < i11; i15++) {
            pVarD = d(i8, i10 - i15, i8 - i15, i10);
        }
        if (pVarD != null) {
            return a(pVarD, pVarD2, pVarD4, pVarD3);
        }
        throw NotFoundException.a();
    }

    public C6963c(com.google.zxing.common.b bVar, int i7, int i8, int i9) throws NotFoundException {
        this.f130474a = bVar;
        int iH = bVar.h();
        this.f130475b = iH;
        int iL = bVar.l();
        this.f130476c = iL;
        int i10 = i7 / 2;
        int i11 = i8 - i10;
        this.f130477d = i11;
        int i12 = i8 + i10;
        this.f130478e = i12;
        int i13 = i9 - i10;
        this.f130480g = i13;
        int i14 = i9 + i10;
        this.f130479f = i14;
        if (i13 < 0 || i11 < 0 || i14 >= iH || i12 >= iL) {
            throw NotFoundException.a();
        }
    }
}
