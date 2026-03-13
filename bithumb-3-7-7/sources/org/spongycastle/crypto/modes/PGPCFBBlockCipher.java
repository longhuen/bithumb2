package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes6.dex */
public class PGPCFBBlockCipher implements BlockCipher {
    private byte[] FR;
    private byte[] FRE;
    private byte[] IV;
    private int blockSize;
    private BlockCipher cipher;
    private int count;
    private boolean forEncryption;
    private boolean inlineIv;
    private byte[] tmp;

    public PGPCFBBlockCipher(BlockCipher blockCipher, boolean z7) {
        this.cipher = blockCipher;
        this.inlineIv = z7;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        this.IV = new byte[blockSize];
        this.FR = new byte[blockSize];
        this.FRE = new byte[blockSize];
        this.tmp = new byte[blockSize];
    }

    private int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        int i9 = this.blockSize;
        if (i7 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i9 + i8 > bArr2.length) {
            throw new DataLengthException("output buffer too short");
        }
        int i10 = 0;
        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
        for (int i11 = 0; i11 < this.blockSize; i11++) {
            bArr2[i8 + i11] = encryptByte(bArr[i7 + i11], i11);
        }
        while (true) {
            int i12 = this.blockSize;
            if (i10 >= i12) {
                return i12;
            }
            this.FR[i10] = bArr[i7 + i10];
            i10++;
        }
    }

    private int decryptBlockWithIV(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        int i9;
        int i10 = this.blockSize;
        if (i7 + i10 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i8 + i10 > bArr2.length) {
            throw new DataLengthException("output buffer too short");
        }
        int i11 = this.count;
        if (i11 == 0) {
            for (int i12 = 0; i12 < this.blockSize; i12++) {
                this.FR[i12] = bArr[i7 + i12];
            }
            this.cipher.processBlock(this.FR, 0, this.FRE, 0);
            this.count += this.blockSize;
            return 0;
        }
        if (i11 != i10) {
            if (i11 >= i10 + 2) {
                System.arraycopy(bArr, i7, this.tmp, 0, i10);
                bArr2[i8] = encryptByte(this.tmp[0], this.blockSize - 2);
                bArr2[i8 + 1] = encryptByte(this.tmp[1], this.blockSize - 1);
                System.arraycopy(this.tmp, 0, this.FR, this.blockSize - 2, 2);
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                int i13 = 0;
                while (true) {
                    i9 = this.blockSize;
                    if (i13 >= i9 - 2) {
                        break;
                    }
                    bArr2[i8 + i13 + 2] = encryptByte(this.tmp[i13 + 2], i13);
                    i13++;
                }
                System.arraycopy(this.tmp, 2, this.FR, 0, i9 - 2);
            }
            return this.blockSize;
        }
        System.arraycopy(bArr, i7, this.tmp, 0, i10);
        byte[] bArr3 = this.FR;
        System.arraycopy(bArr3, 2, bArr3, 0, this.blockSize - 2);
        byte[] bArr4 = this.FR;
        int i14 = this.blockSize;
        byte[] bArr5 = this.tmp;
        bArr4[i14 - 2] = bArr5[0];
        bArr4[i14 - 1] = bArr5[1];
        this.cipher.processBlock(bArr4, 0, this.FRE, 0);
        int i15 = 0;
        while (true) {
            int i16 = this.blockSize;
            if (i15 >= i16 - 2) {
                System.arraycopy(this.tmp, 2, this.FR, 0, i16 - 2);
                this.count += 2;
                return this.blockSize - 2;
            }
            bArr2[i8 + i15] = encryptByte(this.tmp[i15 + 2], i15);
            i15++;
        }
    }

    private int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        int i9 = this.blockSize;
        if (i7 + i9 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i9 + i8 > bArr2.length) {
            throw new DataLengthException("output buffer too short");
        }
        int i10 = 0;
        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
        for (int i11 = 0; i11 < this.blockSize; i11++) {
            bArr2[i8 + i11] = encryptByte(bArr[i7 + i11], i11);
        }
        while (true) {
            int i12 = this.blockSize;
            if (i10 >= i12) {
                return i12;
            }
            this.FR[i10] = bArr2[i8 + i10];
            i10++;
        }
    }

    private int encryptBlockWithIV(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        int i9;
        int i10;
        int i11 = this.blockSize;
        if (i7 + i11 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        int i12 = this.count;
        if (i12 != 0) {
            if (i12 >= i11 + 2) {
                if (i11 + i8 > bArr2.length) {
                    throw new DataLengthException("output buffer too short");
                }
                this.cipher.processBlock(this.FR, 0, this.FRE, 0);
                int i13 = 0;
                while (true) {
                    i9 = this.blockSize;
                    if (i13 >= i9) {
                        break;
                    }
                    bArr2[i8 + i13] = encryptByte(bArr[i7 + i13], i13);
                    i13++;
                }
                System.arraycopy(bArr2, i8, this.FR, 0, i9);
            }
            return this.blockSize;
        }
        if ((i11 * 2) + i8 + 2 > bArr2.length) {
            throw new DataLengthException("output buffer too short");
        }
        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
        int i14 = 0;
        while (true) {
            i10 = this.blockSize;
            if (i14 >= i10) {
                break;
            }
            bArr2[i8 + i14] = encryptByte(this.IV[i14], i14);
            i14++;
        }
        System.arraycopy(bArr2, i8, this.FR, 0, i10);
        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
        int i15 = this.blockSize;
        bArr2[i8 + i15] = encryptByte(this.IV[i15 - 2], 0);
        int i16 = this.blockSize;
        bArr2[i8 + i16 + 1] = encryptByte(this.IV[i16 - 1], 1);
        System.arraycopy(bArr2, i8 + 2, this.FR, 0, this.blockSize);
        this.cipher.processBlock(this.FR, 0, this.FRE, 0);
        int i17 = 0;
        while (true) {
            int i18 = this.blockSize;
            if (i17 >= i18) {
                System.arraycopy(bArr2, i8 + i18 + 2, this.FR, 0, i18);
                int i19 = this.count;
                int i20 = this.blockSize;
                this.count = i19 + (i20 * 2) + 2;
                return (i20 * 2) + 2;
            }
            bArr2[i18 + i8 + 2 + i17] = encryptByte(bArr[i7 + i17], i17);
            i17++;
        }
    }

    private byte encryptByte(byte b7, int i7) {
        return (byte) (b7 ^ this.FRE[i7]);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        if (this.inlineIv) {
            return this.cipher.getAlgorithmName() + "/PGPCFBwithIV";
        }
        return this.cipher.getAlgorithmName() + "/PGPCFB";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.forEncryption = z7;
        if (!(cipherParameters instanceof ParametersWithIV)) {
            reset();
            this.cipher.init(true, cipherParameters);
            return;
        }
        ParametersWithIV parametersWithIV = (ParametersWithIV) cipherParameters;
        byte[] iv = parametersWithIV.getIV();
        int length = iv.length;
        byte[] bArr = this.IV;
        if (length < bArr.length) {
            System.arraycopy(iv, 0, bArr, bArr.length - iv.length, iv.length);
            int i7 = 0;
            while (true) {
                byte[] bArr2 = this.IV;
                if (i7 >= bArr2.length - iv.length) {
                    break;
                }
                bArr2[i7] = 0;
                i7++;
            }
        } else {
            System.arraycopy(iv, 0, bArr, 0, bArr.length);
        }
        reset();
        this.cipher.init(true, parametersWithIV.getParameters());
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        return this.inlineIv ? this.forEncryption ? encryptBlockWithIV(bArr, i7, bArr2, i8) : decryptBlockWithIV(bArr, i7, bArr2, i8) : this.forEncryption ? encryptBlock(bArr, i7, bArr2, i8) : decryptBlock(bArr, i7, bArr2, i8);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
        this.count = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr = this.FR;
            if (i7 == bArr.length) {
                this.cipher.reset();
                return;
            }
            if (this.inlineIv) {
                bArr[i7] = 0;
            } else {
                bArr[i7] = this.IV[i7];
            }
            i7++;
        }
    }
}
