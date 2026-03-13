package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class n extends C1587d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final boolean f12640o = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    double f12641l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    double f12642m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    double f12643n;

    n(String str) {
        this.f12535a = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.f12641l = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i7 = iIndexOf2 + 1;
        this.f12642m = Double.parseDouble(str.substring(i7, str.indexOf(44, i7)).trim());
    }

    private double d(double d7) {
        double d8 = this.f12642m;
        if (d7 < d8) {
            double d9 = this.f12641l;
            return ((d9 * d8) * d8) / ((((d8 - d7) * d9) + d7) * ((d9 * (d8 - d7)) + d7));
        }
        double d10 = this.f12641l;
        return (((d8 - 1.0d) * d10) * (d8 - 1.0d)) / (((((-d10) * (d8 - d7)) - d7) + 1.0d) * ((((-d10) * (d8 - d7)) - d7) + 1.0d));
    }

    private double e(double d7) {
        double d8 = this.f12642m;
        return d7 < d8 ? (d8 * d7) / (d7 + (this.f12641l * (d8 - d7))) : ((1.0d - d8) * (d7 - 1.0d)) / ((1.0d - d7) - (this.f12641l * (d8 - d7)));
    }

    @Override // androidx.constraintlayout.core.motion.utils.C1587d
    public double a(double d7) {
        return e(d7);
    }

    @Override // androidx.constraintlayout.core.motion.utils.C1587d
    public double b(double d7) {
        return d(d7);
    }
}
