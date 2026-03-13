package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static String f12619i = "Oscillator";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f12620j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f12621k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f12622l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f12623m = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f12624n = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f12625o = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f12626p = 6;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f12627q = 7;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double[] f12630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f12631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    k f12632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f12633f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float[] f12628a = new float[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    double[] f12629b = new double[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    double f12634g = 6.283185307179586d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f12635h = false;

    public void a(double d7, float f7) {
        int length = this.f12628a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f12629b, d7);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f12629b = Arrays.copyOf(this.f12629b, length);
        this.f12628a = Arrays.copyOf(this.f12628a, length);
        this.f12630c = new double[length];
        double[] dArr = this.f12629b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f12629b[iBinarySearch] = d7;
        this.f12628a[iBinarySearch] = f7;
        this.f12635h = false;
    }

    double b(double d7) {
        if (d7 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d7 = 1.0E-5d;
        } else if (d7 >= 1.0d) {
            d7 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f12629b, d7);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i7 = -iBinarySearch;
        int i8 = i7 - 1;
        float[] fArr = this.f12628a;
        float f7 = fArr[i8];
        int i9 = i7 - 2;
        float f8 = fArr[i9];
        double[] dArr = this.f12629b;
        double d8 = dArr[i8];
        double d9 = dArr[i9];
        double d10 = ((double) (f7 - f8)) / (d8 - d9);
        return (d7 * d10) + (((double) f8) - (d10 * d9));
    }

    double c(double d7) {
        if (d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d7 = 0.0d;
        } else if (d7 > 1.0d) {
            d7 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f12629b, d7);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i7 = -iBinarySearch;
        int i8 = i7 - 1;
        float[] fArr = this.f12628a;
        float f7 = fArr[i8];
        int i9 = i7 - 2;
        float f8 = fArr[i9];
        double[] dArr = this.f12629b;
        double d8 = dArr[i8];
        double d9 = dArr[i9];
        double d10 = ((double) (f7 - f8)) / (d8 - d9);
        return this.f12630c[i9] + ((((double) f8) - (d10 * d9)) * (d7 - d9)) + ((d10 * ((d7 * d7) - (d9 * d9))) / 2.0d);
    }

    public double d(double d7, double d8, double d9) {
        double dC = d8 + c(d7);
        double dB = b(d7) + d9;
        switch (this.f12633f) {
            case 1:
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 2:
                return dB * 4.0d * Math.signum((((dC * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dB * 2.0d;
            case 4:
                return (-dB) * 2.0d;
            case 5:
                double d10 = this.f12634g;
                return (-d10) * dB * Math.sin(d10 * dC);
            case 6:
                return dB * 4.0d * ((((dC * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.f12632e.f(dC % 1.0d, 0);
            default:
                double d11 = this.f12634g;
                return dB * d11 * Math.cos(d11 * dC);
        }
    }

    public double e(double d7, double d8) {
        double dAbs;
        double dC = c(d7) + d8;
        switch (this.f12633f) {
            case 1:
                return Math.signum(0.5d - (dC % 1.0d));
            case 2:
                dAbs = Math.abs((((dC * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dC * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dC * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f12634g * (d8 + dC));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dC * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.f12632e.c(dC % 1.0d, 0);
            default:
                return Math.sin(this.f12634g * dC);
        }
        return 1.0d - dAbs;
    }

    public void f() {
        double d7 = 0.0d;
        int i7 = 0;
        while (true) {
            float[] fArr = this.f12628a;
            if (i7 >= fArr.length) {
                break;
            }
            d7 += (double) fArr[i7];
            i7++;
        }
        double d8 = 0.0d;
        int i8 = 1;
        while (true) {
            float[] fArr2 = this.f12628a;
            if (i8 >= fArr2.length) {
                break;
            }
            int i9 = i8 - 1;
            float f7 = (fArr2[i9] + fArr2[i8]) / 2.0f;
            double[] dArr = this.f12629b;
            d8 += (dArr[i8] - dArr[i9]) * ((double) f7);
            i8++;
        }
        int i10 = 0;
        while (true) {
            float[] fArr3 = this.f12628a;
            if (i10 >= fArr3.length) {
                break;
            }
            fArr3[i10] = (float) (((double) fArr3[i10]) * (d7 / d8));
            i10++;
        }
        this.f12630c[0] = 0.0d;
        int i11 = 1;
        while (true) {
            float[] fArr4 = this.f12628a;
            if (i11 >= fArr4.length) {
                this.f12635h = true;
                return;
            }
            int i12 = i11 - 1;
            float f8 = (fArr4[i12] + fArr4[i11]) / 2.0f;
            double[] dArr2 = this.f12629b;
            double d9 = dArr2[i11] - dArr2[i12];
            double[] dArr3 = this.f12630c;
            dArr3[i11] = dArr3[i12] + (d9 * ((double) f8));
            i11++;
        }
    }

    public void g(int i7, String str) {
        this.f12633f = i7;
        this.f12631d = str;
        if (str != null) {
            this.f12632e = k.i(str);
        }
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f12629b) + " period=" + Arrays.toString(this.f12628a);
    }
}
