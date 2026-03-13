package com.scichart.drawing.utility;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.scichart.drawing.common.AbstractC6860b;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    public static Bitmap a(Bitmap bitmap, RectF rectF) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        return Bitmap.createBitmap(bitmap, (int) (rectF.left * width), (int) (rectF.top * height), (int) (width * rectF.width()), (int) (height * rectF.height()));
    }

    public static Bitmap b(AbstractC6860b abstractC6860b, int i7, int i8) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        abstractC6860b.d(paint, 0, 0, i7, i8);
        new Canvas(bitmapCreateBitmap).drawRect(0.0f, 0.0f, i7, i8, paint);
        return bitmapCreateBitmap;
    }
}
