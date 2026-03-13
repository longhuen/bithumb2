package com.google.zxing.qrcode.encoder;

/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f104488a = 3;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f104489b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f104490c = 40;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f104491d = 10;

    private d() {
    }

    static int a(b bVar) {
        return b(bVar, true) + b(bVar, false);
    }

    private static int b(b bVar, boolean z7) {
        int iD = z7 ? bVar.d() : bVar.e();
        int iE = z7 ? bVar.e() : bVar.d();
        byte[][] bArrC = bVar.c();
        int i7 = 0;
        for (int i8 = 0; i8 < iD; i8++) {
            byte b7 = -1;
            int i9 = 0;
            for (int i10 = 0; i10 < iE; i10++) {
                byte b8 = z7 ? bArrC[i8][i10] : bArrC[i10][i8];
                if (b8 == b7) {
                    i9++;
                } else {
                    if (i9 >= 5) {
                        i7 += i9 - 2;
                    }
                    b7 = b8;
                    i9 = 1;
                }
            }
            if (i9 >= 5) {
                i7 += i9 - 2;
            }
        }
        return i7;
    }

    static int c(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i7 = 0;
        for (int i8 = 0; i8 < iD - 1; i8++) {
            int i9 = 0;
            while (i9 < iE - 1) {
                byte[] bArr = bArrC[i8];
                byte b7 = bArr[i9];
                int i10 = i9 + 1;
                if (b7 == bArr[i10]) {
                    byte[] bArr2 = bArrC[i8 + 1];
                    if (b7 == bArr2[i9] && b7 == bArr2[i10]) {
                        i7++;
                    }
                }
                i9 = i10;
            }
        }
        return i7 * 3;
    }

    static int d(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i7 = 0;
        for (int i8 = 0; i8 < iD; i8++) {
            for (int i9 = 0; i9 < iE; i9++) {
                byte[] bArr = bArrC[i8];
                int i10 = i9 + 6;
                if (i10 < iE && bArr[i9] == 1 && bArr[i9 + 1] == 0 && bArr[i9 + 2] == 1 && bArr[i9 + 3] == 1 && bArr[i9 + 4] == 1 && bArr[i9 + 5] == 0 && bArr[i10] == 1 && (g(bArr, i9 - 4, i9) || g(bArr, i9 + 7, i9 + 11))) {
                    i7++;
                }
                int i11 = i8 + 6;
                if (i11 < iD && bArrC[i8][i9] == 1 && bArrC[i8 + 1][i9] == 0 && bArrC[i8 + 2][i9] == 1 && bArrC[i8 + 3][i9] == 1 && bArrC[i8 + 4][i9] == 1 && bArrC[i8 + 5][i9] == 0 && bArrC[i11][i9] == 1 && (h(bArrC, i9, i8 - 4, i8) || h(bArrC, i9, i8 + 7, i8 + 11))) {
                    i7++;
                }
            }
        }
        return i7 * 40;
    }

    static int e(b bVar) {
        byte[][] bArrC = bVar.c();
        int iE = bVar.e();
        int iD = bVar.d();
        int i7 = 0;
        for (int i8 = 0; i8 < iD; i8++) {
            byte[] bArr = bArrC[i8];
            for (int i9 = 0; i9 < iE; i9++) {
                if (bArr[i9] == 1) {
                    i7++;
                }
            }
        }
        int iD2 = bVar.d() * bVar.e();
        return ((Math.abs((i7 << 1) - iD2) * 10) / iD2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static boolean f(int r1, int r2, int r3) {
        /*
            r0 = 1
            switch(r1) {
                case 0: goto L36;
                case 1: goto L37;
                case 2: goto L3e;
                case 3: goto L3a;
                case 4: goto L32;
                case 5: goto L2a;
                case 6: goto L22;
                case 7: goto L18;
                default: goto L4;
            }
        L4:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Invalid mask pattern: "
            r3.<init>(r0)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        L18:
            int r1 = r3 * r2
            int r1 = r1 % 3
            int r3 = r3 + r2
            r2 = r3 & 1
            int r1 = r1 + r2
        L20:
            r1 = r1 & r0
            goto L40
        L22:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L20
        L2a:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L40
        L32:
            int r3 = r3 / 2
            int r2 = r2 / 3
        L36:
            int r3 = r3 + r2
        L37:
            r1 = r3 & 1
            goto L40
        L3a:
            int r3 = r3 + r2
            int r1 = r3 % 3
            goto L40
        L3e:
            int r1 = r2 % 3
        L40:
            if (r1 != 0) goto L43
            return r0
        L43:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.d.f(int, int, int):boolean");
    }

    private static boolean g(byte[] bArr, int i7, int i8) {
        int iMin = Math.min(i8, bArr.length);
        for (int iMax = Math.max(i7, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    private static boolean h(byte[][] bArr, int i7, int i8, int i9) {
        int iMin = Math.min(i9, bArr.length);
        for (int iMax = Math.max(i8, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i7] == 1) {
                return false;
            }
        }
        return true;
    }
}
