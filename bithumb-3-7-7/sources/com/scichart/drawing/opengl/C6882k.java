package com.scichart.drawing.opengl;

import com.xshield.dc;
import java.util.EmptyStackException;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C6882k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float[] f125942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f125943b;

    public C6882k(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(dc.m998(2052018983));
        }
        this.f125942a = new float[i7];
    }

    private void a(int i7) {
        int i8 = this.f125943b;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.f125942a = new float[0];
                return;
            }
            float[] fArr = new float[i7];
            if (i8 > 0) {
                System.arraycopy(this.f125942a, 0, fArr, 0, i8);
            }
            this.f125942a = fArr;
        }
    }

    private void c(int i7) {
        float[] fArr = this.f125942a;
        if (fArr.length < i7) {
            int length = fArr.length == 0 ? 4 : fArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            a(i7);
        }
    }

    public void b() {
        this.f125943b = 0;
    }

    @com.scichart.core.utility.j
    public float[] d() {
        return this.f125942a;
    }

    public float e() {
        int i7 = this.f125943b;
        if (i7 == 0) {
            throw new EmptyStackException();
        }
        float[] fArr = this.f125942a;
        int i8 = i7 - 1;
        this.f125943b = i8;
        return fArr[i8];
    }

    public void f(float[] fArr) {
        int length = this.f125943b - fArr.length;
        this.f125943b = length;
        if (length < 0) {
            throw new EmptyStackException();
        }
        System.arraycopy(this.f125942a, length, fArr, 0, fArr.length);
    }

    public void g(float f7) {
        c(this.f125943b + 1);
        float[] fArr = this.f125942a;
        int i7 = this.f125943b;
        this.f125943b = i7 + 1;
        fArr[i7] = f7;
    }

    public void h(float[] fArr) {
        int length = fArr.length;
        c(this.f125943b + length);
        System.arraycopy(fArr, 0, this.f125942a, this.f125943b, length);
        this.f125943b += length;
    }

    @com.scichart.core.utility.j
    public int i() {
        return this.f125943b;
    }
}
