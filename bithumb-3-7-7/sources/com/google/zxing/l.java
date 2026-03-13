package com.google.zxing;

import androidx.constraintlayout.core.motion.utils.w;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f103999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f104000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f104001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f104002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f104003g;

    public l(int i7, int i8, int[] iArr) {
        super(i7, i8);
        this.f104000d = i7;
        this.f104001e = i8;
        this.f104002f = 0;
        this.f104003g = 0;
        int i9 = i7 * i8;
        this.f103999c = new byte[i9];
        for (int i10 = 0; i10 < i9; i10++) {
            int i11 = iArr[i10];
            this.f103999c[i10] = (byte) (((((i11 >> 16) & 255) + ((i11 >> 7) & w.e.f12879q)) + (i11 & 255)) / 4);
        }
    }

    @Override // com.google.zxing.h
    public h a(int i7, int i8, int i9, int i10) {
        return new l(this.f103999c, this.f104000d, this.f104001e, this.f104002f + i7, this.f104003g + i8, i9, i10);
    }

    @Override // com.google.zxing.h
    public byte[] c() {
        int iE = e();
        int iB = b();
        int i7 = this.f104000d;
        if (iE == i7 && iB == this.f104001e) {
            return this.f103999c;
        }
        int i8 = iE * iB;
        byte[] bArr = new byte[i8];
        int i9 = (this.f104003g * i7) + this.f104002f;
        if (iE == i7) {
            System.arraycopy(this.f103999c, i9, bArr, 0, i8);
            return bArr;
        }
        for (int i10 = 0; i10 < iB; i10++) {
            System.arraycopy(this.f103999c, i9, bArr, i10 * iE, iE);
            i9 += this.f104000d;
        }
        return bArr;
    }

    @Override // com.google.zxing.h
    public byte[] d(int i7, byte[] bArr) {
        if (i7 < 0 || i7 >= b()) {
            throw new IllegalArgumentException("Requested row is outside the image: " + i7);
        }
        int iE = e();
        if (bArr == null || bArr.length < iE) {
            bArr = new byte[iE];
        }
        System.arraycopy(this.f103999c, ((i7 + this.f104003g) * this.f104000d) + this.f104002f, bArr, 0, iE);
        return bArr;
    }

    @Override // com.google.zxing.h
    public boolean g() {
        return true;
    }

    private l(byte[] bArr, int i7, int i8, int i9, int i10, int i11, int i12) {
        super(i11, i12);
        if (i11 + i9 <= i7 && i12 + i10 <= i8) {
            this.f103999c = bArr;
            this.f104000d = i7;
            this.f104001e = i8;
            this.f104002f = i9;
            this.f104003g = i10;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }
}
