package org.spongycastle.crypto.engines;

import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public class RC6Engine implements BlockCipher {
    private static final int LGW = 5;
    private static final int P32 = -1209970333;
    private static final int Q32 = -1640531527;
    private static final int _noRounds = 20;
    private static final int bytesPerWord = 4;
    private static final int wordSize = 32;
    private int[] _S = null;
    private boolean forEncryption;

    private int bytesToWord(byte[] bArr, int i7) {
        int i8 = 0;
        for (int i9 = 3; i9 >= 0; i9--) {
            i8 = (i8 << 8) + (bArr[i9 + i7] & w0.f144910d);
        }
        return i8;
    }

    private int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToWord = bytesToWord(bArr, i7);
        int iBytesToWord2 = bytesToWord(bArr, i7 + 4);
        int iBytesToWord3 = bytesToWord(bArr, i7 + 8);
        int iBytesToWord4 = bytesToWord(bArr, i7 + 12);
        int[] iArr = this._S;
        int i9 = iBytesToWord3 - iArr[43];
        int iRotateRight = iBytesToWord - iArr[42];
        int i10 = 20;
        while (i10 >= 1) {
            int iRotateLeft = rotateLeft(((iRotateRight * 2) + 1) * iRotateRight, 5);
            int iRotateLeft2 = rotateLeft(((i9 * 2) + 1) * i9, 5);
            int i11 = i10 * 2;
            int iRotateRight2 = rotateRight(iBytesToWord2 - this._S[i11 + 1], iRotateLeft) ^ iRotateLeft2;
            i10--;
            int i12 = iRotateRight;
            iRotateRight = rotateRight(iBytesToWord4 - this._S[i11], iRotateLeft2) ^ iRotateLeft;
            iBytesToWord4 = i9;
            i9 = iRotateRight2;
            iBytesToWord2 = i12;
        }
        int[] iArr2 = this._S;
        int i13 = iBytesToWord4 - iArr2[1];
        int i14 = iBytesToWord2 - iArr2[0];
        wordToBytes(iRotateRight, bArr2, i8);
        wordToBytes(i14, bArr2, i8 + 4);
        wordToBytes(i9, bArr2, i8 + 8);
        wordToBytes(i13, bArr2, i8 + 12);
        return 16;
    }

    private int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToWord = bytesToWord(bArr, i7);
        int iBytesToWord2 = bytesToWord(bArr, i7 + 4);
        int iBytesToWord3 = bytesToWord(bArr, i7 + 8);
        int iBytesToWord4 = bytesToWord(bArr, i7 + 12);
        int[] iArr = this._S;
        int i9 = iBytesToWord2 + iArr[0];
        int i10 = iBytesToWord4 + iArr[1];
        int i11 = 1;
        while (i11 <= 20) {
            int iRotateLeft = rotateLeft(((i9 * 2) + 1) * i9, 5);
            int iRotateLeft2 = rotateLeft(((i10 * 2) + 1) * i10, 5);
            int i12 = i11 * 2;
            int iRotateLeft3 = rotateLeft(iBytesToWord ^ iRotateLeft, iRotateLeft2) + this._S[i12];
            int iRotateLeft4 = rotateLeft(iBytesToWord3 ^ iRotateLeft2, iRotateLeft) + this._S[i12 + 1];
            i11++;
            iBytesToWord3 = i10;
            i10 = iRotateLeft3;
            iBytesToWord = i9;
            i9 = iRotateLeft4;
        }
        int[] iArr2 = this._S;
        int i13 = iBytesToWord + iArr2[42];
        int i14 = iBytesToWord3 + iArr2[43];
        wordToBytes(i13, bArr2, i8);
        wordToBytes(i9, bArr2, i8 + 4);
        wordToBytes(i14, bArr2, i8 + 8);
        wordToBytes(i10, bArr2, i8 + 12);
        return 16;
    }

    private int rotateLeft(int i7, int i8) {
        return (i7 >>> (-i8)) | (i7 << i8);
    }

    private int rotateRight(int i7, int i8) {
        return (i7 << (-i8)) | (i7 >>> i8);
    }

    private void setKey(byte[] bArr) {
        int[] iArr;
        int length = bArr.length;
        int length2 = (bArr.length + 3) / 4;
        int[] iArr2 = new int[length2];
        for (int length3 = bArr.length - 1; length3 >= 0; length3--) {
            int i7 = length3 / 4;
            iArr2[i7] = (iArr2[i7] << 8) + (bArr[length3] & w0.f144910d);
        }
        int[] iArr3 = new int[44];
        this._S = iArr3;
        iArr3[0] = P32;
        int i8 = 1;
        while (true) {
            iArr = this._S;
            if (i8 >= iArr.length) {
                break;
            }
            iArr[i8] = iArr[i8 - 1] + Q32;
            i8++;
        }
        int length4 = length2 > iArr.length ? length2 * 3 : iArr.length * 3;
        int length5 = 0;
        int iRotateLeft = 0;
        int iRotateLeft2 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < length4; i10++) {
            int[] iArr4 = this._S;
            iRotateLeft = rotateLeft(iArr4[length5] + iRotateLeft + iRotateLeft2, 3);
            iArr4[length5] = iRotateLeft;
            iRotateLeft2 = rotateLeft(iArr2[i9] + iRotateLeft + iRotateLeft2, iRotateLeft2 + iRotateLeft);
            iArr2[i9] = iRotateLeft2;
            length5 = (length5 + 1) % this._S.length;
            i9 = (i9 + 1) % length2;
        }
    }

    private void wordToBytes(int i7, byte[] bArr, int i8) {
        for (int i9 = 0; i9 < 4; i9++) {
            bArr[i9 + i8] = (byte) i7;
            i7 >>>= 8;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "RC6";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.forEncryption = z7;
            setKey(((KeyParameter) cipherParameters).getKey());
        } else {
            throw new IllegalArgumentException("invalid parameter passed to RC6 init - " + cipherParameters.getClass().getName());
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int blockSize = getBlockSize();
        if (this._S == null) {
            throw new IllegalStateException("RC6 engine not initialised");
        }
        if (i7 + blockSize > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (blockSize + i8 <= bArr2.length) {
            return this.forEncryption ? encryptBlock(bArr, i7, bArr2, i8) : decryptBlock(bArr, i7, bArr2, i8);
        }
        throw new OutputLengthException("output buffer too short");
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
