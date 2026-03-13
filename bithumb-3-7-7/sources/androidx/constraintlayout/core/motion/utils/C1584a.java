package androidx.constraintlayout.core.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1584a extends AbstractC1585b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f12489g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f12490h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f12491i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f12492j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f12493k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f12494l = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f12495m = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final double[] f12496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    C0091a[] f12497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f12498f = true;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.motion.utils.a$a, reason: collision with other inner class name */
    private static class C0091a {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final String f12499s = "Arc";

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static double[] f12500t = new double[91];

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final double f12501u = 0.001d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        double[] f12502a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        double f12503b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        double f12504c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        double f12505d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        double f12506e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        double f12507f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        double f12508g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        double f12509h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        double f12510i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        double f12511j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        double f12512k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        double f12513l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        double f12514m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        double f12515n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        double f12516o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        double f12517p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        boolean f12518q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        boolean f12519r;

        C0091a(int i7, double d7, double d8, double d9, double d10, double d11, double d12) {
            this.f12519r = false;
            this.f12518q = i7 == 1;
            this.f12504c = d7;
            this.f12505d = d8;
            this.f12510i = 1.0d / (d8 - d7);
            if (3 == i7) {
                this.f12519r = true;
            }
            double d13 = d11 - d9;
            double d14 = d12 - d10;
            if (!this.f12519r && Math.abs(d13) >= f12501u && Math.abs(d14) >= f12501u) {
                this.f12502a = new double[101];
                boolean z7 = this.f12518q;
                this.f12511j = d13 * ((double) (z7 ? -1 : 1));
                this.f12512k = d14 * ((double) (z7 ? 1 : -1));
                this.f12513l = z7 ? d11 : d9;
                this.f12514m = z7 ? d10 : d12;
                a(d9, d10, d11, d12);
                this.f12515n = this.f12503b * this.f12510i;
                return;
            }
            this.f12519r = true;
            this.f12506e = d9;
            this.f12507f = d11;
            this.f12508g = d10;
            this.f12509h = d12;
            double dHypot = Math.hypot(d14, d13);
            this.f12503b = dHypot;
            this.f12515n = dHypot * this.f12510i;
            double d15 = this.f12505d;
            double d16 = this.f12504c;
            this.f12513l = d13 / (d15 - d16);
            this.f12514m = d14 / (d15 - d16);
        }

        private void a(double d7, double d8, double d9, double d10) {
            double dHypot;
            double d11 = d9 - d7;
            double d12 = d8 - d10;
            int i7 = 0;
            double d13 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double d14 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double d15 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            while (true) {
                if (i7 >= f12500t.length) {
                    break;
                }
                double d16 = d13;
                double radians = Math.toRadians((((double) i7) * 90.0d) / ((double) (r15.length - 1)));
                double dSin = Math.sin(radians) * d11;
                double dCos = Math.cos(radians) * d12;
                if (i7 > 0) {
                    dHypot = Math.hypot(dSin - d14, dCos - d15) + d16;
                    f12500t[i7] = dHypot;
                } else {
                    dHypot = d16;
                }
                i7++;
                d15 = dCos;
                d13 = dHypot;
                d14 = dSin;
            }
            double d17 = d13;
            this.f12503b = d17;
            int i8 = 0;
            while (true) {
                double[] dArr = f12500t;
                if (i8 >= dArr.length) {
                    break;
                }
                dArr[i8] = dArr[i8] / d17;
                i8++;
            }
            int i9 = 0;
            while (true) {
                if (i9 >= this.f12502a.length) {
                    return;
                }
                double length = ((double) i9) / ((double) (r1.length - 1));
                int iBinarySearch = Arrays.binarySearch(f12500t, length);
                if (iBinarySearch >= 0) {
                    this.f12502a[i9] = ((double) iBinarySearch) / ((double) (f12500t.length - 1));
                } else if (iBinarySearch == -1) {
                    this.f12502a[i9] = 0.0d;
                } else {
                    int i10 = -iBinarySearch;
                    int i11 = i10 - 2;
                    double[] dArr2 = f12500t;
                    double d18 = dArr2[i11];
                    this.f12502a[i9] = (((double) i11) + ((length - d18) / (dArr2[i10 - 1] - d18))) / ((double) (dArr2.length - 1));
                }
                i9++;
            }
        }

        double b() {
            double d7 = this.f12511j * this.f12517p;
            double dHypot = this.f12515n / Math.hypot(d7, (-this.f12512k) * this.f12516o);
            if (this.f12518q) {
                d7 = -d7;
            }
            return d7 * dHypot;
        }

        double c() {
            double d7 = this.f12511j * this.f12517p;
            double d8 = (-this.f12512k) * this.f12516o;
            double dHypot = this.f12515n / Math.hypot(d7, d8);
            return this.f12518q ? (-d8) * dHypot : d8 * dHypot;
        }

        public double d(double d7) {
            return this.f12513l;
        }

        public double e(double d7) {
            return this.f12514m;
        }

        public double f(double d7) {
            double d8 = (d7 - this.f12504c) * this.f12510i;
            double d9 = this.f12506e;
            return d9 + (d8 * (this.f12507f - d9));
        }

        public double g(double d7) {
            double d8 = (d7 - this.f12504c) * this.f12510i;
            double d9 = this.f12508g;
            return d9 + (d8 * (this.f12509h - d9));
        }

        double h() {
            return this.f12513l + (this.f12511j * this.f12516o);
        }

        double i() {
            return this.f12514m + (this.f12512k * this.f12517p);
        }

        double j(double d7) {
            if (d7 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            if (d7 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f12502a;
            double length = d7 * ((double) (dArr.length - 1));
            int i7 = (int) length;
            double d8 = length - ((double) i7);
            double d9 = dArr[i7];
            return d9 + (d8 * (dArr[i7 + 1] - d9));
        }

        void k(double d7) {
            double dJ = j((this.f12518q ? this.f12505d - d7 : d7 - this.f12504c) * this.f12510i) * 1.5707963267948966d;
            this.f12516o = Math.sin(dJ);
            this.f12517p = Math.cos(dJ);
        }
    }

    public C1584a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f12496d = dArr;
        this.f12497e = new C0091a[dArr.length - 1];
        int i7 = 0;
        int i8 = 1;
        int i9 = 1;
        while (true) {
            C0091a[] c0091aArr = this.f12497e;
            if (i7 >= c0091aArr.length) {
                return;
            }
            int i10 = iArr[i7];
            if (i10 == 0) {
                i9 = 3;
            } else if (i10 == 1) {
                i8 = 1;
                i9 = 1;
            } else if (i10 == 2) {
                i8 = 2;
                i9 = 2;
            } else if (i10 == 3) {
                i8 = i8 == 1 ? 2 : 1;
                i9 = i8;
            }
            double d7 = dArr[i7];
            int i11 = i7 + 1;
            double d8 = dArr[i11];
            double[] dArr3 = dArr2[i7];
            double d9 = dArr3[0];
            double d10 = dArr3[1];
            double[] dArr4 = dArr2[i11];
            c0091aArr[i7] = new C0091a(i9, d7, d8, d9, d10, dArr4[0], dArr4[1]);
            i7 = i11;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double c(double d7, int i7) {
        double dG;
        double dE;
        double dI;
        double dC;
        double dG2;
        double dE2;
        int i8 = 0;
        if (this.f12498f) {
            C0091a[] c0091aArr = this.f12497e;
            C0091a c0091a = c0091aArr[0];
            double d8 = c0091a.f12504c;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (c0091a.f12519r) {
                    if (i7 == 0) {
                        dG2 = c0091a.f(d8);
                        dE2 = this.f12497e[0].d(d8);
                    } else {
                        dG2 = c0091a.g(d8);
                        dE2 = this.f12497e[0].e(d8);
                    }
                    return dG2 + (d9 * dE2);
                }
                c0091a.k(d8);
                if (i7 == 0) {
                    dI = this.f12497e[0].h();
                    dC = this.f12497e[0].b();
                } else {
                    dI = this.f12497e[0].i();
                    dC = this.f12497e[0].c();
                }
                return dI + (d9 * dC);
            }
            if (d7 > c0091aArr[c0091aArr.length - 1].f12505d) {
                double d10 = c0091aArr[c0091aArr.length - 1].f12505d;
                double d11 = d7 - d10;
                int length = c0091aArr.length - 1;
                if (i7 == 0) {
                    dG = c0091aArr[length].f(d10);
                    dE = this.f12497e[length].d(d10);
                } else {
                    dG = c0091aArr[length].g(d10);
                    dE = this.f12497e[length].e(d10);
                }
                return dG + (d11 * dE);
            }
        } else {
            C0091a[] c0091aArr2 = this.f12497e;
            double d12 = c0091aArr2[0].f12504c;
            if (d7 < d12) {
                d7 = d12;
            } else if (d7 > c0091aArr2[c0091aArr2.length - 1].f12505d) {
                d7 = c0091aArr2[c0091aArr2.length - 1].f12505d;
            }
        }
        while (true) {
            C0091a[] c0091aArr3 = this.f12497e;
            if (i8 >= c0091aArr3.length) {
                return Double.NaN;
            }
            C0091a c0091a2 = c0091aArr3[i8];
            if (d7 <= c0091a2.f12505d) {
                if (c0091a2.f12519r) {
                    return i7 == 0 ? c0091a2.f(d7) : c0091a2.g(d7);
                }
                c0091a2.k(d7);
                return i7 == 0 ? this.f12497e[i8].h() : this.f12497e[i8].i();
            }
            i8++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void d(double d7, double[] dArr) {
        if (this.f12498f) {
            C0091a[] c0091aArr = this.f12497e;
            C0091a c0091a = c0091aArr[0];
            double d8 = c0091a.f12504c;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (c0091a.f12519r) {
                    dArr[0] = c0091a.f(d8) + (this.f12497e[0].d(d8) * d9);
                    dArr[1] = this.f12497e[0].g(d8) + (d9 * this.f12497e[0].e(d8));
                    return;
                } else {
                    c0091a.k(d8);
                    dArr[0] = this.f12497e[0].h() + (this.f12497e[0].b() * d9);
                    dArr[1] = this.f12497e[0].i() + (d9 * this.f12497e[0].c());
                    return;
                }
            }
            if (d7 > c0091aArr[c0091aArr.length - 1].f12505d) {
                double d10 = c0091aArr[c0091aArr.length - 1].f12505d;
                double d11 = d7 - d10;
                int length = c0091aArr.length - 1;
                C0091a c0091a2 = c0091aArr[length];
                if (c0091a2.f12519r) {
                    dArr[0] = c0091a2.f(d10) + (this.f12497e[length].d(d10) * d11);
                    dArr[1] = this.f12497e[length].g(d10) + (d11 * this.f12497e[length].e(d10));
                    return;
                } else {
                    c0091a2.k(d7);
                    dArr[0] = this.f12497e[length].h() + (this.f12497e[length].b() * d11);
                    dArr[1] = this.f12497e[length].i() + (d11 * this.f12497e[length].c());
                    return;
                }
            }
        } else {
            C0091a[] c0091aArr2 = this.f12497e;
            double d12 = c0091aArr2[0].f12504c;
            if (d7 < d12) {
                d7 = d12;
            }
            if (d7 > c0091aArr2[c0091aArr2.length - 1].f12505d) {
                d7 = c0091aArr2[c0091aArr2.length - 1].f12505d;
            }
        }
        int i7 = 0;
        while (true) {
            C0091a[] c0091aArr3 = this.f12497e;
            if (i7 >= c0091aArr3.length) {
                return;
            }
            C0091a c0091a3 = c0091aArr3[i7];
            if (d7 <= c0091a3.f12505d) {
                if (c0091a3.f12519r) {
                    dArr[0] = c0091a3.f(d7);
                    dArr[1] = this.f12497e[i7].g(d7);
                    return;
                } else {
                    c0091a3.k(d7);
                    dArr[0] = this.f12497e[i7].h();
                    dArr[1] = this.f12497e[i7].i();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void e(double d7, float[] fArr) {
        if (this.f12498f) {
            C0091a[] c0091aArr = this.f12497e;
            C0091a c0091a = c0091aArr[0];
            double d8 = c0091a.f12504c;
            if (d7 < d8) {
                double d9 = d7 - d8;
                if (c0091a.f12519r) {
                    fArr[0] = (float) (c0091a.f(d8) + (this.f12497e[0].d(d8) * d9));
                    fArr[1] = (float) (this.f12497e[0].g(d8) + (d9 * this.f12497e[0].e(d8)));
                    return;
                } else {
                    c0091a.k(d8);
                    fArr[0] = (float) (this.f12497e[0].h() + (this.f12497e[0].b() * d9));
                    fArr[1] = (float) (this.f12497e[0].i() + (d9 * this.f12497e[0].c()));
                    return;
                }
            }
            if (d7 > c0091aArr[c0091aArr.length - 1].f12505d) {
                double d10 = c0091aArr[c0091aArr.length - 1].f12505d;
                double d11 = d7 - d10;
                int length = c0091aArr.length - 1;
                C0091a c0091a2 = c0091aArr[length];
                if (c0091a2.f12519r) {
                    fArr[0] = (float) (c0091a2.f(d10) + (this.f12497e[length].d(d10) * d11));
                    fArr[1] = (float) (this.f12497e[length].g(d10) + (d11 * this.f12497e[length].e(d10)));
                    return;
                } else {
                    c0091a2.k(d7);
                    fArr[0] = (float) this.f12497e[length].h();
                    fArr[1] = (float) this.f12497e[length].i();
                    return;
                }
            }
        } else {
            C0091a[] c0091aArr2 = this.f12497e;
            double d12 = c0091aArr2[0].f12504c;
            if (d7 < d12) {
                d7 = d12;
            } else if (d7 > c0091aArr2[c0091aArr2.length - 1].f12505d) {
                d7 = c0091aArr2[c0091aArr2.length - 1].f12505d;
            }
        }
        int i7 = 0;
        while (true) {
            C0091a[] c0091aArr3 = this.f12497e;
            if (i7 >= c0091aArr3.length) {
                return;
            }
            C0091a c0091a3 = c0091aArr3[i7];
            if (d7 <= c0091a3.f12505d) {
                if (c0091a3.f12519r) {
                    fArr[0] = (float) c0091a3.f(d7);
                    fArr[1] = (float) this.f12497e[i7].g(d7);
                    return;
                } else {
                    c0091a3.k(d7);
                    fArr[0] = (float) this.f12497e[i7].h();
                    fArr[1] = (float) this.f12497e[i7].i();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double f(double d7, int i7) {
        C0091a[] c0091aArr = this.f12497e;
        int i8 = 0;
        double d8 = c0091aArr[0].f12504c;
        if (d7 < d8) {
            d7 = d8;
        }
        if (d7 > c0091aArr[c0091aArr.length - 1].f12505d) {
            d7 = c0091aArr[c0091aArr.length - 1].f12505d;
        }
        while (true) {
            C0091a[] c0091aArr2 = this.f12497e;
            if (i8 >= c0091aArr2.length) {
                return Double.NaN;
            }
            C0091a c0091a = c0091aArr2[i8];
            if (d7 <= c0091a.f12505d) {
                if (c0091a.f12519r) {
                    return i7 == 0 ? c0091a.d(d7) : c0091a.e(d7);
                }
                c0091a.k(d7);
                return i7 == 0 ? this.f12497e[i8].b() : this.f12497e[i8].c();
            }
            i8++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public void g(double d7, double[] dArr) {
        C0091a[] c0091aArr = this.f12497e;
        double d8 = c0091aArr[0].f12504c;
        if (d7 < d8) {
            d7 = d8;
        } else if (d7 > c0091aArr[c0091aArr.length - 1].f12505d) {
            d7 = c0091aArr[c0091aArr.length - 1].f12505d;
        }
        int i7 = 0;
        while (true) {
            C0091a[] c0091aArr2 = this.f12497e;
            if (i7 >= c0091aArr2.length) {
                return;
            }
            C0091a c0091a = c0091aArr2[i7];
            if (d7 <= c0091a.f12505d) {
                if (c0091a.f12519r) {
                    dArr[0] = c0091a.d(d7);
                    dArr[1] = this.f12497e[i7].e(d7);
                    return;
                } else {
                    c0091a.k(d7);
                    dArr[0] = this.f12497e[i7].b();
                    dArr[1] = this.f12497e[i7].c();
                    return;
                }
            }
            i7++;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.AbstractC1585b
    public double[] h() {
        return this.f12496d;
    }
}
