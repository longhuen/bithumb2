package com.raonsecure.oms.auth.utility.crypto;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class oms_ta {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f122879f = 64;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f122880s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f122881u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    oms_l f122882x;

    public oms_ta(byte[] bArr) {
        byte[] bArr2 = new byte[64];
        this.f122880s = bArr2;
        int length = bArr.length > 64 ? 64 : bArr.length;
        this.f122881u = length;
        System.arraycopy(bArr, 0, bArr2, 0, length);
        byte[] bArr3 = new byte[64];
        for (int i7 = 0; i7 < 64; i7++) {
            bArr3[i7] = (byte) (this.f122880s[i7] ^ 54);
        }
        oms_l oms_lVar = new oms_l();
        this.f122882x = oms_lVar;
        oms_lVar.L(bArr3, 0, 64);
    }

    public void L(byte[] bArr) {
        this.f122882x.L(bArr, 0, bArr.length);
    }

    public byte[] L() {
        byte[] bArr = new byte[20];
        this.f122882x.L(bArr, 0);
        byte[] bArr2 = new byte[64];
        for (int i7 = 0; i7 < 64; i7++) {
            bArr2[i7] = (byte) (this.f122880s[i7] ^ 92);
        }
        oms_l oms_lVar = new oms_l();
        oms_lVar.L(bArr2, 0, 64);
        oms_lVar.L(bArr, 0, 20);
        byte[] bArr3 = new byte[20];
        oms_lVar.L(bArr3, 0);
        Arrays.fill(this.f122880s, (byte) 0);
        return bArr3;
    }
}
