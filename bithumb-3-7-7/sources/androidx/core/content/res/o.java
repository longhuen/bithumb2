package androidx.core.content.res;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
final class o {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final o f18191k = k(b.f18143c, (float) ((((double) b.h(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f18192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f18194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f18195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f18196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f18197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f18198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f18199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f18200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f18201j;

    private o(float f7, float f8, float f9, float f10, float f11, float f12, float[] fArr, float f13, float f14, float f15) {
        this.f18197f = f7;
        this.f18192a = f8;
        this.f18193b = f9;
        this.f18194c = f10;
        this.f18195d = f11;
        this.f18196e = f12;
        this.f18198g = fArr;
        this.f18199h = f13;
        this.f18200i = f14;
        this.f18201j = f15;
    }

    @NonNull
    static o k(@NonNull float[] fArr, float f7, float f8, float f9, boolean z7) {
        float[][] fArr2 = b.f18141a;
        float f10 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f11 = fArr3[0] * f10;
        float f12 = fArr[1];
        float f13 = f11 + (fArr3[1] * f12);
        float f14 = fArr[2];
        float f15 = f13 + (fArr3[2] * f14);
        float[] fArr4 = fArr2[1];
        float f16 = (fArr4[0] * f10) + (fArr4[1] * f12) + (fArr4[2] * f14);
        float[] fArr5 = fArr2[2];
        float f17 = (f10 * fArr5[0]) + (f12 * fArr5[1]) + (f14 * fArr5[2]);
        float f18 = (f9 / 10.0f) + 0.8f;
        float fD = ((double) f18) >= 0.9d ? b.d(0.59f, 0.69f, (f18 - 0.9f) * 10.0f) : b.d(0.525f, 0.59f, (f18 - 0.8f) * 10.0f);
        float fExp = z7 ? 1.0f : (1.0f - (((float) Math.exp(((-f7) - 42.0f) / 92.0f)) * 0.2777778f)) * f18;
        double d7 = fExp;
        if (d7 > 1.0d) {
            fExp = 1.0f;
        } else if (d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            fExp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f15) * fExp) + 1.0f) - fExp, (((100.0f / f16) * fExp) + 1.0f) - fExp, (((100.0f / f17) * fExp) + 1.0f) - fExp};
        float f19 = 1.0f / ((5.0f * f7) + 1.0f);
        float f20 = f19 * f19 * f19 * f19;
        float f21 = 1.0f - f20;
        float fCbrt = (f20 * f7) + (0.1f * f21 * f21 * ((float) Math.cbrt(((double) f7) * 5.0d)));
        float fH = b.h(f8) / fArr[1];
        double d8 = fH;
        float fSqrt = ((float) Math.sqrt(d8)) + 1.48f;
        float fPow = 0.725f / ((float) Math.pow(d8, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * fCbrt) * f15)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * fCbrt) * f16)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * fCbrt) * f17)) / 100.0d, 0.42d)};
        float f22 = fArr7[0];
        float f23 = (f22 * 400.0f) / (f22 + 27.13f);
        float f24 = fArr7[1];
        float f25 = (f24 * 400.0f) / (f24 + 27.13f);
        float f26 = fArr7[2];
        float[] fArr8 = {f23, f25, (400.0f * f26) / (f26 + 27.13f)};
        return new o(fH, ((fArr8[0] * 2.0f) + fArr8[1] + (fArr8[2] * 0.05f)) * fPow, fPow, fPow, fD, f18, fArr6, fCbrt, (float) Math.pow(fCbrt, 0.25d), fSqrt);
    }

    float a() {
        return this.f18192a;
    }

    float b() {
        return this.f18195d;
    }

    float c() {
        return this.f18199h;
    }

    float d() {
        return this.f18200i;
    }

    float e() {
        return this.f18197f;
    }

    float f() {
        return this.f18193b;
    }

    float g() {
        return this.f18196e;
    }

    float h() {
        return this.f18194c;
    }

    @NonNull
    float[] i() {
        return this.f18198g;
    }

    float j() {
        return this.f18201j;
    }
}
