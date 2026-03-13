package org.spongycastle.crypto.engines;

import kotlin.w0;

/* JADX INFO: loaded from: classes6.dex */
public class VMPCKSA3Engine extends VMPCEngine {
    @Override // org.spongycastle.crypto.engines.VMPCEngine, org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "VMPC-KSA3";
    }

    @Override // org.spongycastle.crypto.engines.VMPCEngine
    protected void initKey(byte[] bArr, byte[] bArr2) {
        this.f154274s = (byte) 0;
        this.f154272P = new byte[256];
        for (int i7 = 0; i7 < 256; i7++) {
            this.f154272P[i7] = (byte) i7;
        }
        for (int i8 = 0; i8 < 768; i8++) {
            byte[] bArr3 = this.f154272P;
            byte b7 = this.f154274s;
            int i9 = i8 & 255;
            byte b8 = bArr3[i9];
            byte b9 = bArr3[(b7 + b8 + bArr[i8 % bArr.length]) & 255];
            this.f154274s = b9;
            bArr3[i9] = bArr3[b9 & w0.f144910d];
            bArr3[b9 & w0.f144910d] = b8;
        }
        for (int i10 = 0; i10 < 768; i10++) {
            byte[] bArr4 = this.f154272P;
            byte b10 = this.f154274s;
            int i11 = i10 & 255;
            byte b11 = bArr4[i11];
            byte b12 = bArr4[(b10 + b11 + bArr2[i10 % bArr2.length]) & 255];
            this.f154274s = b12;
            bArr4[i11] = bArr4[b12 & w0.f144910d];
            bArr4[b12 & w0.f144910d] = b11;
        }
        for (int i12 = 0; i12 < 768; i12++) {
            byte[] bArr5 = this.f154272P;
            byte b13 = this.f154274s;
            int i13 = i12 & 255;
            byte b14 = bArr5[i13];
            byte b15 = bArr5[(b13 + b14 + bArr[i12 % bArr.length]) & 255];
            this.f154274s = b15;
            bArr5[i13] = bArr5[b15 & w0.f144910d];
            bArr5[b15 & w0.f144910d] = b14;
        }
        this.f154273n = (byte) 0;
    }
}
