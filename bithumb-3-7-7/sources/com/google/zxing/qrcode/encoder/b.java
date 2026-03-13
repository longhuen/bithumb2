package com.google.zxing.qrcode.encoder;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[][] f104482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f104483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f104484c;

    public b(int i7, int i8) {
        this.f104482a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i8, i7);
        this.f104483b = i7;
        this.f104484c = i8;
    }

    public void a(byte b7) {
        for (int i7 = 0; i7 < this.f104484c; i7++) {
            for (int i8 = 0; i8 < this.f104483b; i8++) {
                this.f104482a[i7][i8] = b7;
            }
        }
    }

    public byte b(int i7, int i8) {
        return this.f104482a[i8][i7];
    }

    public byte[][] c() {
        return this.f104482a;
    }

    public int d() {
        return this.f104484c;
    }

    public int e() {
        return this.f104483b;
    }

    public void f(int i7, int i8, byte b7) {
        this.f104482a[i8][i7] = b7;
    }

    public void g(int i7, int i8, int i9) {
        this.f104482a[i8][i7] = (byte) i9;
    }

    public void h(int i7, int i8, boolean z7) {
        this.f104482a[i8][i7] = z7 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f104483b * 2 * this.f104484c) + 2);
        for (int i7 = 0; i7 < this.f104484c; i7++) {
            for (int i8 = 0; i8 < this.f104483b; i8++) {
                byte b7 = this.f104482a[i7][i8];
                if (b7 == 0) {
                    sb.append(" 0");
                } else if (b7 != 1) {
                    sb.append("  ");
                } else {
                    sb.append(" 1");
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
