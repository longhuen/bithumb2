package androidx.appcompat.app;

/* JADX INFO: loaded from: classes.dex */
class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static t f8421d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8422e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8423f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f8424g = 0.017453292f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f8425h = 9.0E-4f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f8426i = -0.10471976f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f8427j = 0.0334196f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f8428k = 3.49066E-4f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f8429l = 5.236E-6f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f8430m = 0.4092797f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f8431n = 946728000000L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f8432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8434c;

    t() {
    }

    static t b() {
        if (f8421d == null) {
            f8421d = new t();
        }
        return f8421d;
    }

    public void a(long j7, double d7, double d8) {
        double d9 = (0.01720197f * ((j7 - f8431n) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(d9) * 0.03341960161924362d) + d9 + (Math.sin(2.0f * r4) * 3.4906598739326E-4d) + (Math.sin(r4 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double dRound = ((double) (Math.round(((double) (r3 - f8425h)) - r7) + f8425h)) + ((-d8) / 360.0d) + (Math.sin(d9) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d10 = 0.01745329238474369d * d7;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d10) * Math.sin(dAsin))) / (Math.cos(d10) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f8434c = 1;
            this.f8432a = -1L;
            this.f8433b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f8434c = 0;
                this.f8432a = -1L;
                this.f8433b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f8432a = Math.round((dRound + dAcos) * 8.64E7d) + f8431n;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + f8431n;
            this.f8433b = jRound;
            if (jRound >= j7 || this.f8432a <= j7) {
                this.f8434c = 1;
            } else {
                this.f8434c = 0;
            }
        }
    }
}
