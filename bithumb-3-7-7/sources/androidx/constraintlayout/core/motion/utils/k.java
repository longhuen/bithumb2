package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class k extends AbstractC1585b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12613i = "MonotonicCurveFit";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double[] f12614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double[][] f12615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double[][] f12616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f12617g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    double[] f12618h;

    public k(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f12618h = new double[length2];
        int i7 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i7, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i8 = 0; i8 < length2; i8++) {
            int i9 = 0;
            while (i9 < i7) {
                int i10 = i9 + 1;
                double d7 = dArr[i10] - dArr[i9];
                double[] dArr5 = dArr3[i9];
                double d8 = (dArr2[i10][i8] - dArr2[i9][i8]) / d7;
                dArr5[i8] = d8;
                if (i9 == 0) {
                    dArr4[i9][i8] = d8;
                } else {
                    dArr4[i9][i8] = (dArr3[i9 - 1][i8] + d8) * 0.5d;
                }
                i9 = i10;
            }
            dArr4[i7][i8] = dArr3[length - 2][i8];
        }
        for (int i11 = 0; i11 < i7; i11++) {
            for (int i12 = 0; i12 < length2; i12++) {
                double d9 = dArr3[i11][i12];
                if (d9 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    dArr4[i11][i12] = 0.0d;
                    dArr4[i11 + 1][i12] = 0.0d;
                } else {
                    double d10 = dArr4[i11][i12] / d9;
                    int i13 = i11 + 1;
                    double d11 = dArr4[i13][i12] / d9;
                    double dHypot = Math.hypot(d10, d11);
                    if (dHypot > 9.0d) {
                        double d12 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i11];
                        double[] dArr7 = dArr3[i11];
                        dArr6[i12] = d10 * d12 * dArr7[i12];
                        dArr4[i13][i12] = d12 * d11 * dArr7[i12];
                    }
                }
            }
        }
        this.f12614d = dArr;
        this.f12615e = dArr2;
        this.f12616f = dArr4;
    }

    public static k i(String str) {
        double[] dArr = new double[str.length() / 2];
        int iIndexOf = str.indexOf(40) + 1;
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        int i7 = 0;
        while (iIndexOf2 != -1) {
            dArr[i7] = Double.parseDouble(str.substring(iIndexOf, iIndexOf2).trim());
            iIndexOf = iIndexOf2 + 1;
            iIndexOf2 = str.indexOf(44, iIndexOf);
            i7++;
        }
        dArr[i7] = Double.parseDouble(str.substring(iIndexOf, str.indexOf(41, iIndexOf)).trim());
        return j(Arrays.copyOf(dArr, i7 + 1));
    }

    private static k j(double[] dArr) {
        int length = (dArr.length * 3) - 2;
        int length2 = dArr.length - 1;
        double d7 = 1.0d / ((double) length2);
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, 1);
        double[] dArr3 = new double[length];
        for (int i7 = 0; i7 < dArr.length; i7++) {
            double d8 = dArr[i7];
            int i8 = i7 + length2;
            dArr2[i8][0] = d8;
            double d9 = ((double) i7) * d7;
            dArr3[i8] = d9;
            if (i7 > 0) {
                int i9 = (length2 * 2) + i7;
                dArr2[i9][0] = d8 + 1.0d;
                dArr3[i9] = d9 + 1.0d;
                int i10 = i7 - 1;
                dArr2[i10][0] = (d8 - 1.0d) - d7;
                dArr3[i10] = (d9 - 1.0d) - d7;
            }
        }
        return new k(dArr3, dArr2);
    }

    private static double k(double d7, double d8, double d9, double d10, double d11, double d12) {
        double d13 = d8 * d8;
        double d14 = d8 * 6.0d;
        double d15 = 3.0d * d7;
        return ((((((((((-6.0d) * d13) * d10) + (d14 * d10)) + ((6.0d * d13) * d9)) - (d14 * d9)) + ((d15 * d12) * d13)) + ((d15 * d11) * d13)) - (((2.0d * d7) * d12) * d8)) - (((4.0d * d7) * d11) * d8)) + (d7 * d11);
    }

    private static double l(double d7, double d8, double d9, double d10, double d11, double d12) {
        double d13 = d8 * d8;
        double d14 = d13 * d8;
        double d15 = 3.0d * d13;
        double d16 = ((((((-2.0d) * d14) * d10) + (d15 * d10)) + ((d14 * 2.0d) * d9)) - (d15 * d9)) + d9;
        double d17 = d7 * d12;
        double d18 = d7 * d11;
        return ((((d16 + (d17 * d14)) + (d14 * d18)) - (d17 * d13)) - (((d7 * 2.0d) * d11) * d13)) + (d18 * d8);
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double c(double d7, int i7) {
        double d8;
        double d9;
        double dF;
        double[] dArr = this.f12614d;
        int length = dArr.length;
        int i8 = 0;
        if (this.f12617g) {
            double d10 = dArr[0];
            if (d7 <= d10) {
                d8 = this.f12615e[0][i7];
                d9 = d7 - d10;
                dF = f(d10, i7);
            } else {
                int i9 = length - 1;
                double d11 = dArr[i9];
                if (d7 >= d11) {
                    d8 = this.f12615e[i9][i7];
                    d9 = d7 - d11;
                    dF = f(d11, i7);
                }
            }
            return d8 + (d9 * dF);
        }
        if (d7 <= dArr[0]) {
            return this.f12615e[0][i7];
        }
        int i10 = length - 1;
        if (d7 >= dArr[i10]) {
            return this.f12615e[i10][i7];
        }
        while (i8 < length - 1) {
            double[] dArr2 = this.f12614d;
            double d12 = dArr2[i8];
            if (d7 == d12) {
                return this.f12615e[i8][i7];
            }
            int i11 = i8 + 1;
            double d13 = dArr2[i11];
            if (d7 < d13) {
                double d14 = d13 - d12;
                double d15 = (d7 - d12) / d14;
                double[][] dArr3 = this.f12615e;
                double d16 = dArr3[i8][i7];
                double d17 = dArr3[i11][i7];
                double[][] dArr4 = this.f12616f;
                return l(d14, d15, d16, d17, dArr4[i8][i7], dArr4[i11][i7]);
            }
            i8 = i11;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void d(double d7, double[] dArr) {
        double[] dArr2 = this.f12614d;
        int length = dArr2.length;
        int i7 = 0;
        int length2 = this.f12615e[0].length;
        if (this.f12617g) {
            double d8 = dArr2[0];
            if (d7 <= d8) {
                g(d8, this.f12618h);
                for (int i8 = 0; i8 < length2; i8++) {
                    dArr[i8] = this.f12615e[0][i8] + ((d7 - this.f12614d[0]) * this.f12618h[i8]);
                }
                return;
            }
            int i9 = length - 1;
            double d9 = dArr2[i9];
            if (d7 >= d9) {
                g(d9, this.f12618h);
                while (i7 < length2) {
                    dArr[i7] = this.f12615e[i9][i7] + ((d7 - this.f12614d[i9]) * this.f12618h[i7]);
                    i7++;
                }
                return;
            }
        } else {
            if (d7 <= dArr2[0]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    dArr[i10] = this.f12615e[0][i10];
                }
                return;
            }
            int i11 = length - 1;
            if (d7 >= dArr2[i11]) {
                while (i7 < length2) {
                    dArr[i7] = this.f12615e[i11][i7];
                    i7++;
                }
                return;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            if (d7 == this.f12614d[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    dArr[i13] = this.f12615e[i12][i13];
                }
            }
            double[] dArr3 = this.f12614d;
            int i14 = i12 + 1;
            double d10 = dArr3[i14];
            if (d7 < d10) {
                double d11 = dArr3[i12];
                double d12 = d10 - d11;
                double d13 = (d7 - d11) / d12;
                while (i7 < length2) {
                    double[][] dArr4 = this.f12615e;
                    double d14 = dArr4[i12][i7];
                    double d15 = dArr4[i14][i7];
                    double[][] dArr5 = this.f12616f;
                    dArr[i7] = l(d12, d13, d14, d15, dArr5[i12][i7], dArr5[i14][i7]);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void e(double d7, float[] fArr) {
        double[] dArr = this.f12614d;
        int length = dArr.length;
        int i7 = 0;
        int length2 = this.f12615e[0].length;
        if (this.f12617g) {
            double d8 = dArr[0];
            if (d7 <= d8) {
                g(d8, this.f12618h);
                for (int i8 = 0; i8 < length2; i8++) {
                    fArr[i8] = (float) (this.f12615e[0][i8] + ((d7 - this.f12614d[0]) * this.f12618h[i8]));
                }
                return;
            }
            int i9 = length - 1;
            double d9 = dArr[i9];
            if (d7 >= d9) {
                g(d9, this.f12618h);
                while (i7 < length2) {
                    fArr[i7] = (float) (this.f12615e[i9][i7] + ((d7 - this.f12614d[i9]) * this.f12618h[i7]));
                    i7++;
                }
                return;
            }
        } else {
            if (d7 <= dArr[0]) {
                for (int i10 = 0; i10 < length2; i10++) {
                    fArr[i10] = (float) this.f12615e[0][i10];
                }
                return;
            }
            int i11 = length - 1;
            if (d7 >= dArr[i11]) {
                while (i7 < length2) {
                    fArr[i7] = (float) this.f12615e[i11][i7];
                    i7++;
                }
                return;
            }
        }
        int i12 = 0;
        while (i12 < length - 1) {
            if (d7 == this.f12614d[i12]) {
                for (int i13 = 0; i13 < length2; i13++) {
                    fArr[i13] = (float) this.f12615e[i12][i13];
                }
            }
            double[] dArr2 = this.f12614d;
            int i14 = i12 + 1;
            double d10 = dArr2[i14];
            if (d7 < d10) {
                double d11 = dArr2[i12];
                double d12 = d10 - d11;
                double d13 = (d7 - d11) / d12;
                while (i7 < length2) {
                    double[][] dArr3 = this.f12615e;
                    double d14 = dArr3[i12][i7];
                    double d15 = dArr3[i14][i7];
                    double[][] dArr4 = this.f12616f;
                    fArr[i7] = (float) l(d12, d13, d14, d15, dArr4[i12][i7], dArr4[i14][i7]);
                    i7++;
                }
                return;
            }
            i12 = i14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double f(double d7, int i7) {
        double[] dArr = this.f12614d;
        int length = dArr.length;
        int i8 = 0;
        double d8 = dArr[0];
        if (d7 >= d8) {
            d8 = dArr[length - 1];
            if (d7 < d8) {
                d8 = d7;
            }
        }
        while (i8 < length - 1) {
            double[] dArr2 = this.f12614d;
            int i9 = i8 + 1;
            double d9 = dArr2[i9];
            if (d8 <= d9) {
                double d10 = dArr2[i8];
                double d11 = d9 - d10;
                double[][] dArr3 = this.f12615e;
                double d12 = dArr3[i8][i7];
                double d13 = dArr3[i9][i7];
                double[][] dArr4 = this.f12616f;
                return k(d11, (d8 - d10) / d11, d12, d13, dArr4[i8][i7], dArr4[i9][i7]) / d11;
            }
            i8 = i9;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void g(double d7, double[] dArr) {
        double[] dArr2 = this.f12614d;
        int length = dArr2.length;
        int length2 = this.f12615e[0].length;
        double d8 = dArr2[0];
        if (d7 > d8) {
            d8 = dArr2[length - 1];
            if (d7 < d8) {
                d8 = d7;
            }
        }
        int i7 = 0;
        while (i7 < length - 1) {
            double[] dArr3 = this.f12614d;
            int i8 = i7 + 1;
            double d9 = dArr3[i8];
            if (d8 <= d9) {
                double d10 = dArr3[i7];
                double d11 = d9 - d10;
                double d12 = (d8 - d10) / d11;
                for (int i9 = 0; i9 < length2; i9++) {
                    double[][] dArr4 = this.f12615e;
                    double d13 = dArr4[i7][i9];
                    double d14 = dArr4[i8][i9];
                    double[][] dArr5 = this.f12616f;
                    dArr[i9] = k(d11, d12, d13, d14, dArr5[i7][i9], dArr5[i8][i9]) / d11;
                }
                return;
            }
            i7 = i8;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double[] h() {
        return this.f12614d;
    }
}
