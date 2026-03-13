package com.scichart.drawing.opengl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.scichart.core.framework.AbstractC6828a;
import com.scichart.core.framework.InterfaceC6832e;
import java.util.Arrays;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C6883l extends AbstractC6828a implements InterfaceC6832e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f125944h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f125945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f125946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Typeface f125947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C f125948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f125949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f125950f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f125951g;

    static {
        StringBuilder sb = new StringBuilder(94);
        for (int i7 = 32; i7 < 126; i7++) {
            sb.append((char) i7);
        }
        f125944h = sb.toString();
    }

    public C6883l(Typeface typeface, String str, int i7) {
        float f7;
        this.f125949e = new int[]{i7, i7};
        this.f125947c = typeface;
        this.f125945a = str;
        int length = str.length();
        int i8 = 0;
        int i9 = 1;
        this.f125946b = new float[length * 4];
        float fSqrt = (float) Math.sqrt((i7 * i7) / length);
        Paint paint = new Paint();
        Paint.FontMetrics fontMetrics = new Paint.FontMetrics();
        paint.setTypeface(typeface);
        paint.setAntiAlias(true);
        this.f125950f = E(paint, fontMetrics, fSqrt, fSqrt);
        float f8 = -fontMetrics.top;
        float f9 = fontMetrics.bottom + f8;
        this.f125951g = f9;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i7, i7, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-16777216);
        paint.setColor(-1);
        float[] fArr = new float[1];
        float f10 = -fontMetrics.top;
        float f11 = i7;
        float f12 = f9 / f11;
        int i10 = 0;
        float f13 = 0.0f;
        int i11 = 0;
        while (i10 < length) {
            char[] cArr = new char[i9];
            cArr[i8] = str.charAt(i10);
            paint.getTextWidths(cArr, i8, i9, fArr);
            float f14 = fArr[i8];
            float f15 = i7;
            if (f13 + f14 >= f15) {
                f7 = f10 + this.f125951g;
                f13 = 0.0f;
            } else {
                f7 = f10;
            }
            float f16 = f11;
            canvas.drawText(cArr, 0, 1, f13, f7 + f8, paint);
            float[] fArr2 = this.f125946b;
            fArr2[i11] = f13 / f15;
            fArr2[i11 + 1] = f7 / f16;
            int i12 = i11 + 3;
            fArr2[i11 + 2] = f14 / f15;
            i11 += 4;
            fArr2[i12] = f12;
            f13 += f14;
            f11 = f16;
            i10++;
            fArr = fArr;
            canvas = canvas;
            bitmapCreateBitmap = bitmapCreateBitmap;
            i8 = 0;
            f10 = f7;
            i9 = 1;
        }
        Bitmap bitmap = bitmapCreateBitmap;
        C c7 = new C(bitmap);
        this.f125948d = c7;
        c7.L();
        bitmap.recycle();
    }

    float E(Paint paint, Paint.FontMetrics fontMetrics, float f7, float f8) {
        paint.setTextSize(f8);
        paint.getFontMetrics(fontMetrics);
        return (-fontMetrics.top) + fontMetrics.bottom > f7 ? E(paint, fontMetrics, f7, f8 - 1.0f) : f8;
    }

    public float L(float f7) {
        return this.f125950f / f7;
    }

    public void O(String str, float f7, Rect rect) {
        int length = str.length();
        float f8 = 0.0f;
        for (int i7 = 0; i7 < length; i7++) {
            f8 += this.f125946b[(this.f125945a.indexOf(str.charAt(i7)) * 4) + 2];
        }
        rect.set(0, 0, (int) ((f8 * this.f125949e[0]) / f7), (int) (this.f125951g / f7));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C6883l.class != obj.getClass()) {
            return false;
        }
        C6883l c6883l = (C6883l) obj;
        return this.f125945a.equals(c6883l.f125945a) && this.f125947c.equals(c6883l.f125947c) && Arrays.equals(this.f125949e, c6883l.f125949e);
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        this.f125948d.E();
        this.f125948d.h();
    }

    public int hashCode() {
        return (((this.f125945a.hashCode() * 31) + this.f125947c.hashCode()) * 31) + Arrays.hashCode(this.f125949e);
    }

    public C6883l(Typeface typeface) {
        this(typeface, f125944h, 1024);
    }
}
