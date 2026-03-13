package org.spongycastle.crypto.engines;

import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.params.RC5Parameters;

/* JADX INFO: loaded from: classes6.dex */
public class RC564Engine implements BlockCipher {
    private static final long P64 = -5196783011329398165L;
    private static final long Q64 = -7046029254386353131L;
    private static final int bytesPerWord = 8;
    private static final int wordSize = 64;
    private boolean forEncryption;
    private int _noRounds = 12;
    private long[] _S = null;

    private long bytesToWord(byte[] bArr, int i7) {
        long j7 = 0;
        for (int i8 = 7; i8 >= 0; i8--) {
            j7 = (j7 << 8) + ((long) (bArr[i8 + i7] & w0.f144910d));
        }
        return j7;
    }

    private int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        long jBytesToWord = bytesToWord(bArr, i7);
        long jBytesToWord2 = bytesToWord(bArr, i7 + 8);
        for (int i9 = this._noRounds; i9 >= 1; i9--) {
            int i10 = i9 * 2;
            jBytesToWord2 = rotateRight(jBytesToWord2 - this._S[i10 + 1], jBytesToWord) ^ jBytesToWord;
            jBytesToWord = rotateRight(jBytesToWord - this._S[i10], jBytesToWord2) ^ jBytesToWord2;
        }
        wordToBytes(jBytesToWord - this._S[0], bArr2, i8);
        wordToBytes(jBytesToWord2 - this._S[1], bArr2, i8 + 8);
        return 16;
    }

    private int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        long jBytesToWord = bytesToWord(bArr, i7) + this._S[0];
        long jBytesToWord2 = bytesToWord(bArr, i7 + 8) + this._S[1];
        for (int i9 = 1; i9 <= this._noRounds; i9++) {
            int i10 = i9 * 2;
            jBytesToWord = rotateLeft(jBytesToWord ^ jBytesToWord2, jBytesToWord2) + this._S[i10];
            jBytesToWord2 = rotateLeft(jBytesToWord2 ^ jBytesToWord, jBytesToWord) + this._S[i10 + 1];
        }
        wordToBytes(jBytesToWord, bArr2, i8);
        wordToBytes(jBytesToWord2, bArr2, i8 + 8);
        return 16;
    }

    private long rotateLeft(long j7, long j8) {
        long j9 = j8 & 63;
        return (j7 >>> ((int) (64 - j9))) | (j7 << ((int) j9));
    }

    private long rotateRight(long j7, long j8) {
        long j9 = j8 & 63;
        return (j7 << ((int) (64 - j9))) | (j7 >>> ((int) j9));
    }

    private void setKey(byte[] bArr) {
        long[] jArr;
        int length = (bArr.length + 7) / 8;
        long[] jArr2 = new long[length];
        for (int i7 = 0; i7 != bArr.length; i7++) {
            int i8 = i7 / 8;
            jArr2[i8] = jArr2[i8] + (((long) (bArr[i7] & w0.f144910d)) << ((i7 % 8) * 8));
        }
        long[] jArr3 = new long[(this._noRounds + 1) * 2];
        this._S = jArr3;
        jArr3[0] = -5196783011329398165L;
        int i9 = 1;
        while (true) {
            jArr = this._S;
            if (i9 >= jArr.length) {
                break;
            }
            jArr[i9] = jArr[i9 - 1] + Q64;
            i9++;
        }
        int length2 = length > jArr.length ? length * 3 : jArr.length * 3;
        long jRotateLeft = 0;
        long jRotateLeft2 = 0;
        int length3 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < length2; i11++) {
            long[] jArr4 = this._S;
            jRotateLeft = rotateLeft(jArr4[length3] + jRotateLeft + jRotateLeft2, 3L);
            jArr4[length3] = jRotateLeft;
            jRotateLeft2 = rotateLeft(jArr2[i10] + jRotateLeft + jRotateLeft2, jRotateLeft2 + jRotateLeft);
            jArr2[i10] = jRotateLeft2;
            length3 = (length3 + 1) % this._S.length;
            i10 = (i10 + 1) % length;
        }
    }

    private void wordToBytes(long j7, byte[] bArr, int i7) {
        for (int i8 = 0; i8 < 8; i8++) {
            bArr[i8 + i7] = (byte) j7;
            j7 >>>= 8;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "RC5-64";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 16;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (!(cipherParameters instanceof RC5Parameters)) {
            throw new IllegalArgumentException("invalid parameter passed to RC564 init - " + cipherParameters.getClass().getName());
        }
        RC5Parameters rC5Parameters = (RC5Parameters) cipherParameters;
        this.forEncryption = z7;
        this._noRounds = rC5Parameters.getRounds();
        setKey(rC5Parameters.getKey());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        return this.forEncryption ? encryptBlock(bArr, i7, bArr2, i8) : decryptBlock(bArr, i7, bArr2, i8);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
