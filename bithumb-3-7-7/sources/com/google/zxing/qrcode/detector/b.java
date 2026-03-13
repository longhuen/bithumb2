package com.google.zxing.qrcode.detector;

import com.google.zxing.NotFoundException;
import com.google.zxing.q;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f104454a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f104457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f104458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f104459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f104460g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final q f104462i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f104455b = new ArrayList(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f104461h = new int[3];

    b(com.google.zxing.common.b bVar, int i7, int i8, int i9, int i10, float f7, q qVar) {
        this.f104454a = bVar;
        this.f104456c = i7;
        this.f104457d = i8;
        this.f104458e = i9;
        this.f104459f = i10;
        this.f104460g = f7;
        this.f104462i = qVar;
    }

    private static float a(int[] iArr, int i7) {
        return (i7 - iArr[2]) - (iArr[1] / 2.0f);
    }

    private float b(int i7, int i8, int i9, int i10) {
        com.google.zxing.common.b bVar = this.f104454a;
        int iH = bVar.h();
        int[] iArr = this.f104461h;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        int i11 = i7;
        while (i11 >= 0 && bVar.e(i8, i11)) {
            int i12 = iArr[1];
            if (i12 > i9) {
                break;
            }
            iArr[1] = i12 + 1;
            i11--;
        }
        if (i11 >= 0 && iArr[1] <= i9) {
            while (i11 >= 0 && !bVar.e(i8, i11)) {
                int i13 = iArr[0];
                if (i13 > i9) {
                    break;
                }
                iArr[0] = i13 + 1;
                i11--;
            }
            if (iArr[0] > i9) {
                return Float.NaN;
            }
            int i14 = i7 + 1;
            while (i14 < iH && bVar.e(i8, i14)) {
                int i15 = iArr[1];
                if (i15 > i9) {
                    break;
                }
                iArr[1] = i15 + 1;
                i14++;
            }
            if (i14 != iH && iArr[1] <= i9) {
                while (i14 < iH && !bVar.e(i8, i14)) {
                    int i16 = iArr[2];
                    if (i16 > i9) {
                        break;
                    }
                    iArr[2] = i16 + 1;
                    i14++;
                }
                int i17 = iArr[2];
                if (i17 <= i9 && Math.abs(((iArr[0] + iArr[1]) + i17) - i10) * 5 < i10 * 2 && d(iArr)) {
                    return a(iArr, i14);
                }
            }
        }
        return Float.NaN;
    }

    private boolean d(int[] iArr) {
        float f7 = this.f104460g;
        float f8 = f7 / 2.0f;
        for (int i7 = 0; i7 < 3; i7++) {
            if (Math.abs(f7 - iArr[i7]) >= f8) {
                return false;
            }
        }
        return true;
    }

    private a e(int[] iArr, int i7, int i8) {
        int i9 = iArr[0] + iArr[1] + iArr[2];
        float fA = a(iArr, i8);
        float fB = b(i7, (int) fA, iArr[1] * 2, i9);
        if (Float.isNaN(fB)) {
            return null;
        }
        float f7 = ((iArr[0] + iArr[1]) + iArr[2]) / 3.0f;
        for (a aVar : this.f104455b) {
            if (aVar.f(f7, fB, fA)) {
                return aVar.g(fB, fA, f7);
            }
        }
        a aVar2 = new a(fA, fB, f7);
        this.f104455b.add(aVar2);
        q qVar = this.f104462i;
        if (qVar == null) {
            return null;
        }
        qVar.a(aVar2);
        return null;
    }

    a c() throws NotFoundException {
        a aVarE;
        a aVarE2;
        int i7 = this.f104456c;
        int i8 = this.f104459f;
        int i9 = this.f104458e + i7;
        int i10 = this.f104457d + (i8 / 2);
        int[] iArr = new int[3];
        for (int i11 = 0; i11 < i8; i11++) {
            int i12 = ((i11 & 1) == 0 ? (i11 + 1) / 2 : -((i11 + 1) / 2)) + i10;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            int i13 = i7;
            while (i13 < i9 && !this.f104454a.e(i13, i12)) {
                i13++;
            }
            int i14 = 0;
            while (i13 < i9) {
                if (!this.f104454a.e(i13, i12)) {
                    if (i14 == 1) {
                        i14++;
                    }
                    iArr[i14] = iArr[i14] + 1;
                } else if (i14 == 1) {
                    iArr[1] = iArr[1] + 1;
                } else if (i14 != 2) {
                    i14++;
                    iArr[i14] = iArr[i14] + 1;
                } else {
                    if (d(iArr) && (aVarE2 = e(iArr, i12, i13)) != null) {
                        return aVarE2;
                    }
                    iArr[0] = iArr[2];
                    iArr[1] = 1;
                    iArr[2] = 0;
                    i14 = 1;
                }
                i13++;
            }
            if (d(iArr) && (aVarE = e(iArr, i12, i9)) != null) {
                return aVarE;
            }
        }
        if (this.f104455b.isEmpty()) {
            throw NotFoundException.a();
        }
        return this.f104455b.get(0);
    }
}
