package com.scichart.drawing.common;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes5.dex */
public class I extends AbstractC6860b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f125788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix f125789b = new Matrix();

    public I(Bitmap bitmap) {
        this.f125788a = bitmap;
    }

    @Override // com.scichart.drawing.common.H
    public boolean a() {
        return true;
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public int b() {
        return this.f125788a.getPixel(0, 0);
    }

    @Override // com.scichart.drawing.common.AbstractC6860b
    public void c(Paint paint, float f7, int i7, int i8, int i9, int i10) {
        Bitmap bitmap = this.f125788a;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.f125789b.preTranslate(i7, i8);
        this.f125789b.setScale(i9 / this.f125788a.getWidth(), i10 / this.f125788a.getHeight());
        bitmapShader.setLocalMatrix(this.f125789b);
        paint.setShader(bitmapShader);
        paint.setAlpha(com.scichart.drawing.utility.d.f(f7));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f125788a.equals(((I) obj).f125788a);
    }

    public int hashCode() {
        return this.f125788a.hashCode();
    }
}
