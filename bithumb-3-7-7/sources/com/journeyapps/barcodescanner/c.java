package com.journeyapps.barcodescanner;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f106231d = 4.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f106232e = 10.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.google.zxing.n f106233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected p f106234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f106235c = 2;

    public c(com.google.zxing.n nVar, p pVar) {
        this.f106233a = nVar;
        this.f106234b = pVar;
    }

    private static void a(Canvas canvas, Paint paint, com.google.zxing.p pVar, com.google.zxing.p pVar2, int i7) {
        if (pVar == null || pVar2 == null) {
            return;
        }
        float f7 = i7;
        canvas.drawLine(pVar.c() / f7, pVar.d() / f7, pVar2.c() / f7, pVar2.d() / f7, paint);
    }

    public com.google.zxing.a b() {
        return this.f106233a.b();
    }

    public Bitmap c() {
        return this.f106234b.c(2);
    }

    public int d() {
        return 2;
    }

    public Bitmap e(int i7) {
        Bitmap bitmapC = c();
        com.google.zxing.p[] pVarArrF = this.f106233a.f();
        if (pVarArrF == null || pVarArrF.length <= 0 || bitmapC == null) {
            return bitmapC;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapC.getWidth(), bitmapC.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapC, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        paint.setColor(i7);
        if (pVarArrF.length == 2) {
            paint.setStrokeWidth(4.0f);
            a(canvas, paint, pVarArrF[0], pVarArrF[1], 2);
        } else if (pVarArrF.length == 4 && (this.f106233a.b() == com.google.zxing.a.UPC_A || this.f106233a.b() == com.google.zxing.a.EAN_13)) {
            a(canvas, paint, pVarArrF[0], pVarArrF[1], 2);
            a(canvas, paint, pVarArrF[2], pVarArrF[3], 2);
        } else {
            paint.setStrokeWidth(f106232e);
            for (com.google.zxing.p pVar : pVarArrF) {
                if (pVar != null) {
                    canvas.drawPoint(pVar.c() / 2.0f, pVar.d() / 2.0f, paint);
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public byte[] f() {
        return this.f106233a.d();
    }

    public com.google.zxing.n g() {
        return this.f106233a;
    }

    public Map<com.google.zxing.o, Object> h() {
        return this.f106233a.e();
    }

    public com.google.zxing.p[] i() {
        return this.f106233a.f();
    }

    public String j() {
        return this.f106233a.g();
    }

    public long k() {
        return this.f106233a.h();
    }

    public String toString() {
        return this.f106233a.g();
    }
}
