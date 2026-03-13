package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1587d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f12526c = "cubic(0.4, 0.0, 0.2, 1)";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12527d = "cubic(0.4, 0.05, 0.8, 0.7)";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f12528e = "cubic(0.0, 0.0, 0.2, 0.95)";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12529f = "cubic(1, 1, 0, 0)";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f12535a = "identity";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static C1587d f12525b = new C1587d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f12532i = "standard";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f12531h = "accelerate";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f12530g = "decelerate";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f12533j = "linear";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String[] f12534k = {f12532i, f12531h, f12530g, f12533j};

    public static C1587d c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new q(str);
        }
        if (str.startsWith("Schlick")) {
            return new n(str);
        }
        switch (str) {
            case "accelerate":
                return new a(f12527d);
            case "decelerate":
                return new a(f12528e);
            case "linear":
                return new a(f12529f);
            case "standard":
                return new a(f12526c);
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f12534k));
                return f12525b;
        }
    }

    public double a(double d7) {
        return d7;
    }

    public double b(double d7) {
        return 1.0d;
    }

    public String toString() {
        return this.f12535a;
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.d$a */
    static class a extends C1587d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static double f12536p = 0.01d;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static double f12537q = 1.0E-4d;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f12538l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f12539m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f12540n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f12541o;

        a(String str) {
            this.f12535a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f12538l = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i7 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i7);
            this.f12539m = Double.parseDouble(str.substring(i7, iIndexOf3).trim());
            int i8 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i8);
            this.f12540n = Double.parseDouble(str.substring(i8, iIndexOf4).trim());
            int i9 = iIndexOf4 + 1;
            this.f12541o = Double.parseDouble(str.substring(i9, str.indexOf(41, i9)).trim());
        }

        private double d(double d7) {
            double d8 = 1.0d - d7;
            double d9 = this.f12538l;
            double d10 = this.f12540n;
            return (d8 * 3.0d * d8 * d9) + (d8 * 6.0d * d7 * (d10 - d9)) + (3.0d * d7 * d7 * (1.0d - d10));
        }

        private double e(double d7) {
            double d8 = 1.0d - d7;
            double d9 = this.f12539m;
            double d10 = this.f12541o;
            return (d8 * 3.0d * d8 * d9) + (d8 * 6.0d * d7 * (d10 - d9)) + (3.0d * d7 * d7 * (1.0d - d10));
        }

        private double f(double d7) {
            double d8 = 1.0d - d7;
            double d9 = 3.0d * d8;
            return (this.f12538l * d8 * d9 * d7) + (this.f12540n * d9 * d7 * d7) + (d7 * d7 * d7);
        }

        private double g(double d7) {
            double d8 = 1.0d - d7;
            double d9 = 3.0d * d8;
            return (this.f12539m * d8 * d9 * d7) + (this.f12541o * d9 * d7 * d7) + (d7 * d7 * d7);
        }

        @Override // androidx.constraintlayout.core.motion.utils.C1587d
        public double a(double d7) {
            if (d7 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            if (d7 >= 1.0d) {
                return 1.0d;
            }
            double d8 = 0.5d;
            double d9 = 0.5d;
            while (d8 > f12536p) {
                d8 *= 0.5d;
                d9 = f(d9) < d7 ? d9 + d8 : d9 - d8;
            }
            double d10 = d9 - d8;
            double dF = f(d10);
            double d11 = d9 + d8;
            double dF2 = f(d11);
            double dG = g(d10);
            return (((g(d11) - dG) * (d7 - dF)) / (dF2 - dF)) + dG;
        }

        @Override // androidx.constraintlayout.core.motion.utils.C1587d
        public double b(double d7) {
            double d8 = 0.5d;
            double d9 = 0.5d;
            while (d8 > f12537q) {
                d8 *= 0.5d;
                d9 = f(d9) < d7 ? d9 + d8 : d9 - d8;
            }
            double d10 = d9 - d8;
            double d11 = d9 + d8;
            return (g(d11) - g(d10)) / (f(d11) - f(d10));
        }

        void h(double d7, double d8, double d9, double d10) {
            this.f12538l = d7;
            this.f12539m = d8;
            this.f12540n = d9;
            this.f12541o = d10;
        }

        public a(double d7, double d8, double d9, double d10) {
            h(d7, d8, d9, d10);
        }
    }
}
