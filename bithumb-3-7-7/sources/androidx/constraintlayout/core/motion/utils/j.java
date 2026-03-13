package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public class j extends AbstractC1585b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12607i = "LinearCurveFit";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double[] f12608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double[][] f12609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f12610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12611g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    double[] f12612h;

    public j(double[] dArr, double[][] dArr2) {
        this.f12610f = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f12612h = new double[length2];
        this.f12608d = dArr;
        this.f12609e = dArr2;
        if (length2 > 2) {
            double d7 = 0.0d;
            double d8 = 0.0d;
            int i7 = 0;
            while (i7 < dArr.length) {
                double d9 = dArr2[i7][0];
                if (i7 > 0) {
                    Math.hypot(d9 - d7, d9 - d8);
                }
                i7++;
                d7 = d9;
                d8 = d7;
            }
            this.f12610f = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
    }

    private double i(double d7) {
        if (Double.isNaN(this.f12610f)) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        double[] dArr = this.f12608d;
        int length = dArr.length;
        if (d7 <= dArr[0]) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i7 = length - 1;
        if (d7 >= dArr[i7]) {
            return this.f12610f;
        }
        double dHypot = 0.0d;
        double d8 = 0.0d;
        double d9 = 0.0d;
        int i8 = 0;
        while (i8 < i7) {
            double[] dArr2 = this.f12609e[i8];
            double d10 = dArr2[0];
            double d11 = dArr2[1];
            if (i8 > 0) {
                dHypot += Math.hypot(d10 - d8, d11 - d9);
            }
            double[] dArr3 = this.f12608d;
            double d12 = dArr3[i8];
            if (d7 == d12) {
                return dHypot;
            }
            int i9 = i8 + 1;
            double d13 = dArr3[i9];
            if (d7 < d13) {
                double d14 = (d7 - d12) / (d13 - d12);
                double[][] dArr4 = this.f12609e;
                double[] dArr5 = dArr4[i8];
                double d15 = dArr5[0];
                double[] dArr6 = dArr4[i9];
                double d16 = 1.0d - d14;
                return dHypot + Math.hypot(d11 - ((dArr5[1] * d16) + (dArr6[1] * d14)), d10 - ((d15 * d16) + (dArr6[0] * d14)));
            }
            i8 = i9;
            d8 = d10;
            d9 = d11;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double c(double d7, int i7) {
        double d8;
        double d9;
        double dF;
        double[] dArr = this.f12608d;
        int length = dArr.length;
        int i8 = 0;
        if (this.f12611g) {
            double d10 = dArr[0];
            if (d7 <= d10) {
                d8 = this.f12609e[0][i7];
                d9 = d7 - d10;
                dF = f(d10, i7);
            } else {
                int i9 = length - 1;
                double d11 = dArr[i9];
                if (d7 >= d11) {
                    d8 = this.f12609e[i9][i7];
                    d9 = d7 - d11;
                    dF = f(d11, i7);
                }
            }
            return d8 + (d9 * dF);
        }
        if (d7 <= dArr[0]) {
            return this.f12609e[0][i7];
        }
        int i10 = length - 1;
        if (d7 >= dArr[i10]) {
            return this.f12609e[i10][i7];
        }
        while (i8 < length - 1) {
            double[] dArr2 = this.f12608d;
            double d12 = dArr2[i8];
            if (d7 == d12) {
                return this.f12609e[i8][i7];
            }
            int i11 = i8 + 1;
            double d13 = dArr2[i11];
            if (d7 < d13) {
                double d14 = (d7 - d12) / (d13 - d12);
                double[][] dArr3 = this.f12609e;
                return (dArr3[i8][i7] * (1.0d - d14)) + (dArr3[i11][i7] * d14);
            }
            i8 = i11;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void d(double d7, double[] dArr) {
        double[] dArr2 = this.f12608d;
        int length = dArr2.length;
        int i7 = 0;
        int length2 = this.f12609e[0].length;
        if (this.f12611g) {
            double d8 = dArr2[0];
            if (d7 <= d8) {
                g(d8, this.f12612h);
                for (int i8 = 0; i8 < length2; i8++) {
                    dArr[i8] = this.f12609e[0][i8] + ((d7 - this.f12608d[0]) * this.f12612h[i8]);
                }
                return;
            }
            int i9 = length - 1;
            double d9 = dArr2[i9];
            if (d7 >= d9) {
                g(d9, this.f12612h);
                while (i7 < length2) {
                    dArr[i7] = this.f12609e[i9][i7] + ((d7 - this.f12608d[i9]) * this.f12612h[i7]);
                    i7++;
                }
                return;
            }
        } else {
            if (d7 <= dArr2[0]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = this.f12609e[0][i10];
                }
                return;
            }
            int i11 = length - 1;
            if (d7 >= dArr2[i11]) {
                while (i7 < length2) {
                    dArr[i7] = this.f12609e[i11][i7];
                    i7++;
                }
                return;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            if (d7 == this.f12608d[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    dArr[i13] = this.f12609e[i12][i13];
                }
            }
            double[] dArr3 = this.f12608d;
            int i14 = i12 + 1;
            double d10 = dArr3[i14];
            if (d7 < d10) {
                double d11 = dArr3[i12];
                double d12 = (d7 - d11) / (d10 - d11);
                while (i7 < length2) {
                    double[][] dArr4 = this.f12609e;
                    dArr[i7] = (dArr4[i12][i7] * (1.0d - d12)) + (dArr4[i14][i7] * d12);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void e(double d7, float[] fArr) {
        double[] dArr = this.f12608d;
        int length = dArr.length;
        int i7 = 0;
        int length2 = this.f12609e[0].length;
        if (this.f12611g) {
            double d8 = dArr[0];
            if (d7 <= d8) {
                g(d8, this.f12612h);
                for (int i8 = 0; i8 < length2; i8++) {
                    fArr[i8] = (float) (this.f12609e[0][i8] + ((d7 - this.f12608d[0]) * this.f12612h[i8]));
                }
                return;
            }
            int i9 = length - 1;
            double d9 = dArr[i9];
            if (d7 >= d9) {
                g(d9, this.f12612h);
                while (i7 < length2) {
                    fArr[i7] = (float) (this.f12609e[i9][i7] + ((d7 - this.f12608d[i9]) * this.f12612h[i7]));
                    i7++;
                }
                return;
            }
        } else {
            if (d7 <= dArr[0]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) this.f12609e[0][i10];
                }
                return;
            }
            int i11 = length - 1;
            if (d7 >= dArr[i11]) {
                while (i7 < length2) {
                    fArr[i7] = (float) this.f12609e[i11][i7];
                    i7++;
                }
                return;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            if (d7 == this.f12608d[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    fArr[i13] = (float) this.f12609e[i12][i13];
                }
            }
            double[] dArr2 = this.f12608d;
            int i14 = i12 + 1;
            double d10 = dArr2[i14];
            if (d7 < d10) {
                double d11 = dArr2[i12];
                double d12 = (d7 - d11) / (d10 - d11);
                while (i7 < length2) {
                    double[][] dArr3 = this.f12609e;
                    fArr[i7] = (float) ((dArr3[i12][i7] * (1.0d - d12)) + (dArr3[i14][i7] * d12));
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double f(double r8, int r10) {
        /*
            r7 = this;
            double[] r0 = r7.f12608d
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r8 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L15
            goto La
        L15:
            int r0 = r1 + (-1)
            if (r2 >= r0) goto L35
            double[] r0 = r7.f12608d
            int r3 = r2 + 1
            r4 = r0[r3]
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 > 0) goto L33
            r8 = r0[r2]
            double r4 = r4 - r8
            double[][] r8 = r7.f12609e
            r9 = r8[r2]
            r0 = r9[r10]
            r8 = r8[r3]
            r9 = r8[r10]
            double r9 = r9 - r0
            double r9 = r9 / r4
            return r9
        L33:
            r2 = r3
            goto L15
        L35:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.j.f(double, int):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void g(double r13, double[] r15) {
        /*
            r12 = this;
            double[] r0 = r12.f12608d
            int r1 = r0.length
            double[][] r2 = r12.f12609e
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r13 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            r0 = 0
        L1b:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L41
            double[] r4 = r12.f12608d
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r8 > 0) goto L3f
            r13 = r4[r0]
            double r6 = r6 - r13
        L2c:
            if (r3 >= r2) goto L41
            double[][] r13 = r12.f12609e
            r14 = r13[r0]
            r8 = r14[r3]
            r13 = r13[r5]
            r10 = r13[r3]
            double r10 = r10 - r8
            double r10 = r10 / r6
            r15[r3] = r10
            int r3 = r3 + 1
            goto L2c
        L3f:
            r0 = r5
            goto L1b
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.motion.utils.j.g(double, double[]):void");
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double[] h() {
        return this.f12608d;
    }
}
