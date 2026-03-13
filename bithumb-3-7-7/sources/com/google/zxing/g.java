package com.google.zxing;

import kotlin.w0;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h f103968c;

    public g(h hVar) {
        super(hVar.e(), hVar.b());
        this.f103968c = hVar;
    }

    @Override // com.google.zxing.h
    public h a(int i7, int i8, int i9, int i10) {
        return new g(this.f103968c.a(i7, i8, i9, i10));
    }

    @Override // com.google.zxing.h
    public byte[] c() {
        byte[] bArrC = this.f103968c.c();
        int iE = e() * b();
        byte[] bArr = new byte[iE];
        for (int i7 = 0; i7 < iE; i7++) {
            bArr[i7] = (byte) (255 - (bArrC[i7] & w0.f144910d));
        }
        return bArr;
    }

    @Override // com.google.zxing.h
    public byte[] d(int i7, byte[] bArr) {
        byte[] bArrD = this.f103968c.d(i7, bArr);
        int iE = e();
        for (int i8 = 0; i8 < iE; i8++) {
            bArrD[i8] = (byte) (255 - (bArrD[i8] & w0.f144910d));
        }
        return bArrD;
    }

    @Override // com.google.zxing.h
    public h f() {
        return this.f103968c;
    }

    @Override // com.google.zxing.h
    public boolean g() {
        return this.f103968c.g();
    }

    @Override // com.google.zxing.h
    public boolean h() {
        return this.f103968c.h();
    }

    @Override // com.google.zxing.h
    public h i() {
        return new g(this.f103968c.i());
    }

    @Override // com.google.zxing.h
    public h j() {
        return new g(this.f103968c.j());
    }
}
