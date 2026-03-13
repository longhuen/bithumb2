package org.spongycastle.crypto.macs;

import kotlin.w0;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes6.dex */
public class VMPCMac implements Mac {

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private byte[] f154317T;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte f154318g;
    private byte[] workingIV;
    private byte[] workingKey;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private byte f154321x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private byte f154322x2;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    private byte f154323x3;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private byte f154324x4;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private byte f154319n = 0;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private byte[] f154316P = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte f154320s = 0;

    private void initKey(byte[] bArr, byte[] bArr2) {
        this.f154320s = (byte) 0;
        this.f154316P = new byte[256];
        for (int i7 = 0; i7 < 256; i7++) {
            this.f154316P[i7] = (byte) i7;
        }
        for (int i8 = 0; i8 < 768; i8++) {
            byte[] bArr3 = this.f154316P;
            byte b7 = this.f154320s;
            int i9 = i8 & 255;
            byte b8 = bArr3[i9];
            byte b9 = bArr3[(b7 + b8 + bArr[i8 % bArr.length]) & 255];
            this.f154320s = b9;
            bArr3[i9] = bArr3[b9 & w0.f144910d];
            bArr3[b9 & w0.f144910d] = b8;
        }
        for (int i10 = 0; i10 < 768; i10++) {
            byte[] bArr4 = this.f154316P;
            byte b10 = this.f154320s;
            int i11 = i10 & 255;
            byte b11 = bArr4[i11];
            byte b12 = bArr4[(b10 + b11 + bArr2[i10 % bArr2.length]) & 255];
            this.f154320s = b12;
            bArr4[i11] = bArr4[b12 & w0.f144910d];
            bArr4[b12 & w0.f144910d] = b11;
        }
        this.f154319n = (byte) 0;
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i7) throws IllegalStateException, DataLengthException {
        for (int i8 = 1; i8 < 25; i8++) {
            byte[] bArr2 = this.f154316P;
            byte b7 = this.f154320s;
            byte b8 = this.f154319n;
            byte b9 = bArr2[(b7 + bArr2[b8 & w0.f144910d]) & 255];
            this.f154320s = b9;
            byte b10 = this.f154324x4;
            byte b11 = this.f154323x3;
            byte b12 = bArr2[(b10 + b11 + i8) & 255];
            this.f154324x4 = b12;
            byte b13 = this.f154322x2;
            byte b14 = bArr2[(b11 + b13 + i8) & 255];
            this.f154323x3 = b14;
            byte b15 = this.f154321x1;
            byte b16 = bArr2[(b13 + b15 + i8) & 255];
            this.f154322x2 = b16;
            byte b17 = bArr2[(b15 + b9 + i8) & 255];
            this.f154321x1 = b17;
            byte[] bArr3 = this.f154317T;
            byte b18 = this.f154318g;
            bArr3[b18 & 31] = (byte) (b17 ^ bArr3[b18 & 31]);
            bArr3[(b18 + 1) & 31] = (byte) (b16 ^ bArr3[(b18 + 1) & 31]);
            bArr3[(b18 + 2) & 31] = (byte) (b14 ^ bArr3[(b18 + 2) & 31]);
            bArr3[(b18 + 3) & 31] = (byte) (b12 ^ bArr3[(b18 + 3) & 31]);
            this.f154318g = (byte) ((b18 + 4) & 31);
            byte b19 = bArr2[b8 & w0.f144910d];
            bArr2[b8 & w0.f144910d] = bArr2[b9 & w0.f144910d];
            bArr2[b9 & w0.f144910d] = b19;
            this.f154319n = (byte) ((b8 + 1) & 255);
        }
        for (int i9 = 0; i9 < 768; i9++) {
            byte[] bArr4 = this.f154316P;
            byte b20 = this.f154320s;
            int i10 = i9 & 255;
            byte b21 = bArr4[i10];
            byte b22 = bArr4[(b20 + b21 + this.f154317T[i9 & 31]) & 255];
            this.f154320s = b22;
            bArr4[i10] = bArr4[b22 & w0.f144910d];
            bArr4[b22 & w0.f144910d] = b21;
        }
        byte[] bArr5 = new byte[20];
        for (int i11 = 0; i11 < 20; i11++) {
            byte[] bArr6 = this.f154316P;
            int i12 = i11 & 255;
            byte b23 = bArr6[(this.f154320s + bArr6[i12]) & 255];
            this.f154320s = b23;
            bArr5[i11] = bArr6[(bArr6[bArr6[b23 & w0.f144910d] & w0.f144910d] + 1) & 255];
            byte b24 = bArr6[i12];
            bArr6[i12] = bArr6[b23 & w0.f144910d];
            bArr6[b23 & w0.f144910d] = b24;
        }
        System.arraycopy(bArr5, 0, bArr, i7, 20);
        reset();
        return 20;
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        return "VMPC-MAC";
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return 20;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof ParametersWithIV)) {
            throw new IllegalArgumentException("VMPC-MAC Init parameters must include an IV");
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        KeyParameter keyParameter = (KeyParameter) parametersWithIV.getParameters();
        if (!(parametersWithIV.getParameters() instanceof KeyParameter)) {
            throw new IllegalArgumentException("VMPC-MAC Init parameters must include a key");
        }
        byte[] iv = parametersWithIV.getIV();
        this.workingIV = iv;
        if (iv == null || iv.length < 1 || iv.length > 768) {
            throw new IllegalArgumentException("VMPC-MAC requires 1 to 768 bytes of IV");
        }
        this.workingKey = keyParameter.getKey();
        reset();
    }

    @Override // org.spongycastle.crypto.Mac
    public void reset() {
        initKey(this.workingKey, this.workingIV);
        this.f154319n = (byte) 0;
        this.f154324x4 = (byte) 0;
        this.f154323x3 = (byte) 0;
        this.f154322x2 = (byte) 0;
        this.f154321x1 = (byte) 0;
        this.f154318g = (byte) 0;
        this.f154317T = new byte[32];
        for (int i7 = 0; i7 < 32; i7++) {
            this.f154317T[i7] = 0;
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b7) throws IllegalStateException {
        byte[] bArr = this.f154316P;
        byte b8 = this.f154320s;
        byte b9 = this.f154319n;
        byte b10 = bArr[(b8 + bArr[b9 & w0.f144910d]) & 255];
        this.f154320s = b10;
        byte b11 = (byte) (b7 ^ bArr[(bArr[bArr[b10 & w0.f144910d] & w0.f144910d] + 1) & 255]);
        byte b12 = this.f154324x4;
        byte b13 = this.f154323x3;
        byte b14 = bArr[(b12 + b13) & 255];
        this.f154324x4 = b14;
        byte b15 = this.f154322x2;
        byte b16 = bArr[(b13 + b15) & 255];
        this.f154323x3 = b16;
        byte b17 = this.f154321x1;
        byte b18 = bArr[(b15 + b17) & 255];
        this.f154322x2 = b18;
        byte b19 = bArr[(b17 + b10 + b11) & 255];
        this.f154321x1 = b19;
        byte[] bArr2 = this.f154317T;
        byte b20 = this.f154318g;
        bArr2[b20 & 31] = (byte) (b19 ^ bArr2[b20 & 31]);
        bArr2[(b20 + 1) & 31] = (byte) (b18 ^ bArr2[(b20 + 1) & 31]);
        bArr2[(b20 + 2) & 31] = (byte) (b16 ^ bArr2[(b20 + 2) & 31]);
        bArr2[(b20 + 3) & 31] = (byte) (b14 ^ bArr2[(b20 + 3) & 31]);
        this.f154318g = (byte) ((b20 + 4) & 31);
        byte b21 = bArr[b9 & w0.f144910d];
        bArr[b9 & w0.f144910d] = bArr[b10 & w0.f144910d];
        bArr[b10 & w0.f144910d] = b21;
        this.f154319n = (byte) ((b9 + 1) & 255);
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i7, int i8) throws IllegalStateException, DataLengthException {
        if (i7 + i8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        for (int i9 = 0; i9 < i8; i9++) {
            update(bArr[i7 + i9]);
        }
    }
}
