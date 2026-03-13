package com.scichart.drawing.common;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public abstract class z extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f125821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f125822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f125823c;

    protected z(boolean z7, float f7, float[] fArr) {
        this.f125821a = z7;
        this.f125822b = f7;
        this.f125823c = fArr;
    }

    @Override // com.scichart.drawing.common.H
    public boolean a() {
        return this.f125822b > 0.0f;
    }

    public abstract int b();

    public final void c(Paint paint) {
        d(paint, 1.0f);
    }

    public final void d(Paint paint, float f7) {
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(com.scichart.drawing.utility.d.b(b(), f7));
        paint.setStrokeWidth(this.f125822b);
        paint.setAntiAlias(this.f125821a);
        paint.setStrokeCap(Paint.Cap.BUTT);
        if (this.f125823c != null) {
            paint.setPathEffect(new DashPathEffect(this.f125823c, 0.0f));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        z zVar = (z) obj;
        return this.f125821a == zVar.f125821a && Float.compare(zVar.f125822b, this.f125822b) == 0 && Arrays.equals(this.f125823c, zVar.f125823c);
    }

    public int hashCode() {
        int i7 = (this.f125821a ? 1 : 0) * 31;
        float f7 = this.f125822b;
        int iFloatToIntBits = (i7 + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31;
        float[] fArr = this.f125823c;
        return iFloatToIntBits + (fArr != null ? Arrays.hashCode(fArr) : 0);
    }
}
