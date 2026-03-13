package com.scichart.charting.visuals.annotations;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: renamed from: com.scichart.charting.visuals.annotations.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6724o implements B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f124433a;

    public C6724o(int i7, float f7, float f8) {
        Paint paint = new Paint();
        this.f124433a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(com.scichart.drawing.utility.d.b(i7, f7));
        paint.setStrokeWidth(f8);
    }

    @Override // com.scichart.charting.visuals.annotations.B
    public void a(Canvas canvas, Path path) {
        canvas.drawPath(path, this.f124433a);
    }
}
