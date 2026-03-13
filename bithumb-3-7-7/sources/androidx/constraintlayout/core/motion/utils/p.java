package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class p implements r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final double f12658l = Double.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f12661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f12662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double f12663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f12664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f12665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f12666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f12667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f12668j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    double f12659a = 0.5d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f12660b = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f12669k = 0;

    private void e(double d7) {
        double d8 = this.f12661c;
        double d9 = this.f12659a;
        int iSqrt = (int) ((9.0d / ((Math.sqrt(d8 / ((double) this.f12667i)) * d7) * 4.0d)) + 1.0d);
        double d10 = d7 / ((double) iSqrt);
        int i7 = 0;
        while (i7 < iSqrt) {
            float f7 = this.f12665g;
            double d11 = this.f12662d;
            float f8 = this.f12666h;
            double d12 = d8;
            double d13 = ((-d8) * (((double) f7) - d11)) - (((double) f8) * d9);
            float f9 = this.f12667i;
            double d14 = d9;
            double d15 = ((double) f8) + (((d13 / ((double) f9)) * d10) / 2.0d);
            double d16 = ((((-((((double) f7) + ((d10 * d15) / 2.0d)) - d11)) * d12) - (d15 * d14)) / ((double) f9)) * d10;
            float f10 = (float) (((double) f8) + d16);
            this.f12666h = f10;
            float f11 = (float) (((double) f7) + ((((double) f8) + (d16 / 2.0d)) * d10));
            this.f12665g = f11;
            int i8 = this.f12669k;
            if (i8 > 0) {
                if (f11 < 0.0f && (i8 & 1) == 1) {
                    this.f12665g = -f11;
                    this.f12666h = -f10;
                }
                float f12 = this.f12665g;
                if (f12 > 1.0f && (i8 & 2) == 2) {
                    this.f12665g = 2.0f - f12;
                    this.f12666h = -this.f12666h;
                }
            }
            i7++;
            d8 = d12;
            d9 = d14;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float a() {
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float b(float f7) {
        return this.f12666h;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public String c(String str, float f7) {
        return null;
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public boolean d() {
        double d7 = ((double) this.f12665g) - this.f12662d;
        double d8 = this.f12661c;
        double d9 = this.f12666h;
        return Math.sqrt((((d9 * d9) * ((double) this.f12667i)) + ((d8 * d7) * d7)) / d8) <= ((double) this.f12668j);
    }

    public float f() {
        double d7 = this.f12661c;
        return ((float) (((-d7) * (((double) this.f12665g) - this.f12662d)) - (this.f12659a * ((double) this.f12666h)))) / this.f12667i;
    }

    void g(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName() + "() ";
        System.out.println(str2 + str);
    }

    @Override // androidx.constraintlayout.core.motion.utils.r
    public float getInterpolation(float f7) {
        e(f7 - this.f12664f);
        this.f12664f = f7;
        return this.f12665g;
    }

    public void h(float f7, float f8, float f9, float f10, float f11, float f12, float f13, int i7) {
        this.f12662d = f8;
        this.f12659a = f12;
        this.f12660b = false;
        this.f12665g = f7;
        this.f12663e = f9;
        this.f12661c = f11;
        this.f12667i = f10;
        this.f12668j = f13;
        this.f12669k = i7;
        this.f12664f = 0.0f;
    }
}
