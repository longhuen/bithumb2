package org.spongycastle.crypto.engines;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.OutputLengthException;
import org.spongycastle.crypto.params.KeyParameter;

/* JADX INFO: loaded from: classes6.dex */
public class Shacal2Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 32;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private static final int[] f154268K = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};
    private static final int ROUNDS = 64;
    private boolean forEncryption = false;
    private int[] workingKey = null;

    private void byteBlockToInts(byte[] bArr, int[] iArr, int i7, int i8) {
        while (i8 < 8) {
            int i9 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24);
            int i10 = i7 + 3;
            int i11 = ((bArr[i7 + 2] & 255) << 8) | i9;
            i7 += 4;
            iArr[i8] = i11 | (bArr[i10] & 255);
            i8++;
        }
    }

    private void bytes2ints(byte[] bArr, int[] iArr, int i7, int i8) {
        while (i8 < bArr.length / 4) {
            int i9 = ((bArr[i7 + 1] & 255) << 16) | ((bArr[i7] & 255) << 24);
            int i10 = i7 + 3;
            int i11 = i9 | ((bArr[i7 + 2] & 255) << 8);
            i7 += 4;
            iArr[i8] = i11 | (bArr[i10] & 255);
            i8++;
        }
    }

    private void decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int[] iArr = new int[8];
        byteBlockToInts(bArr, iArr, i7, 0);
        for (int i9 = 63; i9 > -1; i9--) {
            int i10 = iArr[0];
            int i11 = iArr[1];
            int i12 = iArr[2];
            int i13 = iArr[3];
            int i14 = (i10 - ((((i11 >>> 2) | (i11 << (-2))) ^ ((i11 >>> 13) | (i11 << (-13)))) ^ ((i11 >>> 22) | (i11 << (-22))))) - (((i11 & i12) ^ (i11 & i13)) ^ (i12 & i13));
            iArr[0] = i11;
            iArr[1] = i12;
            iArr[2] = i13;
            iArr[3] = iArr[4] - i14;
            int i15 = iArr[5];
            iArr[4] = i15;
            int i16 = iArr[6];
            iArr[5] = i16;
            int i17 = iArr[7];
            iArr[6] = i17;
            iArr[7] = (((i14 - f154268K[i9]) - this.workingKey[i9]) - ((((i15 >>> 6) | (i15 << (-6))) ^ ((i15 >>> 11) | (i15 << (-11)))) ^ ((i15 >>> 25) | (i15 << (-25))))) - ((i15 & i16) ^ ((~i15) & i17));
        }
        ints2bytes(iArr, bArr2, i8);
    }

    private void encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) {
        int[] iArr = new int[8];
        byteBlockToInts(bArr, iArr, i7, 0);
        for (int i9 = 0; i9 < 64; i9++) {
            int i10 = iArr[4];
            int i11 = iArr[5];
            int i12 = ~i10;
            int i13 = iArr[6];
            int i14 = ((((i10 >>> 6) | (i10 << (-6))) ^ ((i10 >>> 11) | (i10 << (-11)))) ^ ((i10 >>> 25) | (i10 << (-25)))) + ((i10 & i11) ^ (i12 & i13)) + iArr[7] + f154268K[i9] + this.workingKey[i9];
            iArr[7] = i13;
            iArr[6] = i11;
            iArr[5] = i10;
            iArr[4] = iArr[3] + i14;
            int i15 = iArr[2];
            iArr[3] = i15;
            int i16 = iArr[1];
            iArr[2] = i16;
            int i17 = iArr[0];
            iArr[1] = i17;
            iArr[0] = i14 + ((((i17 >>> 2) | (i17 << (-2))) ^ ((i17 >>> 13) | (i17 << (-13)))) ^ ((i17 >>> 22) | (i17 << (-22)))) + (((i17 & i15) ^ (i17 & i16)) ^ (i16 & i15));
        }
        ints2bytes(iArr, bArr2, i8);
    }

    private void ints2bytes(int[] iArr, byte[] bArr, int i7) {
        for (int i8 : iArr) {
            bArr[i7] = (byte) (i8 >>> 24);
            bArr[i7 + 1] = (byte) (i8 >>> 16);
            int i9 = i7 + 3;
            bArr[i7 + 2] = (byte) (i8 >>> 8);
            i7 += 4;
            bArr[i9] = (byte) i8;
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return "Shacal2";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return 32;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) throws IllegalArgumentException {
        if (!(cipherParameters instanceof KeyParameter)) {
            throw new IllegalArgumentException("only simple KeyParameter expected.");
        }
        this.forEncryption = z7;
        this.workingKey = new int[64];
        setKey(((KeyParameter) cipherParameters).getKey());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        if (this.workingKey == null) {
            throw new IllegalStateException("Shacal2 not initialised");
        }
        if (i7 + 32 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + 32 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (this.forEncryption) {
            encryptBlock(bArr, i7, bArr2, i8);
            return 32;
        }
        decryptBlock(bArr, i7, bArr2, i8);
        return 32;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
    }

    public void setKey(byte[] bArr) {
        if (bArr.length != 0 && bArr.length <= 64) {
            if (bArr.length >= 16 && bArr.length % 8 == 0) {
                bytes2ints(bArr, this.workingKey, 0, 0);
                for (int i7 = 16; i7 < 64; i7++) {
                    int[] iArr = this.workingKey;
                    int i8 = iArr[i7 - 2];
                    int i9 = ((i8 >>> 10) ^ (((i8 >>> 17) | (i8 << (-17))) ^ ((i8 >>> 19) | (i8 << (-19))))) + iArr[i7 - 7];
                    int i10 = iArr[i7 - 15];
                    iArr[i7] = i9 + ((i10 >>> 3) ^ (((i10 >>> 7) | (i10 << (-7))) ^ ((i10 >>> 18) | (i10 << (-18))))) + iArr[i7 - 16];
                }
                return;
            }
        }
        throw new IllegalArgumentException("Shacal2-key must be 16 - 64 bytes and multiple of 8");
    }
}
