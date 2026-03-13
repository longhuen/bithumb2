package com.google.zxing.qrcode.detector;

import com.google.zxing.p;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f104465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f104466d;

    d(float f7, float f8, float f9) {
        this(f7, f8, f9, 1);
    }

    boolean f(float f7, float f8, float f9) {
        if (Math.abs(f8 - d()) > f7 || Math.abs(f9 - c()) > f7) {
            return false;
        }
        float fAbs = Math.abs(f7 - this.f104465c);
        return fAbs <= 1.0f || fAbs <= this.f104465c;
    }

    d g(float f7, float f8, float f9) {
        int i7 = this.f104466d;
        int i8 = i7 + 1;
        float fC = (i7 * c()) + f8;
        float f10 = i8;
        return new d(fC / f10, ((this.f104466d * d()) + f7) / f10, ((this.f104466d * this.f104465c) + f9) / f10, i8);
    }

    int h() {
        return this.f104466d;
    }

    public float i() {
        return this.f104465c;
    }

    private d(float f7, float f8, float f9, int i7) {
        super(f7, f8);
        this.f104465c = f9;
        this.f104466d = i7;
    }
}
