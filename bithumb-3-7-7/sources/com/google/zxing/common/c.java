package com.google.zxing.common;

import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f103756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f103757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f103758c;

    public c(byte[] bArr) {
        this.f103756a = bArr;
    }

    public int a() {
        return ((this.f103756a.length - this.f103757b) * 8) - this.f103758c;
    }

    public int b() {
        return this.f103758c;
    }

    public int c() {
        return this.f103757b;
    }

    public int d(int i7) {
        if (i7 <= 0 || i7 > 32 || i7 > a()) {
            throw new IllegalArgumentException(String.valueOf(i7));
        }
        int i8 = this.f103758c;
        int i9 = 0;
        if (i8 > 0) {
            int i10 = 8 - i8;
            int i11 = i7 < i10 ? i7 : i10;
            int i12 = i10 - i11;
            byte[] bArr = this.f103756a;
            int i13 = this.f103757b;
            int i14 = (((255 >> (8 - i11)) << i12) & bArr[i13]) >> i12;
            i7 -= i11;
            int i15 = i8 + i11;
            this.f103758c = i15;
            if (i15 == 8) {
                this.f103758c = 0;
                this.f103757b = i13 + 1;
            }
            i9 = i14;
        }
        if (i7 <= 0) {
            return i9;
        }
        while (i7 >= 8) {
            int i16 = i9 << 8;
            byte[] bArr2 = this.f103756a;
            int i17 = this.f103757b;
            i9 = (bArr2[i17] & w0.f144910d) | i16;
            this.f103757b = i17 + 1;
            i7 -= 8;
        }
        if (i7 <= 0) {
            return i9;
        }
        int i18 = 8 - i7;
        int i19 = (i9 << i7) | ((((255 >> i18) << i18) & this.f103756a[this.f103757b]) >> i18);
        this.f103758c += i7;
        return i19;
    }
}
