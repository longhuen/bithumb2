package com.scichart.drawing.common;

import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class v extends AbstractC6860b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f125813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f125814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f125815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f125816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f125817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f125818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Matrix f125819g;

    public v(float f7, float f8, float f9, float f10, int[] iArr, float[] fArr) {
        this.f125819g = new Matrix();
        this.f125813a = f7;
        this.f125815c = f8;
        this.f125814b = f9;
        this.f125816d = f10;
        this.f125817e = iArr;
        this.f125818f = fArr;
    }

    @Override // com.scichart.drawing.common.H
    public boolean a() {
        return true;
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public int b() {
        return this.f125817e[0];
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public void c(Paint paint, float f7, int i7, int i8, int i9, int i10) {
        float f8 = i9;
        float f9 = i10;
        LinearGradient linearGradient = new LinearGradient(f8 * this.f125813a, f9 * this.f125815c, f8 * this.f125814b, f9 * this.f125816d, this.f125817e, this.f125818f, Shader.TileMode.CLAMP);
        this.f125819g.setTranslate(i7, i8);
        linearGradient.setLocalMatrix(this.f125819g);
        paint.setShader(linearGradient);
        paint.setAlpha(com.scichart.drawing.utility.d.f(f7));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        return Float.compare(vVar.f125813a, this.f125813a) == 0 && Float.compare(vVar.f125814b, this.f125814b) == 0 && Float.compare(vVar.f125815c, this.f125815c) == 0 && Float.compare(vVar.f125816d, this.f125816d) == 0 && Arrays.equals(this.f125817e, vVar.f125817e) && Arrays.equals(this.f125818f, vVar.f125818f);
    }

    public int hashCode() {
        float f7 = this.f125813a;
        int iFloatToIntBits = (f7 != 0.0f ? Float.floatToIntBits(f7) : 0) * 31;
        float f8 = this.f125814b;
        int iFloatToIntBits2 = (iFloatToIntBits + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
        float f9 = this.f125815c;
        int iFloatToIntBits3 = (iFloatToIntBits2 + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0)) * 31;
        float f10 = this.f125816d;
        return ((((iFloatToIntBits3 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31) + Arrays.hashCode(this.f125817e)) * 31) + Arrays.hashCode(this.f125818f);
    }

    public v(float f7, float f8, float f9, float f10, int i7, int i8) {
        this(f7, f8, f9, f10, new int[]{i7, i8}, new float[]{0.0f, 1.0f});
    }
}
