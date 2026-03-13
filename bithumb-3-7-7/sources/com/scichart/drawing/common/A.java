package com.scichart.drawing.common;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class A extends AbstractC6860b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f125774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f125775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f125776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f125777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f125778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f125779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f125780g;

    public A(float f7, float f8, float f9, float f10, int[] iArr, float[] fArr) {
        this.f125780g = new Matrix();
        this.f125774a = f7;
        this.f125775b = f8;
        this.f125776c = f9;
        this.f125777d = f10;
        this.f125778e = iArr;
        this.f125779f = fArr;
    }

    @Override // com.scichart.drawing.common.H
    public boolean a() {
        return true;
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public int b() {
        return this.f125778e[0];
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public void c(Paint paint, float f7, int i7, int i8, int i9, int i10) {
        float f8 = i7;
        float f9 = i9;
        float f10 = f8 + (this.f125774a * f9);
        float f11 = i8;
        float f12 = i10;
        float f13 = f11 + (this.f125775b * f12);
        float f14 = f9 * this.f125776c;
        float f15 = f12 * this.f125777d;
        RadialGradient radialGradient = new RadialGradient(f10, f13, f14, this.f125778e, this.f125779f, Shader.TileMode.CLAMP);
        this.f125780g.setScale(1.0f, f15 / f14, f8 + (f9 / 2.0f), f11 + (f12 / 2.0f));
        radialGradient.setLocalMatrix(this.f125780g);
        paint.setShader(radialGradient);
        paint.setAlpha(com.scichart.drawing.utility.d.f(f7));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        A a7 = (A) obj;
        return Float.compare(a7.f125774a, this.f125774a) == 0 && Float.compare(a7.f125775b, this.f125775b) == 0 && Float.compare(a7.f125776c, this.f125776c) == 0 && Float.compare(a7.f125777d, this.f125777d) == 0 && Arrays.equals(this.f125778e, a7.f125778e) && Arrays.equals(this.f125779f, a7.f125779f);
    }

    public int hashCode() {
        float f7 = this.f125774a;
        int iFloatToIntBits = (f7 != 0.0f ? Float.floatToIntBits(f7) : 0) * 31;
        float f8 = this.f125775b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
        float f9 = this.f125776c;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
        float f10 = this.f125777d;
        return ((((iFloatToIntBits3 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + Arrays.hashCode(this.f125778e)) * 31) + Arrays.hashCode(this.f125779f);
    }

    public A(float f7, float f8, float f9, float f10, int i7, int i8) {
        this(f7, f8, f9, f10, new int[]{i7, i8}, new float[]{0.0f, 1.0f});
    }
}
