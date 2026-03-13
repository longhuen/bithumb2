package com.google.zxing.common;

import com.google.zxing.NotFoundException;
import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.google.zxing.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f103803d = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f103804e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f103805f = 32;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final byte[] f103806g = new byte[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f103807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f103808c;

    public h(com.google.zxing.h hVar) {
        super(hVar);
        this.f103807b = f103806g;
        this.f103808c = new int[32];
    }

    private static int g(int[] iArr) throws NotFoundException {
        int length = iArr.length;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            if (i11 > i7) {
                i9 = i10;
                i7 = i11;
            }
            if (i11 > i8) {
                i8 = i11;
            }
        }
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < length; i14++) {
            int i15 = i14 - i9;
            int i16 = iArr[i14] * i15 * i15;
            if (i16 > i13) {
                i12 = i14;
                i13 = i16;
            }
        }
        if (i9 <= i12) {
            int i17 = i9;
            i9 = i12;
            i12 = i17;
        }
        if (i9 - i12 <= length / 16) {
            throw NotFoundException.a();
        }
        int i18 = i9 - 1;
        int i19 = i18;
        int i20 = -1;
        while (i18 > i12) {
            int i21 = i18 - i12;
            int i22 = i21 * i21 * (i9 - i18) * (i8 - iArr[i18]);
            if (i22 > i20) {
                i19 = i18;
                i20 = i22;
            }
            i18--;
        }
        return i19 << 3;
    }

    private void h(int i7) {
        if (this.f103807b.length < i7) {
            this.f103807b = new byte[i7];
        }
        for (int i8 = 0; i8 < 32; i8++) {
            this.f103808c[i8] = 0;
        }
    }

    @Override // com.google.zxing.b
    public com.google.zxing.b a(com.google.zxing.h hVar) {
        return new h(hVar);
    }

    @Override // com.google.zxing.b
    public b b() throws NotFoundException {
        com.google.zxing.h hVarE = e();
        int iE = hVarE.e();
        int iB = hVarE.b();
        b bVar = new b(iE, iB);
        h(iE);
        int[] iArr = this.f103808c;
        for (int i7 = 1; i7 < 5; i7++) {
            byte[] bArrD = hVarE.d((iB * i7) / 5, this.f103807b);
            int i8 = (iE << 2) / 5;
            for (int i9 = iE / 5; i9 < i8; i9++) {
                int i10 = (bArrD[i9] & w0.f144910d) >> 3;
                iArr[i10] = iArr[i10] + 1;
            }
        }
        int iG = g(iArr);
        byte[] bArrC = hVarE.c();
        for (int i11 = 0; i11 < iB; i11++) {
            int i12 = i11 * iE;
            for (int i13 = 0; i13 < iE; i13++) {
                if ((bArrC[i12 + i13] & w0.f144910d) < iG) {
                    bVar.o(i13, i11);
                }
            }
        }
        return bVar;
    }

    @Override // com.google.zxing.b
    public a c(int i7, a aVar) throws NotFoundException {
        com.google.zxing.h hVarE = e();
        int iE = hVarE.e();
        if (aVar == null || aVar.l() < iE) {
            aVar = new a(iE);
        } else {
            aVar.d();
        }
        h(iE);
        byte[] bArrD = hVarE.d(i7, this.f103807b);
        int[] iArr = this.f103808c;
        for (int i8 = 0; i8 < iE; i8++) {
            int i9 = (bArrD[i8] & w0.f144910d) >> 3;
            iArr[i9] = iArr[i9] + 1;
        }
        int iG = g(iArr);
        if (iE < 3) {
            for (int i10 = 0; i10 < iE; i10++) {
                if ((bArrD[i10] & w0.f144910d) < iG) {
                    aVar.q(i10);
                }
            }
        } else {
            int i11 = 1;
            int i12 = bArrD[0] & w0.f144910d;
            int i13 = bArrD[1] & w0.f144910d;
            while (i11 < iE - 1) {
                int i14 = i11 + 1;
                int i15 = bArrD[i14] & w0.f144910d;
                if ((((i13 << 2) - i12) - i15) / 2 < iG) {
                    aVar.q(i11);
                }
                i12 = i13;
                i11 = i14;
                i13 = i15;
            }
        }
        return aVar;
    }
}
