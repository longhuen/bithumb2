package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class s implements r {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f12672p = 1.0E-5f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f12673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f12674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f12675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f12676d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f12677e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12678f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f12679g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f12680h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f12681i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12682j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f12683k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f12685m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f12686n;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f12684l = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f12687o = false;

    private float e(float f7) {
        this.f12687o = false;
        float f8 = this.f12676d;
        if (f7 <= f8) {
            float f9 = this.f12673a;
            return (f9 * f7) + ((((this.f12674b - f9) * f7) * f7) / (f8 * 2.0f));
        }
        int i7 = this.f12682j;
        if (i7 == 1) {
            return this.f12679g;
        }
        float f10 = f7 - f8;
        float f11 = this.f12677e;
        if (f10 < f11) {
            float f12 = this.f12679g;
            float f13 = this.f12674b;
            return f12 + (f13 * f10) + ((((this.f12675c - f13) * f10) * f10) / (f11 * 2.0f));
        }
        if (i7 == 2) {
            return this.f12680h;
        }
        float f14 = f10 - f11;
        float f15 = this.f12678f;
        if (f14 > f15) {
            this.f12687o = true;
            return this.f12681i;
        }
        float f16 = this.f12680h;
        float f17 = this.f12675c;
        return (f16 + (f17 * f14)) - (((f17 * f14) * f14) / (f15 * 2.0f));
    }

    private void g(float f7, float f8, float f9, float f10, float f11) {
        this.f12687o = false;
        if (f7 == 0.0f) {
            f7 = 1.0E-4f;
        }
        this.f12673a = f7;
        float f12 = f7 / f9;
        float f13 = (f12 * f7) / 2.0f;
        if (f7 < 0.0f) {
            float fSqrt = (float) Math.sqrt((f8 - ((((-f7) / f9) * f7) / 2.0f)) * f9);
            if (fSqrt < f10) {
                this.f12683k = "backward accelerate, decelerate";
                this.f12682j = 2;
                this.f12673a = f7;
                this.f12674b = fSqrt;
                this.f12675c = 0.0f;
                float f14 = (fSqrt - f7) / f9;
                this.f12676d = f14;
                this.f12677e = fSqrt / f9;
                this.f12679g = ((f7 + fSqrt) * f14) / 2.0f;
                this.f12680h = f8;
                this.f12681i = f8;
                return;
            }
            this.f12683k = "backward accelerate cruse decelerate";
            this.f12682j = 3;
            this.f12673a = f7;
            this.f12674b = f10;
            this.f12675c = f10;
            float f15 = (f10 - f7) / f9;
            this.f12676d = f15;
            float f16 = f10 / f9;
            this.f12678f = f16;
            float f17 = ((f7 + f10) * f15) / 2.0f;
            float f18 = (f16 * f10) / 2.0f;
            this.f12677e = ((f8 - f17) - f18) / f10;
            this.f12679g = f17;
            this.f12680h = f8 - f18;
            this.f12681i = f8;
            return;
        }
        if (f13 >= f8) {
            this.f12683k = "hard stop";
            this.f12682j = 1;
            this.f12673a = f7;
            this.f12674b = 0.0f;
            this.f12679g = f8;
            this.f12676d = (2.0f * f8) / f7;
            return;
        }
        float f19 = f8 - f13;
        float f20 = f19 / f7;
        if (f20 + f12 < f11) {
            this.f12683k = "cruse decelerate";
            this.f12682j = 2;
            this.f12673a = f7;
            this.f12674b = f7;
            this.f12675c = 0.0f;
            this.f12679g = f19;
            this.f12680h = f8;
            this.f12676d = f20;
            this.f12677e = f12;
            return;
        }
        float fSqrt2 = (float) Math.sqrt((f9 * f8) + ((f7 * f7) / 2.0f));
        float f21 = (fSqrt2 - f7) / f9;
        this.f12676d = f21;
        float f22 = fSqrt2 / f9;
        this.f12677e = f22;
        if (fSqrt2 < f10) {
            this.f12683k = "accelerate decelerate";
            this.f12682j = 2;
            this.f12673a = f7;
            this.f12674b = fSqrt2;
            this.f12675c = 0.0f;
            this.f12676d = f21;
            this.f12677e = f22;
            this.f12679g = ((f7 + fSqrt2) * f21) / 2.0f;
            this.f12680h = f8;
            return;
        }
        this.f12683k = "accelerate cruse decelerate";
        this.f12682j = 3;
        this.f12673a = f7;
        this.f12674b = f10;
        this.f12675c = f10;
        float f23 = (f10 - f7) / f9;
        this.f12676d = f23;
        float f24 = f10 / f9;
        this.f12678f = f24;
        float f25 = ((f7 + f10) * f23) / 2.0f;
        float f26 = (f24 * f10) / 2.0f;
        this.f12677e = ((f8 - f25) - f26) / f10;
        this.f12679g = f25;
        this.f12680h = f8 - f26;
        this.f12681i = f8;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float a() {
        return this.f12684l ? -b(this.f12686n) : b(this.f12686n);
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float b(float f7) {
        float f8 = this.f12676d;
        if (f7 <= f8) {
            float f9 = this.f12673a;
            return f9 + (((this.f12674b - f9) * f7) / f8);
        }
        int i7 = this.f12682j;
        if (i7 == 1) {
            return 0.0f;
        }
        float f10 = f7 - f8;
        float f11 = this.f12677e;
        if (f10 < f11) {
            float f12 = this.f12674b;
            return f12 + (((this.f12675c - f12) * f10) / f11);
        }
        if (i7 == 2) {
            return this.f12680h;
        }
        float f13 = f10 - f11;
        float f14 = this.f12678f;
        if (f13 >= f14) {
            return this.f12681i;
        }
        float f15 = this.f12675c;
        return f15 - ((f13 * f15) / f14);
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public String c(String str, float f7) {
        String str2 = str + " ===== " + this.f12683k + com.scichart.core.utility.r.f125598a;
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(str);
        sb.append(this.f12684l ? "backwards" : "forward ");
        sb.append(" time = ");
        sb.append(f7);
        sb.append("  stages ");
        sb.append(this.f12682j);
        sb.append(com.scichart.core.utility.r.f125598a);
        String str3 = sb.toString() + str + " dur " + this.f12676d + " vel " + this.f12673a + " pos " + this.f12679g + com.scichart.core.utility.r.f125598a;
        if (this.f12682j > 1) {
            str3 = str3 + str + " dur " + this.f12677e + " vel " + this.f12674b + " pos " + this.f12680h + com.scichart.core.utility.r.f125598a;
        }
        if (this.f12682j > 2) {
            str3 = str3 + str + " dur " + this.f12678f + " vel " + this.f12675c + " pos " + this.f12681i + com.scichart.core.utility.r.f125598a;
        }
        float f8 = this.f12676d;
        if (f7 <= f8) {
            return str3 + str + "stage 0\n";
        }
        int i7 = this.f12682j;
        if (i7 == 1) {
            return str3 + str + "end stage 0\n";
        }
        float f9 = f7 - f8;
        float f10 = this.f12677e;
        if (f9 < f10) {
            return str3 + str + " stage 1\n";
        }
        if (i7 == 2) {
            return str3 + str + "end stage 1\n";
        }
        if (f9 - f10 < this.f12678f) {
            return str3 + str + " stage 2\n";
        }
        return str3 + str + " end stage 2\n";
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public boolean d() {
        return a() < f12672p && Math.abs(this.f12681i - this.f12686n) < f12672p;
    }

    public void f(float f7, float f8, float f9, float f10, float f11, float f12) {
        this.f12687o = false;
        this.f12685m = f7;
        boolean z7 = f7 > f8;
        this.f12684l = z7;
        if (z7) {
            g(-f9, f7 - f8, f11, f12, f10);
        } else {
            g(f9, f8 - f7, f11, f12, f10);
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float getInterpolation(float f7) {
        float fE = e(f7);
        this.f12686n = f7;
        return this.f12684l ? this.f12685m - fE : this.f12685m + fE;
    }
}
