package org.spongycastle.crypto.engines;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public class XTEAEngine implements BlockCipher {
    private static final int block_size = 8;
    private static final int delta = -1640531527;
    private static final int rounds = 32;
    private boolean _forEncryption;
    private int[] _S = new int[4];
    private int[] _sum0 = new int[32];
    private int[] _sum1 = new int[32];
    private boolean _initialised = false;

    private int bytesToInt(byte[] bArr, int i7) {
        int i8 = ((bArr[i7 + 1] & w0.f144910d) << 16) | (bArr[i7] << oms_ab.f122600i);
        return (bArr[i7 + 3] & w0.f144910d) | i8 | ((bArr[i7 + 2] & w0.f144910d) << 8);
    }

    private int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToInt = bytesToInt(bArr, i7);
        int iBytesToInt2 = bytesToInt(bArr, i7 + 4);
        for (int i9 = 31; i9 >= 0; i9--) {
            iBytesToInt2 -= (((iBytesToInt << 4) ^ (iBytesToInt >>> 5)) + iBytesToInt) ^ this._sum1[i9];
            iBytesToInt -= (((iBytesToInt2 << 4) ^ (iBytesToInt2 >>> 5)) + iBytesToInt2) ^ this._sum0[i9];
        }
        unpackInt(iBytesToInt, bArr2, i8);
        unpackInt(iBytesToInt2, bArr2, i8 + 4);
        return 8;
    }

    private int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToInt = bytesToInt(bArr, i7);
        int iBytesToInt2 = bytesToInt(bArr, i7 + 4);
        for (int i9 = 0; i9 < 32; i9++) {
            iBytesToInt += (((iBytesToInt2 << 4) ^ (iBytesToInt2 >>> 5)) + iBytesToInt2) ^ this._sum0[i9];
            iBytesToInt2 += (((iBytesToInt << 4) ^ (iBytesToInt >>> 5)) + iBytesToInt) ^ this._sum1[i9];
        }
        unpackInt(iBytesToInt, bArr2, i8);
        unpackInt(iBytesToInt2, bArr2, i8 + 4);
        return 8;
    }

    private void setKey(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("Key size must be 128 bits.");
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < 4) {
            this._S[i7] = bytesToInt(bArr, i8);
            i7++;
            i8 += 4;
        }
        int i9 = 0;
        for (int i10 = 0; i10 < 32; i10++) {
            int[] iArr = this._sum0;
            int[] iArr2 = this._S;
            iArr[i10] = iArr2[i9 & 3] + i9;
            i9 -= 1640531527;
            this._sum1[i10] = iArr2[(i9 >>> 11) & 3] + i9;
        }
    }

    private void unpackInt(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) (i7 >>> 24);
        bArr[i8 + 1] = (byte) (i7 >>> 16);
        bArr[i8 + 2] = (byte) (i7 >>> 8);
        bArr[i8 + 3] = (byte) i7;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "XTEA";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) {
        if (cipherParameters instanceof KeyParameter) {
            this._forEncryption = z7;
            this._initialised = true;
            setKey(((KeyParameter) cipherParameters).getKey());
        } else {
            throw new IllegalArgumentException("invalid parameter passed to TEA init - " + cipherParameters.getClass().getName());
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        if (!this._initialised) {
            throw new IllegalStateException(getAlgorithmName() + " not initialised");
        }
        if (i7 + 8 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 8 <= bArr2.length) {
            return this._forEncryption ? encryptBlock(bArr, i7, bArr2, i8) : decryptBlock(bArr, i7, bArr2, i8);
        }
        throw new OutputLengthException("output buffer too short");
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }
}
