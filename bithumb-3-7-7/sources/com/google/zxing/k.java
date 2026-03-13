package com.google.zxing;

import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends h {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f103993h = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f103994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f103995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f103996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f103997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f103998g;

    public k(byte[] bArr, int i7, int i8, int i9, int i10, int i11, int i12, boolean z7) {
        super(i11, i12);
        if (i9 + i11 > i7 || i10 + i12 > i8) {
            throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
        }
        this.f103994c = bArr;
        this.f103995d = i7;
        this.f103996e = i8;
        this.f103997f = i9;
        this.f103998g = i10;
        if (z7) {
            n(i11, i12);
        }
    }

    private void n(int i7, int i8) {
        byte[] bArr = this.f103994c;
        int i9 = (this.f103998g * this.f103995d) + this.f103997f;
        int i10 = 0;
        while (i10 < i8) {
            int i11 = (i7 / 2) + i9;
            int i12 = (i9 + i7) - 1;
            int i13 = i9;
            while (i13 < i11) {
                byte b7 = bArr[i13];
                bArr[i13] = bArr[i12];
                bArr[i12] = b7;
                i13++;
                i12--;
            }
            i10++;
            i9 += this.f103995d;
        }
    }

    @Override // com.google.zxing.h
    public h a(int i7, int i8, int i9, int i10) {
        return new k(this.f103994c, this.f103995d, this.f103996e, this.f103997f + i7, this.f103998g + i8, i9, i10, false);
    }

    @Override // com.google.zxing.h
    public byte[] c() {
        int iE = e();
        int iB = b();
        int i7 = this.f103995d;
        if (iE == i7 && iB == this.f103996e) {
            return this.f103994c;
        }
        int i8 = iE * iB;
        byte[] bArr = new byte[i8];
        int i9 = (this.f103998g * i7) + this.f103997f;
        if (iE == i7) {
            System.arraycopy(this.f103994c, i9, bArr, 0, i8);
            return bArr;
        }
        for (int i10 = 0; i10 < iB; i10++) {
            System.arraycopy(this.f103994c, i9, bArr, i10 * iE, iE);
            i9 += this.f103995d;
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
        System.arraycopy(this.f103994c, ((i7 + this.f103998g) * this.f103995d) + this.f103997f, bArr, 0, iE);
        return bArr;
    }

    @Override // com.google.zxing.h
    public boolean g() {
        return true;
    }

    public int k() {
        return b() / 2;
    }

    public int l() {
        return e() / 2;
    }

    public int[] m() {
        int iE = e() / 2;
        int iB = b() / 2;
        int[] iArr = new int[iE * iB];
        byte[] bArr = this.f103994c;
        int i7 = (this.f103998g * this.f103995d) + this.f103997f;
        for (int i8 = 0; i8 < iB; i8++) {
            int i9 = i8 * iE;
            for (int i10 = 0; i10 < iE; i10++) {
                iArr[i9 + i10] = ((bArr[(i10 << 1) + i7] & w0.f144910d) * 65793) | (-16777216);
            }
            i7 += this.f103995d << 1;
        }
        return iArr;
    }
}
