package com.scichart.drawing.opengl;

import com.xshield.dc;
import java.util.EmptyStackException;

/* JADX INFO: loaded from: classes5.dex */
final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f125900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f125901b;

    public U(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException(dc.m998(2052018983));
        }
        this.f125900a = new int[i7];
    }

    private void a(int i7) {
        int i8 = this.f125901b;
        if (i7 < i8) {
            throw new IllegalArgumentException(dc.m986(1246979640));
        }
        if (i7 != i8) {
            if (i7 <= 0) {
                this.f125900a = new int[0];
                return;
            }
            int[] iArr = new int[i7];
            if (i8 > 0) {
                System.arraycopy(this.f125900a, 0, iArr, 0, i8);
            }
            this.f125900a = iArr;
        }
    }

    private void c(int i7) {
        int[] iArr = this.f125900a;
        if (iArr.length < i7) {
            int length = iArr.length == 0 ? 4 : iArr.length * 2;
            if (length >= i7) {
                i7 = length;
            }
            a(i7);
        }
    }

    @com.scichart.core.utility.j
    public void b() {
        this.f125901b = 0;
    }

    @com.scichart.core.utility.j
    public int[] d() {
        return this.f125900a;
    }

    @com.scichart.core.utility.j
    public int e() {
        int i7 = this.f125901b;
        if (i7 == 0) {
            throw new EmptyStackException();
        }
        int[] iArr = this.f125900a;
        int i8 = i7 - 1;
        this.f125901b = i8;
        return iArr[i8];
    }

    @com.scichart.core.utility.j
    public void f(int[] iArr) {
        int length = this.f125901b - iArr.length;
        this.f125901b = length;
        if (length < 0) {
            throw new EmptyStackException();
        }
        System.arraycopy(this.f125900a, length, iArr, 0, iArr.length);
    }

    @com.scichart.core.utility.j
    public void g(int i7) {
        c(this.f125901b + 1);
        int[] iArr = this.f125900a;
        int i8 = this.f125901b;
        this.f125901b = i8 + 1;
        iArr[i8] = i7;
    }

    @com.scichart.core.utility.j
    public void h(int[] iArr) {
        int length = iArr.length;
        c(this.f125901b + length);
        System.arraycopy(iArr, 0, this.f125900a, this.f125901b, length);
        this.f125901b += length;
    }

    @com.scichart.core.utility.j
    public void i(int i7) {
        c(i7);
        this.f125901b = i7;
    }

    @com.scichart.core.utility.j
    public int j() {
        return this.f125901b;
    }
}
