package com.scichart.drawing.opengl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.scichart.drawing.common.AbstractC6860b;

/* JADX INFO: loaded from: classes5.dex */
class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f125927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Canvas f125928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f125929c = new Paint();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f125930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f125931e;

    public b0(int i7, int i8) {
        this.f125930d = i7;
        this.f125931e = i8;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i8, Bitmap.Config.ARGB_8888);
        this.f125927a = bitmapCreateBitmap;
        this.f125928b = new Canvas(bitmapCreateBitmap);
    }

    public Bitmap a() {
        return this.f125927a;
    }

    public b0 b(AbstractC6860b abstractC6860b) {
        abstractC6860b.d(this.f125929c, 0, 0, this.f125930d, this.f125931e);
        this.f125928b.drawRect(0.0f, 0.0f, this.f125930d, this.f125931e, this.f125929c);
        return this;
    }
}
