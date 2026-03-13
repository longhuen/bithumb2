package f4;

import com.google.zxing.NotFoundException;
import com.google.zxing.p;

/* JADX INFO: renamed from: f4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class C6962b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f130470b = 32;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.zxing.common.b f130471a;

    public C6962b(com.google.zxing.common.b bVar) {
        this.f130471a = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0031 A[EDGE_INSN: B:70:0x0031->B:22:0x0031 BREAK  A[LOOP:1: B:13:0x001c->B:73:0x001c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0068 A[EDGE_INSN: B:86:0x0068->B:47:0x0068 BREAK  A[LOOP:3: B:38:0x0053->B:91:0x0053], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int[] a(int r5, int r6, int r7, int r8, boolean r9) {
        /*
            r4 = this;
            int r0 = r7 + r8
            int r0 = r0 / 2
            r1 = r0
        L5:
            if (r1 < r7) goto L3a
            com.google.zxing.common.b r2 = r4.f130471a
            if (r9 == 0) goto L12
            boolean r2 = r2.e(r1, r5)
            if (r2 == 0) goto L1b
            goto L18
        L12:
            boolean r2 = r2.e(r5, r1)
            if (r2 == 0) goto L1b
        L18:
            int r1 = r1 + (-1)
            goto L5
        L1b:
            r2 = r1
        L1c:
            int r2 = r2 + (-1)
            if (r2 < r7) goto L31
            com.google.zxing.common.b r3 = r4.f130471a
            if (r9 == 0) goto L2b
            boolean r3 = r3.e(r2, r5)
            if (r3 == 0) goto L1c
            goto L31
        L2b:
            boolean r3 = r3.e(r5, r2)
            if (r3 == 0) goto L1c
        L31:
            int r3 = r1 - r2
            if (r2 < r7) goto L3a
            if (r3 <= r6) goto L38
            goto L3a
        L38:
            r1 = r2
            goto L5
        L3a:
            int r1 = r1 + 1
        L3c:
            if (r0 >= r8) goto L71
            com.google.zxing.common.b r7 = r4.f130471a
            if (r9 == 0) goto L49
            boolean r7 = r7.e(r0, r5)
            if (r7 == 0) goto L52
            goto L4f
        L49:
            boolean r7 = r7.e(r5, r0)
            if (r7 == 0) goto L52
        L4f:
            int r0 = r0 + 1
            goto L3c
        L52:
            r7 = r0
        L53:
            int r7 = r7 + 1
            if (r7 >= r8) goto L68
            com.google.zxing.common.b r2 = r4.f130471a
            if (r9 == 0) goto L62
            boolean r2 = r2.e(r7, r5)
            if (r2 == 0) goto L53
            goto L68
        L62:
            boolean r2 = r2.e(r5, r7)
            if (r2 == 0) goto L53
        L68:
            int r2 = r7 - r0
            if (r7 >= r8) goto L71
            if (r2 <= r6) goto L6f
            goto L71
        L6f:
            r0 = r7
            goto L3c
        L71:
            int r0 = r0 + (-1)
            if (r0 <= r1) goto L7a
            int[] r5 = new int[]{r1, r0}
            return r5
        L7a:
            r5 = 0
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.C6962b.a(int, int, int, int, boolean):int[]");
    }

    private p c(int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) throws NotFoundException {
        int[] iArr = null;
        int i16 = i7;
        int i17 = i11;
        while (i17 < i14 && i17 >= i13 && i16 < i10 && i16 >= i9) {
            int[] iArrA = i8 == 0 ? a(i17, i15, i9, i10, true) : a(i16, i15, i13, i14, false);
            if (iArrA == null) {
                if (iArr == null) {
                    throw NotFoundException.a();
                }
                if (i8 == 0) {
                    int i18 = i17 - i12;
                    int i19 = iArr[0];
                    if (i19 >= i7) {
                        return new p(iArr[1], i18);
                    }
                    if (iArr[1] > i7) {
                        return new p(iArr[i12 <= 0 ? (char) 1 : (char) 0], i18);
                    }
                    return new p(i19, i18);
                }
                int i20 = i16 - i8;
                int i21 = iArr[0];
                if (i21 >= i11) {
                    return new p(i20, iArr[1]);
                }
                if (iArr[1] > i11) {
                    return new p(i20, iArr[i8 >= 0 ? (char) 1 : (char) 0]);
                }
                return new p(i20, i21);
            }
            i17 += i12;
            i16 += i8;
            iArr = iArrA;
        }
        throw NotFoundException.a();
    }

    public p[] b() throws NotFoundException {
        int iH = this.f130471a.h();
        int iL = this.f130471a.l();
        int i7 = iH / 2;
        int i8 = iL / 2;
        int iMax = Math.max(1, iH / 256);
        int iMax2 = Math.max(1, iL / 256);
        int i9 = -iMax;
        int i10 = i8 / 2;
        int iD = ((int) c(i8, 0, 0, iL, i7, i9, 0, iH, i10).d()) - 1;
        int i11 = i7 / 2;
        p pVarC = c(i8, -iMax2, 0, iL, i7, 0, iD, iH, i11);
        int iC = ((int) pVarC.c()) - 1;
        p pVarC2 = c(i8, iMax2, iC, iL, i7, 0, iD, iH, i11);
        int iC2 = ((int) pVarC2.c()) + 1;
        p pVarC3 = c(i8, 0, iC, iC2, i7, iMax, iD, iH, i10);
        return new p[]{c(i8, 0, iC, iC2, i7, i9, iD, ((int) pVarC3.d()) + 1, i8 / 4), pVarC, pVarC2, pVarC3};
    }
}
