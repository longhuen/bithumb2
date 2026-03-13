package org.spongycastle.crypto.engines;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.tls.CipherSuite;

/* JADX INFO: loaded from: classes6.dex */
public class NoekeonEngine implements BlockCipher {
    private static final int genericSize = 16;
    private static final int[] nullVector = {0, 0, 0, 0};
    private static final int[] roundConstants = {128, 27, 54, 108, 216, CipherSuite.TLS_DHE_PSK_WITH_AES_256_GCM_SHA384, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212};
    private boolean _forEncryption;
    private int[] state = new int[4];
    private int[] subKeys = new int[4];
    private int[] decryptKeys = new int[4];
    private boolean _initialised = false;

    private int bytesToIntBig(byte[] bArr, int i7) {
        int i8 = ((bArr[i7 + 1] & w0.f144910d) << 16) | (bArr[i7] << oms_ab.f122600i);
        return (bArr[i7 + 3] & w0.f144910d) | i8 | ((bArr[i7 + 2] & w0.f144910d) << 8);
    }

    private int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        this.state[0] = bytesToIntBig(bArr, i7);
        this.state[1] = bytesToIntBig(bArr, i7 + 4);
        this.state[2] = bytesToIntBig(bArr, i7 + 8);
        this.state[3] = bytesToIntBig(bArr, i7 + 12);
        int[] iArr = this.subKeys;
        System.arraycopy(iArr, 0, this.decryptKeys, 0, iArr.length);
        theta(this.decryptKeys, nullVector);
        int i9 = 16;
        while (i9 > 0) {
            theta(this.state, this.decryptKeys);
            int[] iArr2 = this.state;
            iArr2[0] = iArr2[0] ^ roundConstants[i9];
            pi1(iArr2);
            gamma(this.state);
            pi2(this.state);
            i9--;
        }
        theta(this.state, this.decryptKeys);
        int[] iArr3 = this.state;
        int i10 = roundConstants[i9] ^ iArr3[0];
        iArr3[0] = i10;
        intToBytesBig(i10, bArr2, i8);
        intToBytesBig(this.state[1], bArr2, i8 + 4);
        intToBytesBig(this.state[2], bArr2, i8 + 8);
        intToBytesBig(this.state[3], bArr2, i8 + 12);
        return 16;
    }

    private int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        this.state[0] = bytesToIntBig(bArr, i7);
        this.state[1] = bytesToIntBig(bArr, i7 + 4);
        this.state[2] = bytesToIntBig(bArr, i7 + 8);
        this.state[3] = bytesToIntBig(bArr, i7 + 12);
        int i9 = 0;
        while (i9 < 16) {
            int[] iArr = this.state;
            iArr[0] = iArr[0] ^ roundConstants[i9];
            theta(iArr, this.subKeys);
            pi1(this.state);
            gamma(this.state);
            pi2(this.state);
            i9++;
        }
        int[] iArr2 = this.state;
        iArr2[0] = roundConstants[i9] ^ iArr2[0];
        theta(iArr2, this.subKeys);
        intToBytesBig(this.state[0], bArr2, i8);
        intToBytesBig(this.state[1], bArr2, i8 + 4);
        intToBytesBig(this.state[2], bArr2, i8 + 8);
        intToBytesBig(this.state[3], bArr2, i8 + 12);
        return 16;
    }

    private void gamma(int[] iArr) {
        int i7 = iArr[1];
        int i8 = iArr[3];
        int i9 = ~i8;
        int i10 = iArr[2];
        int i11 = i7 ^ (i9 & (~i10));
        iArr[1] = i11;
        int i12 = iArr[0] ^ (i10 & i11);
        iArr[0] = i12;
        iArr[3] = i12;
        iArr[0] = i8;
        int i13 = ((i8 ^ i11) ^ i12) ^ i10;
        iArr[2] = i13;
        int i14 = i11 ^ ((~i12) & (~i13));
        iArr[1] = i14;
        iArr[0] = (i13 & i14) ^ i8;
    }

    private void intToBytesBig(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) (i7 >>> 24);
        bArr[i8 + 1] = (byte) (i7 >>> 16);
        bArr[i8 + 2] = (byte) (i7 >>> 8);
        bArr[i8 + 3] = (byte) i7;
    }

    private void pi1(int[] iArr) {
        iArr[1] = rotl(iArr[1], 1);
        iArr[2] = rotl(iArr[2], 5);
        iArr[3] = rotl(iArr[3], 2);
    }

    private void pi2(int[] iArr) {
        iArr[1] = rotl(iArr[1], 31);
        iArr[2] = rotl(iArr[2], 27);
        iArr[3] = rotl(iArr[3], 30);
    }

    private int rotl(int i7, int i8) {
        return (i7 >>> (32 - i8)) | (i7 << i8);
    }

    private void setKey(byte[] bArr) {
        this.subKeys[0] = bytesToIntBig(bArr, 0);
        this.subKeys[1] = bytesToIntBig(bArr, 4);
        this.subKeys[2] = bytesToIntBig(bArr, 8);
        this.subKeys[3] = bytesToIntBig(bArr, 12);
    }

    private void theta(int[] iArr, int[] iArr2) {
        int i7 = iArr[0] ^ iArr[2];
        int iRotl = i7 ^ (rotl(i7, 8) ^ rotl(i7, 24));
        iArr[1] = iArr[1] ^ iRotl;
        iArr[3] = iRotl ^ iArr[3];
        for (int i8 = 0; i8 < 4; i8++) {
            iArr[i8] = iArr[i8] ^ iArr2[i8];
        }
        int i9 = iArr[1] ^ iArr[3];
        int iRotl2 = i9 ^ (rotl(i9, 8) ^ rotl(i9, 24));
        iArr[0] = iArr[0] ^ iRotl2;
        iArr[2] = iRotl2 ^ iArr[2];
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Noekeon";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this._forEncryption = z7;
            this._initialised = true;
            setKey(((KeyParameter) cipherParameters).getKey());
        } else {
            throw new IllegalArgumentException("invalid parameter passed to Noekeon init - " + cipherParameters.getClass().getName());
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (!this._initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i7 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 16 <= bArr2.length) {
            return this._forEncryption ? encryptBlock(bArr, i7, bArr2, i8) : decryptBlock(bArr, i7, bArr2, i8);
        }
        throw new OutputLengthException("output buffer too short");
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
