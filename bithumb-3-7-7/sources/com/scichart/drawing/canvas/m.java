package com.scichart.drawing.canvas;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import com.scichart.core.framework.AbstractC6828a;
import com.scichart.drawing.common.InterfaceC6867i;
import com.scichart.drawing.common.J;

/* JADX INFO: loaded from: classes5.dex */
final class m extends AbstractC6828a implements InterfaceC6867i, com.scichart.drawing.common.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Bitmap f125763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Rect f125764b;

    public m(int i7, int i8) {
        this.f125763a = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        this.f125764b = new Rect(0, 0, i7, i8);
    }

    @Override // com.scichart.drawing.common.p
    public J Z3() {
        return J.Point;
    }

    @Override // com.scichart.drawing.common.u
    public int getHeight() {
        return this.f125763a.getHeight();
    }

    @Override // com.scichart.drawing.common.u
    public int getWidth() {
        return this.f125763a.getWidth();
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        this.f125763a.recycle();
    }

    public m(Bitmap bitmap, RectF rectF) {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, (int) (rectF.left * width), (int) (rectF.top * height), (int) (width * rectF.width()), (int) (height * rectF.height()));
        this.f125763a = bitmapCreateBitmap;
        this.f125764b = new Rect(0, 0, bitmapCreateBitmap.getWidth(), bitmapCreateBitmap.getHeight());
    }
}
