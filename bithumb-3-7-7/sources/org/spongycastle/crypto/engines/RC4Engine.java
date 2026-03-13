package org.spongycastle.crypto.engines;

import kotlin.w0;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.StreamCipher;
import org.spongycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public class RC4Engine implements StreamCipher {
    private static final int STATE_LENGTH = 256;
    private byte[] engineState = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f154255x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f154256y = 0;
    private byte[] workingKey = null;

    private void setKey(byte[] bArr) {
        this.workingKey = bArr;
        this.f154255x = 0;
        this.f154256y = 0;
        if (this.engineState == null) {
            this.engineState = new byte[256];
        }
        for (int i7 = 0; i7 < 256; i7++) {
            this.engineState[i7] = (byte) i7;
        }
        int length = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < 256; i9++) {
            int i10 = bArr[length] & w0.f144910d;
            byte[] bArr2 = this.engineState;
            byte b7 = bArr2[i9];
            i8 = (i10 + b7 + i8) & 255;
            bArr2[i9] = bArr2[i8];
            bArr2[i8] = b7;
            length = (length + 1) % bArr.length;
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public String getAlgorithmName() {
        return "RC4";
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            byte[] key = ((KeyParameter) cipherParameters).getKey();
            this.workingKey = key;
            setKey(key);
        } else {
            throw new IllegalArgumentException("invalid parameter passed to RC4 init - " + cipherParameters.getClass().getName());
        }
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public int processBytes(byte[] bArr, int i7, int i8, byte[] bArr2, int i9) {
        if (i7 + i8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i9 + i8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = (this.f154255x + 1) & 255;
            this.f154255x = i11;
            byte[] bArr3 = this.engineState;
            byte b7 = bArr3[i11];
            int i12 = (this.f154256y + b7) & 255;
            this.f154256y = i12;
            bArr3[i11] = bArr3[i12];
            bArr3[i12] = b7;
            bArr2[i10 + i9] = (byte) (bArr3[(bArr3[i11] + b7) & 255] ^ bArr[i10 + i7]);
        }
        return i8;
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public void reset() {
        setKey(this.workingKey);
    }

    @Override // org.spongycastle.crypto.StreamCipher
    public byte returnByte(byte b7) {
        int i7 = (this.f154255x + 1) & 255;
        this.f154255x = i7;
        byte[] bArr = this.engineState;
        byte b8 = bArr[i7];
        int i8 = (this.f154256y + b8) & 255;
        this.f154256y = i8;
        bArr[i7] = bArr[i8];
        bArr[i8] = b8;
        return (byte) (b7 ^ bArr[(bArr[i7] + b8) & 255]);
    }
}
