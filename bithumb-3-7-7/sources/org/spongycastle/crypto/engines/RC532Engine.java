package org.spongycastle.crypto.engines;

import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.RC5Parameters;

/* JADX INFO: loaded from: classes6.dex */
public class RC532Engine implements BlockCipher {
    private static final int P32 = -1209970333;
    private static final int Q32 = -1640531527;
    private boolean forEncryption;
    private int _noRounds = 12;
    private int[] _S = null;

    private int bytesToWord(byte[] bArr, int i7) {
        return ((bArr[i7 + 3] & w0.f144910d) << 24) | (bArr[i7] & w0.f144910d) | ((bArr[i7 + 1] & w0.f144910d) << 8) | ((bArr[i7 + 2] & w0.f144910d) << 16);
    }

    private int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToWord = bytesToWord(bArr, i7);
        int iBytesToWord2 = bytesToWord(bArr, i7 + 4);
        for (int i9 = this._noRounds; i9 >= 1; i9--) {
            int i10 = i9 * 2;
            iBytesToWord2 = rotateRight(iBytesToWord2 - this._S[i10 + 1], iBytesToWord) ^ iBytesToWord;
            iBytesToWord = rotateRight(iBytesToWord - this._S[i10], iBytesToWord2) ^ iBytesToWord2;
        }
        wordToBytes(iBytesToWord - this._S[0], bArr2, i8);
        wordToBytes(iBytesToWord2 - this._S[1], bArr2, i8 + 4);
        return 8;
    }

    private int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToWord = bytesToWord(bArr, i7) + this._S[0];
        int iBytesToWord2 = bytesToWord(bArr, i7 + 4) + this._S[1];
        for (int i9 = 1; i9 <= this._noRounds; i9++) {
            int i10 = i9 * 2;
            iBytesToWord = rotateLeft(iBytesToWord ^ iBytesToWord2, iBytesToWord2) + this._S[i10];
            iBytesToWord2 = rotateLeft(iBytesToWord2 ^ iBytesToWord, iBytesToWord) + this._S[i10 + 1];
        }
        wordToBytes(iBytesToWord, bArr2, i8);
        wordToBytes(iBytesToWord2, bArr2, i8 + 4);
        return 8;
    }

    private int rotateLeft(int i7, int i8) {
        int i9 = i8 & 31;
        return (i7 >>> (32 - i9)) | (i7 << i9);
    }

    private int rotateRight(int i7, int i8) {
        int i9 = i8 & 31;
        return (i7 << (32 - i9)) | (i7 >>> i9);
    }

    private void setKey(byte[] bArr) {
        int[] iArr;
        int length = (bArr.length + 3) / 4;
        int[] iArr2 = new int[length];
        for (int i7 = 0; i7 != bArr.length; i7++) {
            int i8 = i7 / 4;
            iArr2[i8] = iArr2[i8] + ((bArr[i7] & w0.f144910d) << ((i7 % 4) * 8));
        }
        int[] iArr3 = new int[(this._noRounds + 1) * 2];
        this._S = iArr3;
        iArr3[0] = P32;
        int i9 = 1;
        while (true) {
            iArr = this._S;
            if (i9 >= iArr.length) {
                break;
            }
            iArr[i9] = iArr[i9 - 1] + Q32;
            i9++;
        }
        int length2 = length > iArr.length ? length * 3 : iArr.length * 3;
        int length3 = 0;
        int iRotateLeft = 0;
        int iRotateLeft2 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length2; i11++) {
            int[] iArr4 = this._S;
            iRotateLeft = rotateLeft(iArr4[length3] + iRotateLeft + iRotateLeft2, 3);
            iArr4[length3] = iRotateLeft;
            iRotateLeft2 = rotateLeft(iArr2[i10] + iRotateLeft + iRotateLeft2, iRotateLeft2 + iRotateLeft);
            iArr2[i10] = iRotateLeft2;
            length3 = (length3 + 1) % this._S.length;
            i10 = (i10 + 1) % length;
        }
    }

    private void wordToBytes(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) i7;
        bArr[i8 + 1] = (byte) (i7 >> 8);
        bArr[i8 + 2] = (byte) (i7 >> 16);
        bArr[i8 + 3] = (byte) (i7 >> 24);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "RC5-32";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof RC5Parameters) {
            RC5Parameters rC5Parameters = (RC5Parameters) cipherParameters;
            this._noRounds = rC5Parameters.getRounds();
            setKey(rC5Parameters.getKey());
        } else {
            if (!(cipherParameters instanceof KeyParameter)) {
                throw new IllegalArgumentException("invalid parameter passed to RC532 init - " + cipherParameters.getClass().getName());
            }
            setKey(((KeyParameter) cipherParameters).getKey());
        }
        this.forEncryption = z7;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        return this.forEncryption ? encryptBlock(bArr, i7, bArr2, i8) : decryptBlock(bArr, i7, bArr2, i8);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
