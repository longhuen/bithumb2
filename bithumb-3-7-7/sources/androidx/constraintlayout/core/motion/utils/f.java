package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f12546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    a[][] f12547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f12548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double[] f12549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f12550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    double[][] f12551f;

    public static class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final double f12552e = 0.3333333333333333d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final double f12553f = 0.5d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double f12554a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f12555b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f12556c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f12557d;

        public a(double d7, double d8, double d9, double d10) {
            this.f12554a = d7;
            this.f12555b = d8;
            this.f12556c = d9;
            this.f12557d = d10;
        }

        public double a(double d7) {
            return (((((this.f12557d * d7) + this.f12556c) * d7) + this.f12555b) * d7) + this.f12554a;
        }

        public double b(double d7) {
            return (((this.f12557d * 0.3333333333333333d * d7) + (this.f12556c * 0.5d)) * d7) + this.f12555b;
        }
    }

    public f(double[][] dArr) {
        g(dArr);
    }

    static a[] b(int i7, double[] dArr) {
        double[] dArr2 = new double[i7];
        double[] dArr3 = new double[i7];
        double[] dArr4 = new double[i7];
        int i8 = i7 - 1;
        int i9 = 0;
        dArr2[0] = 0.5d;
        int i10 = 1;
        for (int i11 = 1; i11 < i8; i11++) {
            dArr2[i11] = 1.0d / (4.0d - dArr2[i11 - 1]);
        }
        int i12 = i7 - 2;
        dArr2[i8] = 1.0d / (2.0d - dArr2[i12]);
        dArr3[0] = (dArr[1] - dArr[0]) * 3.0d * dArr2[0];
        while (i10 < i8) {
            int i13 = i10 + 1;
            int i14 = i10 - 1;
            dArr3[i10] = (((dArr[i13] - dArr[i14]) * 3.0d) - dArr3[i14]) * dArr2[i10];
            i10 = i13;
        }
        double d7 = (((dArr[i8] - dArr[i12]) * 3.0d) - dArr3[i12]) * dArr2[i8];
        dArr3[i8] = d7;
        dArr4[i8] = d7;
        while (i12 >= 0) {
            dArr4[i12] = dArr3[i12] - (dArr2[i12] * dArr4[i12 + 1]);
            i12--;
        }
        a[] aVarArr = new a[i8];
        while (i9 < i8) {
            double d8 = dArr[i9];
            double d9 = dArr4[i9];
            int i15 = i9 + 1;
            double d10 = dArr[i15];
            double d11 = dArr4[i15];
            aVarArr[i9] = new a((float) d8, d9, (((d10 - d8) * 3.0d) - (d9 * 2.0d)) - d11, ((d8 - d10) * 2.0d) + d9 + d11);
            i9 = i15;
        }
        return aVarArr;
    }

    public double a(a[] aVarArr) {
        int i7;
        int length = aVarArr.length;
        double[] dArr = new double[aVarArr.length];
        double d7 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d8 = 0.0d;
        double dSqrt = 0.0d;
        while (true) {
            i7 = 0;
            if (d8 >= 1.0d) {
                break;
            }
            double d9 = 0.0d;
            while (i7 < aVarArr.length) {
                double d10 = dArr[i7];
                double dA = aVarArr[i7].a(d8);
                dArr[i7] = dA;
                double d11 = d10 - dA;
                d9 += d11 * d11;
                i7++;
            }
            if (d8 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                dSqrt += Math.sqrt(d9);
            }
            d8 += 0.1d;
        }
        while (i7 < aVarArr.length) {
            double d12 = dArr[i7];
            double dA2 = aVarArr[i7].a(1.0d);
            dArr[i7] = dA2;
            double d13 = d12 - dA2;
            d7 += d13 * d13;
            i7++;
        }
        return dSqrt + Math.sqrt(d7);
    }

    public double c(double d7, int i7) {
        double[] dArr;
        double d8 = d7 * this.f12550e;
        int i8 = 0;
        while (true) {
            dArr = this.f12549d;
            if (i8 >= dArr.length - 1) {
                break;
            }
            double d9 = dArr[i8];
            if (d9 >= d8) {
                break;
            }
            d8 -= d9;
            i8++;
        }
        return this.f12547b[i7][i8].a(d8 / dArr[i8]);
    }

    public void d(double d7, double[] dArr) {
        double d8 = d7 * this.f12550e;
        int i7 = 0;
        while (true) {
            double[] dArr2 = this.f12549d;
            if (i7 >= dArr2.length - 1) {
                break;
            }
            double d9 = dArr2[i7];
            if (d9 >= d8) {
                break;
            }
            d8 -= d9;
            i7++;
        }
        for (int i8 = 0; i8 < dArr.length; i8++) {
            dArr[i8] = this.f12547b[i8][i7].a(d8 / this.f12549d[i7]);
        }
    }

    public void e(double d7, float[] fArr) {
        double d8 = d7 * this.f12550e;
        int i7 = 0;
        while (true) {
            double[] dArr = this.f12549d;
            if (i7 >= dArr.length - 1) {
                break;
            }
            double d9 = dArr[i7];
            if (d9 >= d8) {
                break;
            }
            d8 -= d9;
            i7++;
        }
        for (int i8 = 0; i8 < fArr.length; i8++) {
            fArr[i8] = (float) this.f12547b[i8][i7].a(d8 / this.f12549d[i7]);
        }
    }

    public void f(double d7, double[] dArr) {
        double d8 = d7 * this.f12550e;
        int i7 = 0;
        while (true) {
            double[] dArr2 = this.f12549d;
            if (i7 >= dArr2.length - 1) {
                break;
            }
            double d9 = dArr2[i7];
            if (d9 >= d8) {
                break;
            }
            d8 -= d9;
            i7++;
        }
        for (int i8 = 0; i8 < dArr.length; i8++) {
            dArr[i8] = this.f12547b[i8][i7].b(d8 / this.f12549d[i7]);
        }
    }

    public void g(double[][] dArr) {
        int i7;
        int length = dArr[0].length;
        this.f12548c = length;
        int length2 = dArr.length;
        this.f12546a = length2;
        this.f12551f = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
        this.f12547b = new a[this.f12548c][];
        for (int i8 = 0; i8 < this.f12548c; i8++) {
            for (int i9 = 0; i9 < this.f12546a; i9++) {
                this.f12551f[i8][i9] = dArr[i9][i8];
            }
        }
        int i10 = 0;
        while (true) {
            i7 = this.f12548c;
            if (i10 >= i7) {
                break;
            }
            a[][] aVarArr = this.f12547b;
            double[] dArr2 = this.f12551f[i10];
            aVarArr[i10] = b(dArr2.length, dArr2);
            i10++;
        }
        this.f12549d = new double[this.f12546a - 1];
        this.f12550e = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        a[] aVarArr2 = new a[i7];
        for (int i11 = 0; i11 < this.f12549d.length; i11++) {
            for (int i12 = 0; i12 < this.f12548c; i12++) {
                aVarArr2[i12] = this.f12547b[i12][i11];
            }
            double d7 = this.f12550e;
            double[] dArr3 = this.f12549d;
            double dA = a(aVarArr2);
            dArr3[i11] = dA;
            this.f12550e = d7 + dA;
        }
    }

    public f() {
    }
}
