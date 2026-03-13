package com.scichart.charting.visuals.annotations;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes5.dex */
public class r implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f124435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f124436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f124437c;

    public r(int i7, float f7, int i8, float f8) {
        Paint paint = new Paint();
        this.f124435a = paint;
        Paint paint2 = new Paint();
        this.f124436b = paint2;
        paint.setColor(i7);
        paint.setStrokeWidth(f7);
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint2.setColor(i8);
        paint2.setStyle(Paint.Style.FILL);
        this.f124437c = f8;
    }

    @Override // com.scichart.charting.visuals.annotations.E
    public boolean a(float f7, float f8, float f9, float f10) {
        return com.scichart.drawing.utility.e.e(f9, f10, f7, f8) < this.f124437c;
    }

    @Override // com.scichart.charting.visuals.annotations.E
    public void b(Canvas canvas, float f7, float f8) {
        canvas.drawCircle(f7, f8, this.f124437c, this.f124436b);
        canvas.drawCircle(f7, f8, this.f124437c, this.f124435a);
    }
}
