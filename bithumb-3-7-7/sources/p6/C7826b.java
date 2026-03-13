package p6;

import com.xshield.dc;

/* JADX INFO: renamed from: p6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C7826b {
    public static double a(double d7, double d8) {
        return Double.isNaN(d7) ? d8 : Double.isNaN(d8) ? d7 : Math.max(d7, d8);
    }

    public static double b(double d7, double d8, double d9) {
        return a(a(d7, d8), d9);
    }

    public static double c(double[] dArr) {
        if (dArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (dArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        double dA = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            dA = a(dArr[i7], dA);
        }
        return dA;
    }

    public static float d(float f7, float f8) {
        return Float.isNaN(f7) ? f8 : Float.isNaN(f8) ? f7 : Math.max(f7, f8);
    }

    public static float e(float f7, float f8, float f9) {
        return d(d(f7, f8), f9);
    }

    public static float f(float[] fArr) {
        if (fArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (fArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        float fD = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            fD = d(fArr[i7], fD);
        }
        return fD;
    }

    public static double g(double d7, double d8) {
        return Double.isNaN(d7) ? d8 : Double.isNaN(d8) ? d7 : Math.min(d7, d8);
    }

    public static double h(double d7, double d8, double d9) {
        return g(g(d7, d8), d9);
    }

    public static double i(double[] dArr) {
        if (dArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (dArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        double dG = dArr[0];
        for (int i7 = 1; i7 < dArr.length; i7++) {
            dG = g(dArr[i7], dG);
        }
        return dG;
    }

    public static float j(float f7, float f8) {
        return Float.isNaN(f7) ? f8 : Float.isNaN(f8) ? f7 : Math.min(f7, f8);
    }

    public static float k(float f7, float f8, float f9) {
        return j(j(f7, f8), f9);
    }

    public static float l(float[] fArr) {
        if (fArr == null) {
            throw new IllegalArgumentException(dc.m985(-85999684));
        }
        if (fArr.length == 0) {
            throw new IllegalArgumentException(dc.m992(-872653597));
        }
        float fJ = fArr[0];
        for (int i7 = 1; i7 < fArr.length; i7++) {
            fJ = j(fArr[i7], fJ);
        }
        return fJ;
    }
}
