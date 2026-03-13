package com.google.zxing.qrcode.detector;

import com.google.zxing.p;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f104453c;

    a(float f7, float f8, float f9) {
        super(f7, f8);
        this.f104453c = f9;
    }

    boolean f(float f7, float f8, float f9) {
        if (Math.abs(f8 - d()) > f7 || Math.abs(f9 - c()) > f7) {
            return false;
        }
        float fAbs = Math.abs(f7 - this.f104453c);
        return fAbs <= 1.0f || fAbs <= this.f104453c;
    }

    a g(float f7, float f8, float f9) {
        return new a((c() + f8) / 2.0f, (d() + f7) / 2.0f, (this.f104453c + f9) / 2.0f);
    }
}
