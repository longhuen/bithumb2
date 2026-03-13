package org.spongycastle.crypto.engines;

import androidx.core.view.T;
import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public class IDEAEngine implements BlockCipher {
    private static final int BASE = 65537;
    protected static final int BLOCK_SIZE = 8;
    private static final int MASK = 65535;
    private int[] workingKey = null;

    private int bytesToWord(byte[] bArr, int i7) {
        return ((bArr[i7] << 8) & T.f19215f) + (bArr[i7 + 1] & w0.f144910d);
    }

    private int[] expandKey(byte[] bArr) {
        int i7;
        int[] iArr = new int[52];
        int i8 = 0;
        if (bArr.length < 16) {
            byte[] bArr2 = new byte[16];
            System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
            bArr = bArr2;
        }
        while (true) {
            if (i8 >= 8) {
                break;
            }
            iArr[i8] = bytesToWord(bArr, i8 * 2);
            i8++;
        }
        for (i7 = 8; i7 < 52; i7++) {
            int i9 = i7 & 7;
            if (i9 < 6) {
                iArr[i7] = (((iArr[i7 - 7] & 127) << 9) | (iArr[i7 - 6] >> 7)) & 65535;
            } else if (i9 == 6) {
                iArr[i7] = (((iArr[i7 - 7] & 127) << 9) | (iArr[i7 - 14] >> 7)) & 65535;
            } else {
                iArr[i7] = (((iArr[i7 - 15] & 127) << 9) | (iArr[i7 - 14] >> 7)) & 65535;
            }
        }
        return iArr;
    }

    private int[] generateWorkingKey(boolean z7, byte[] bArr) {
        return z7 ? expandKey(bArr) : invertKey(expandKey(bArr));
    }

    private void ideaFunc(int[] iArr, byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToWord = bytesToWord(bArr, i7);
        int iBytesToWord2 = bytesToWord(bArr, i7 + 2);
        int iBytesToWord3 = bytesToWord(bArr, i7 + 4);
        int iBytesToWord4 = bytesToWord(bArr, i7 + 6);
        int i9 = 0;
        int i10 = iBytesToWord3;
        int i11 = iBytesToWord2;
        int i12 = iBytesToWord;
        int i13 = 0;
        while (i9 < 8) {
            int iMul = mul(i12, iArr[i13]);
            int i14 = (i11 + iArr[i13 + 1]) & 65535;
            int i15 = (i10 + iArr[i13 + 2]) & 65535;
            int iMul2 = mul(iBytesToWord4, iArr[i13 + 3]);
            int i16 = i13 + 5;
            int iMul3 = mul(i15 ^ iMul, iArr[i13 + 4]);
            i13 += 6;
            int iMul4 = mul(((i14 ^ iMul2) + iMul3) & 65535, iArr[i16]);
            int i17 = 65535 & (iMul3 + iMul4);
            i12 = iMul ^ iMul4;
            iBytesToWord4 = iMul2 ^ i17;
            int i18 = i15 ^ iMul4;
            i9++;
            i10 = i14 ^ i17;
            i11 = i18;
        }
        wordToBytes(mul(i12, iArr[i13]), bArr2, i8);
        wordToBytes(i10 + iArr[i13 + 1], bArr2, i8 + 2);
        wordToBytes(i11 + iArr[i13 + 2], bArr2, i8 + 4);
        wordToBytes(mul(iBytesToWord4, iArr[i13 + 3]), bArr2, i8 + 6);
    }

    private int[] invertKey(int[] iArr) {
        int[] iArr2 = new int[52];
        int iMulInv = mulInv(iArr[0]);
        int iAddInv = addInv(iArr[1]);
        int iAddInv2 = addInv(iArr[2]);
        iArr2[51] = mulInv(iArr[3]);
        iArr2[50] = iAddInv2;
        iArr2[49] = iAddInv;
        int i7 = 48;
        iArr2[48] = iMulInv;
        int i8 = 4;
        for (int i9 = 1; i9 < 8; i9++) {
            int i10 = iArr[i8];
            iArr2[i7 - 1] = iArr[i8 + 1];
            iArr2[i7 - 2] = i10;
            int iMulInv2 = mulInv(iArr[i8 + 2]);
            int iAddInv3 = addInv(iArr[i8 + 3]);
            int i11 = i8 + 5;
            int iAddInv4 = addInv(iArr[i8 + 4]);
            i8 += 6;
            iArr2[i7 - 3] = mulInv(iArr[i11]);
            iArr2[i7 - 4] = iAddInv3;
            iArr2[i7 - 5] = iAddInv4;
            i7 -= 6;
            iArr2[i7] = iMulInv2;
        }
        int i12 = iArr[i8];
        iArr2[i7 - 1] = iArr[i8 + 1];
        iArr2[i7 - 2] = i12;
        int iMulInv3 = mulInv(iArr[i8 + 2]);
        int iAddInv5 = addInv(iArr[i8 + 3]);
        int iAddInv6 = addInv(iArr[i8 + 4]);
        iArr2[i7 - 3] = mulInv(iArr[i8 + 5]);
        iArr2[i7 - 4] = iAddInv6;
        iArr2[i7 - 5] = iAddInv5;
        iArr2[i7 - 6] = iMulInv3;
        return iArr2;
    }

    private int mul(int i7, int i8) {
        int i9;
        if (i7 == 0) {
            i9 = BASE - i8;
        } else if (i8 == 0) {
            i9 = BASE - i7;
        } else {
            int i10 = i7 * i8;
            int i11 = i10 & 65535;
            int i12 = i10 >>> 16;
            i9 = (i11 - i12) + (i11 < i12 ? 1 : 0);
        }
        return i9 & 65535;
    }

    private int mulInv(int i7) {
        if (i7 < 2) {
            return i7;
        }
        int i8 = BASE / i7;
        int i9 = BASE % i7;
        int i10 = 1;
        while (i9 != 1) {
            int i11 = i7 / i9;
            i7 %= i9;
            i10 = (i10 + (i11 * i8)) & 65535;
            if (i7 == 1) {
                return i10;
            }
            int i12 = i9 / i7;
            i9 %= i7;
            i8 = (i8 + (i12 * i10)) & 65535;
        }
        return (1 - i8) & 65535;
    }

    private void wordToBytes(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) (i7 >>> 8);
        bArr[i8 + 1] = (byte) i7;
    }

    int addInv(int i7) {
        return (0 - i7) & 65535;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "IDEA";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this.workingKey = generateWorkingKey(z7, ((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to IDEA init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int[] iArr = this.workingKey;
        if (iArr == null) {
            throw new IllegalStateException("IDEA engine not initialised");
        }
        if (i7 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 8 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        ideaFunc(iArr, bArr, i7, bArr2, i8);
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
