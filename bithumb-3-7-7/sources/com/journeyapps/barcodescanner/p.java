package com.journeyapps.barcodescanner;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import com.xshield.dc;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f106408a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f106409b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f106410c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f106411d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f106412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Rect f106413f;

    public p(byte[] bArr, int i7, int i8, int i9, int i10) {
        this.f106408a = bArr;
        this.f106409b = i7;
        this.f106410c = i8;
        this.f106412e = i10;
        this.f106411d = i9;
        if (i7 * i8 <= bArr.length) {
            return;
        }
        throw new IllegalArgumentException(dc.m991(-621495762) + i7 + "x" + i8 + " > " + bArr.length);
    }

    private Bitmap d(Rect rect, int i7) {
        if (j()) {
            rect = new Rect(rect.top, rect.left, rect.bottom, rect.right);
        }
        YuvImage yuvImage = new YuvImage(this.f106408a, this.f106411d, this.f106409b, this.f106410c, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(rect, 90, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = i7;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, options);
        if (this.f106412e == 0) {
            return bitmapDecodeByteArray;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(this.f106412e);
        return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight(), matrix, false);
    }

    public static byte[] k(byte[] bArr, int i7, int i8) {
        int i9 = i7 * i8;
        byte[] bArr2 = new byte[i9];
        int i10 = i9 - 1;
        for (int i11 = 0; i11 < i9; i11++) {
            bArr2[i10] = bArr[i11];
            i10--;
        }
        return bArr2;
    }

    public static byte[] l(byte[] bArr, int i7, int i8) {
        int i9 = i7 * i8;
        byte[] bArr2 = new byte[i9];
        int i10 = i9 - 1;
        for (int i11 = 0; i11 < i7; i11++) {
            for (int i12 = i8 - 1; i12 >= 0; i12--) {
                bArr2[i10] = bArr[(i12 * i7) + i11];
                i10--;
            }
        }
        return bArr2;
    }

    public static byte[] m(byte[] bArr, int i7, int i8) {
        byte[] bArr2 = new byte[i7 * i8];
        int i9 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            for (int i11 = i8 - 1; i11 >= 0; i11--) {
                bArr2[i9] = bArr[(i11 * i7) + i10];
                i9++;
            }
        }
        return bArr2;
    }

    public static byte[] n(int i7, byte[] bArr, int i8, int i9) {
        return i7 != 90 ? i7 != 180 ? i7 != 270 ? bArr : l(bArr, i8, i9) : k(bArr, i8, i9) : m(bArr, i8, i9);
    }

    public com.google.zxing.k a() {
        byte[] bArrN = n(this.f106412e, this.f106408a, this.f106409b, this.f106410c);
        if (j()) {
            int i7 = this.f106410c;
            int i8 = this.f106409b;
            Rect rect = this.f106413f;
            return new com.google.zxing.k(bArrN, i7, i8, rect.left, rect.top, rect.width(), this.f106413f.height(), false);
        }
        int i9 = this.f106409b;
        int i10 = this.f106410c;
        Rect rect2 = this.f106413f;
        return new com.google.zxing.k(bArrN, i9, i10, rect2.left, rect2.top, rect2.width(), this.f106413f.height(), false);
    }

    public Bitmap b() {
        return c(1);
    }

    public Bitmap c(int i7) {
        return d(this.f106413f, i7);
    }

    public Rect e() {
        return this.f106413f;
    }

    public byte[] f() {
        return this.f106408a;
    }

    public int g() {
        return this.f106410c;
    }

    public int h() {
        return this.f106409b;
    }

    public int i() {
        return this.f106411d;
    }

    public boolean j() {
        return this.f106412e % 180 != 0;
    }

    public void o(Rect rect) {
        this.f106413f = rect;
    }
}
