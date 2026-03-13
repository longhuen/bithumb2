package com.raonsecure.oms.auth.utility.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class oms_w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f122940f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f122941s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public oms_ab f122942u = new oms_ab();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f122943v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private byte[] f122944x;

    public oms_w() {
    }

    public byte[] L(byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        int length;
        byte[] bArrM745L = this.f122942u.m745L(0);
        byte[] bArr4 = oms_f.f122693t;
        byte[] bArrL = this.f122942u.L(bArr);
        if (bArr2 != null) {
            bArr3 = oms_f.f122689p;
            length = bArr3.length + bArr2.length;
        } else {
            bArr3 = null;
            length = 0;
        }
        byte[] bArr5 = new byte[bArrM745L.length + bArr4.length + bArrL.length + length];
        System.arraycopy(bArrM745L, 0, bArr5, 0, bArrM745L.length);
        int length2 = bArrM745L.length;
        System.arraycopy(bArr4, 0, bArr5, length2, bArr4.length);
        int length3 = length2 + bArr4.length;
        System.arraycopy(bArrL, 0, bArr5, length3, bArrL.length);
        int length4 = length3 + bArrL.length;
        if (length != 0) {
            System.arraycopy(bArr3, 0, bArr5, length4, bArr3.length);
            System.arraycopy(bArr2, 0, bArr5, length4 + bArr3.length, bArr2.length);
        }
        return this.f122942u.m(bArr5);
    }

    public byte[] j() {
        return this.f122943v;
    }

    public byte[] m() {
        return this.f122941s;
    }

    public oms_w(byte[] bArr) throws oms_ya {
        L(bArr);
    }

    public oms_w(byte[] bArr, byte[] bArr2) throws oms_ya {
        L(bArr, bArr2);
    }

    public void L(byte[] bArr) throws oms_ya {
        int i7 = this.f122942u.K(bArr, 0).f122709u;
        oms_ga oms_gaVarI = this.f122942u.I(bArr, i7);
        this.f122940f = oms_gaVarI.f122705c;
        int i8 = i7 + oms_gaVarI.f122709u;
        oms_ga oms_gaVarK = this.f122942u.K(bArr, i8);
        int i9 = oms_gaVarK.f122709u + oms_gaVarK.f122708s;
        byte[] bArr2 = new byte[i9];
        this.f122943v = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i9);
        this.f122941s = this.f122942u.e(bArr, i8 + i9).f122707o;
        byte[] bArr3 = new byte[20];
        this.f122944x = bArr3;
        System.arraycopy(bArr, bArr.length - 20, bArr3, 0, 20);
    }

    public int L() {
        return this.f122940f;
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public byte[] m806L() {
        return this.f122944x;
    }
}
