package com.scichart.charting.utility;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f124050a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f124051b = new PointF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PointF f124052c = new PointF();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f124053d = new PointF();

    private static float d(float f7, float f8, float f9, float f10, float f11) {
        float f12 = 1.0f - f7;
        float f13 = f12 * f12;
        float f14 = f7 * f7;
        return (f8 * f13 * f12) + (f9 * f13 * f7 * 3.0f) + (f10 * f12 * f14 * 3.0f) + (f11 * f14 * f7);
    }

    public final float a() {
        PointF pointF = this.f124050a;
        float f7 = pointF.x;
        PointF pointF2 = this.f124051b;
        float f8 = pointF2.x;
        PointF pointF3 = this.f124052c;
        float f9 = pointF3.x;
        PointF pointF4 = this.f124053d;
        float f10 = pointF4.x;
        float f11 = pointF.y;
        float f12 = pointF2.y;
        float f13 = pointF3.y;
        float f14 = pointF4.y;
        float fAbs = 1.0f / Math.abs(f10 - f7);
        PointF pointF5 = this.f124050a;
        float f15 = pointF5.x;
        float f16 = pointF5.y;
        float f17 = 0.0f;
        float fE = 0.0f;
        for (float f18 = 1.0f; f17 < f18; f18 = 1.0f) {
            float fD = d(f17, f7, f8, f9, f10);
            float fD2 = d(f17, f11, f12, f13, f14);
            fE += com.scichart.drawing.utility.e.e(f15, f16, fD, fD2);
            f17 += fAbs;
            f16 = fD2;
            f15 = fD;
        }
        return fE + com.scichart.drawing.utility.e.e(f15, f16, f10, f14);
    }

    public final void b(float f7, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        PointF pointF5 = this.f124050a;
        float f8 = pointF5.x;
        float f9 = pointF5.y;
        PointF pointF6 = this.f124051b;
        float f10 = pointF6.x;
        float f11 = pointF6.y;
        PointF pointF7 = this.f124052c;
        float f12 = pointF7.x;
        float f13 = pointF7.y;
        PointF pointF8 = this.f124053d;
        float f14 = pointF8.x;
        float f15 = ((f10 - f8) * f7) + f8;
        float f16 = ((f11 - f9) * f7) + f9;
        float f17 = ((f12 - f10) * f7) + f10;
        float f18 = ((f13 - f11) * f7) + f11;
        float f19 = ((pointF8.y - f13) * f7) + f13;
        float f20 = ((f17 - f15) * f7) + f15;
        float f21 = ((f18 - f16) * f7) + f16;
        pointF.set(f8, f9);
        pointF2.set(f15, f16);
        pointF3.set(f20, f21);
        pointF4.set(((((((((f14 - f12) * f7) + f12) - f17) * f7) + f17) - f20) * f7) + f20, (((((f19 - f18) * f7) + f18) - f21) * f7) + f21);
    }

    public final float c(float f7) {
        float f8 = this.f124050a.x;
        float f9 = this.f124051b.x;
        float f10 = this.f124052c.x;
        float f11 = this.f124053d.x;
        float f12 = 0.0f;
        float f13 = 0.5f;
        float f14 = 1.0f;
        while (f12 < f14) {
            float fD = d(f13, f8, f9, f10, f11);
            if (Math.abs(fD - f7) < 1.0f) {
                break;
            }
            if (fD < f7) {
                f12 = f13;
            } else {
                f14 = f13;
            }
            f13 = (f12 + f14) / 2.0f;
        }
        return d(f13, this.f124050a.y, this.f124051b.y, this.f124052c.y, this.f124053d.y);
    }
}
