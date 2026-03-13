package com.google.zxing;

import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f103969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f103970b;

    protected h(int i7, int i8) {
        this.f103969a = i7;
        this.f103970b = i8;
    }

    public h a(int i7, int i8, int i9, int i10) {
        throw new UnsupportedOperationException("This luminance source does not support cropping.");
    }

    public final int b() {
        return this.f103970b;
    }

    public abstract byte[] c();

    public abstract byte[] d(int i7, byte[] bArr);

    public final int e() {
        return this.f103969a;
    }

    public h f() {
        return new g(this);
    }

    public boolean g() {
        return false;
    }

    public boolean h() {
        return false;
    }

    public h i() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public h j() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 45 degrees.");
    }

    public final String toString() {
        int i7 = this.f103969a;
        byte[] bArrD = new byte[i7];
        StringBuilder sb = new StringBuilder(this.f103970b * (i7 + 1));
        for (int i8 = 0; i8 < this.f103970b; i8++) {
            bArrD = d(i8, bArrD);
            for (int i9 = 0; i9 < this.f103969a; i9++) {
                int i10 = bArrD[i9] & w0.f144910d;
                sb.append(i10 < 64 ? '#' : i10 < 128 ? '+' : i10 < 192 ? org.apache.commons.lang3.k.f151057a : ' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
