package com.google.zxing.pdf417.encoder;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b[] f104347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f104348b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f104350d;

    a(int i7, int i8) {
        b[] bVarArr = new b[i7];
        this.f104347a = bVarArr;
        int length = bVarArr.length;
        for (int i9 = 0; i9 < length; i9++) {
            this.f104347a[i9] = new b(((i8 + 4) * 17) + 1);
        }
        this.f104350d = i8 * 17;
        this.f104349c = i7;
        this.f104348b = -1;
    }

    b a() {
        return this.f104347a[this.f104348b];
    }

    public byte[][] b() {
        return c(1, 1);
    }

    public byte[][] c(int i7, int i8) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, this.f104349c * i8, this.f104350d * i7);
        int i9 = this.f104349c * i8;
        for (int i10 = 0; i10 < i9; i10++) {
            bArr[(i9 - i10) - 1] = this.f104347a[i10 / i8].b(i7);
        }
        return bArr;
    }

    void d(int i7, int i8, byte b7) {
        this.f104347a[i8].c(i7, b7);
    }

    void e() {
        this.f104348b++;
    }
}
