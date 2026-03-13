package com.google.zxing.common;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f103816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f103817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f103818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f103819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f103820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f103821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f103822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f103823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f103824i;

    private k(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f103816a = f7;
        this.f103817b = f10;
        this.f103818c = f13;
        this.f103819d = f8;
        this.f103820e = f11;
        this.f103821f = f14;
        this.f103822g = f9;
        this.f103823h = f12;
        this.f103824i = f15;
    }

    public static k b(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21, float f22) {
        return d(f15, f16, f17, f18, f19, f20, f21, f22).e(c(f7, f8, f9, f10, f11, f12, f13, f14));
    }

    public static k c(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        return d(f7, f8, f9, f10, f11, f12, f13, f14).a();
    }

    public static k d(float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
        float f15 = ((f7 - f9) + f11) - f13;
        float f16 = ((f8 - f10) + f12) - f14;
        if (f15 == 0.0f && f16 == 0.0f) {
            return new k(f9 - f7, f11 - f9, f7, f10 - f8, f12 - f10, f8, 0.0f, 0.0f, 1.0f);
        }
        float f17 = f9 - f11;
        float f18 = f13 - f11;
        float f19 = f10 - f12;
        float f20 = f14 - f12;
        float f21 = (f17 * f20) - (f18 * f19);
        float f22 = ((f20 * f15) - (f18 * f16)) / f21;
        float f23 = ((f17 * f16) - (f15 * f19)) / f21;
        return new k((f22 * f9) + (f9 - f7), (f23 * f13) + (f13 - f7), f7, (f10 - f8) + (f22 * f10), (f14 - f8) + (f23 * f14), f8, f22, f23, 1.0f);
    }

    k a() {
        float f7 = this.f103820e;
        float f8 = this.f103824i;
        float f9 = this.f103821f;
        float f10 = this.f103823h;
        float f11 = (f7 * f8) - (f9 * f10);
        float f12 = this.f103822g;
        float f13 = this.f103819d;
        float f14 = (f9 * f12) - (f13 * f8);
        float f15 = (f13 * f10) - (f7 * f12);
        float f16 = this.f103818c;
        float f17 = this.f103817b;
        float f18 = (f16 * f10) - (f17 * f8);
        float f19 = this.f103816a;
        return new k(f11, f14, f15, f18, (f8 * f19) - (f16 * f12), (f12 * f17) - (f10 * f19), (f17 * f9) - (f16 * f7), (f16 * f13) - (f9 * f19), (f19 * f7) - (f17 * f13));
    }

    k e(k kVar) {
        float f7 = this.f103816a;
        float f8 = kVar.f103816a;
        float f9 = this.f103819d;
        float f10 = kVar.f103817b;
        float f11 = this.f103822g;
        float f12 = kVar.f103818c;
        float f13 = (f7 * f8) + (f9 * f10) + (f11 * f12);
        float f14 = kVar.f103819d;
        float f15 = kVar.f103820e;
        float f16 = kVar.f103821f;
        float f17 = (f7 * f14) + (f9 * f15) + (f11 * f16);
        float f18 = kVar.f103822g;
        float f19 = kVar.f103823h;
        float f20 = kVar.f103824i;
        float f21 = (f7 * f18) + (f9 * f19) + (f11 * f20);
        float f22 = this.f103817b;
        float f23 = this.f103820e;
        float f24 = this.f103823h;
        float f25 = (f22 * f8) + (f23 * f10) + (f24 * f12);
        float f26 = (f22 * f14) + (f23 * f15) + (f24 * f16);
        float f27 = (f24 * f20) + (f22 * f18) + (f23 * f19);
        float f28 = this.f103818c;
        float f29 = this.f103821f;
        float f30 = (f8 * f28) + (f10 * f29);
        float f31 = this.f103824i;
        return new k(f13, f17, f21, f25, f26, f27, (f12 * f31) + f30, (f14 * f28) + (f15 * f29) + (f16 * f31), (f28 * f18) + (f29 * f19) + (f31 * f20));
    }

    public void f(float[] fArr) {
        int length = fArr.length;
        float f7 = this.f103816a;
        float f8 = this.f103817b;
        float f9 = this.f103818c;
        float f10 = this.f103819d;
        float f11 = this.f103820e;
        float f12 = this.f103821f;
        float f13 = this.f103822g;
        float f14 = this.f103823h;
        float f15 = this.f103824i;
        for (int i7 = 0; i7 < length; i7 += 2) {
            float f16 = fArr[i7];
            int i8 = i7 + 1;
            float f17 = fArr[i8];
            float f18 = (f9 * f16) + (f12 * f17) + f15;
            fArr[i7] = (((f7 * f16) + (f10 * f17)) + f13) / f18;
            fArr[i8] = (((f16 * f8) + (f17 * f11)) + f14) / f18;
        }
    }

    public void g(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        for (int i7 = 0; i7 < length; i7++) {
            float f7 = fArr[i7];
            float f8 = fArr2[i7];
            float f9 = (this.f103818c * f7) + (this.f103821f * f8) + this.f103824i;
            fArr[i7] = (((this.f103816a * f7) + (this.f103819d * f8)) + this.f103822g) / f9;
            fArr2[i7] = (((this.f103817b * f7) + (this.f103820e * f8)) + this.f103823h) / f9;
        }
    }
}
