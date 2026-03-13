package com.scichart.core.utility;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double[] f125561a = {1.0d, 10.0d, 100.0d, 1000.0d, 10000.0d, 100000.0d, 1000000.0d, 1.0E7d, 1.0E8d, 1.0E9d, 1.0E10d, 1.0E11d, 1.0E12d, 1.0E13d, 1.0E14d, 1.0E15d};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final double f125562b = 1.0E-15d;

    public static boolean a(double d7, double d8) {
        double dF = f(d7, 15);
        if (Math.abs(d8) < 1.0E-15d) {
            return false;
        }
        double dAbs = Math.abs(dF / d8);
        return Math.abs(dAbs - ((double) Math.round(dAbs))) <= 1.0E-15d * dAbs;
    }

    public static boolean b(double d7, double d8, double d9) {
        return Math.abs(l(d7, d8, d9) - d7) <= 1.0E-15d;
    }

    public static boolean c(double d7) {
        return b.k(d7);
    }

    public static boolean d(double d7) {
        return Math.abs(d7) <= 1.0E-15d;
    }

    public static double e(double d7, double d8) {
        return Math.log(d7) / Math.log(d8);
    }

    public static double f(double d7, int i7) {
        return j(d7, i7, false);
    }

    public static double g(double d7, double d8) {
        return Math.floor(d7 / d8) * d8;
    }

    public static double h(double d7, double d8, double d9) {
        boolean z7 = Math.signum(d7) == -1.0d;
        double dF = f(e(Math.abs(d7), d9) / e(Math.abs(d8), d9), 5);
        double dFloor = Math.floor(dF);
        if (Math.abs(dFloor - dF) < 1.0E-15d) {
            return d7;
        }
        if (z7) {
            dFloor -= 1.0d;
        }
        double dPow = Math.pow(d8, dFloor);
        return z7 ? -dPow : dPow;
    }

    public static double i(double d7) {
        return Math.round(d7);
    }

    public static double j(double d7, int i7, boolean z7) {
        double d8 = f125561a[i7];
        return (z7 ? Math.round(r3) : Math.rint(d7 * d8)) / d8;
    }

    public static double k(double d7, double d8) {
        double dCeil = Math.ceil(d7 / d8) * d8;
        return dCeil == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : dCeil;
    }

    public static double l(double d7, double d8, double d9) {
        boolean z7 = Math.signum(d7) == -1.0d;
        double dF = f(e(Math.abs(d7), d9) / e(Math.abs(d8), d9), 5);
        double dCeil = Math.ceil(dF);
        if (Math.abs(dCeil - dF) < 1.0E-15d) {
            return d7;
        }
        if (z7) {
            dCeil -= 1.0d;
        }
        double dPow = Math.pow(d8, dCeil);
        return z7 ? -dPow : dPow;
    }
}
