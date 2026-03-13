package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public class BufferedBlockCipher {
    protected byte[] buf;
    protected int bufOff;
    protected BlockCipher cipher;
    protected boolean forEncryption;
    protected boolean partialBlockOkay;
    protected boolean pgpCFB;

    protected BufferedBlockCipher() {
    }

    public int doFinal(byte[] bArr, int i7) throws IllegalStateException, InvalidCipherTextException, DataLengthException {
        try {
            int i8 = this.bufOff;
            if (i7 + i8 > bArr.length) {
                throw new OutputLengthException("output buffer too short for doFinal()");
            }
            int i9 = 0;
            if (i8 != 0) {
                if (!this.partialBlockOkay) {
                    throw new DataLengthException("data not block size aligned");
                }
                BlockCipher blockCipher = this.cipher;
                byte[] bArr2 = this.buf;
                blockCipher.processBlock(bArr2, 0, bArr2, 0);
                int i10 = this.bufOff;
                this.bufOff = 0;
                System.arraycopy(this.buf, 0, bArr, i7, i10);
                i9 = i10;
            }
            reset();
            return i9;
        } catch (Throwable th) {
            reset();
            throw th;
        }
    }

    public int getBlockSize() {
        return this.cipher.getBlockSize();
    }

    public int getOutputSize(int i7) {
        return i7 + this.bufOff;
    }

    public BlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    public int getUpdateOutputSize(int i7) {
        int i8 = i7 + this.bufOff;
        int length = (this.pgpCFB && this.forEncryption) ? (i8 % this.buf.length) - (this.cipher.getBlockSize() + 2) : i8 % this.buf.length;
        return i8 - length;
    }

    public void init(boolean z7, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.forEncryption = z7;
        reset();
        this.cipher.init(z7, cipherParameters);
    }

    public int processByte(byte b7, byte[] bArr, int i7) throws IllegalStateException, DataLengthException {
        byte[] bArr2 = this.buf;
        int i8 = this.bufOff;
        int i9 = i8 + 1;
        this.bufOff = i9;
        bArr2[i8] = b7;
        if (i9 != bArr2.length) {
            return 0;
        }
        int iProcessBlock = this.cipher.processBlock(bArr2, 0, bArr, i7);
        this.bufOff = 0;
        return iProcessBlock;
    }

    public int processBytes(byte[] bArr, int i7, int i8, byte[] bArr2, int i9) throws IllegalStateException, DataLengthException {
        int iProcessBlock;
        if (i8 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int blockSize = getBlockSize();
        int updateOutputSize = getUpdateOutputSize(i8);
        if (updateOutputSize > 0 && updateOutputSize + i9 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        byte[] bArr3 = this.buf;
        int length = bArr3.length;
        int i10 = this.bufOff;
        int i11 = length - i10;
        if (i8 > i11) {
            System.arraycopy(bArr, i7, bArr3, i10, i11);
            iProcessBlock = this.cipher.processBlock(this.buf, 0, bArr2, i9);
            this.bufOff = 0;
            i8 -= i11;
            i7 += i11;
            while (i8 > this.buf.length) {
                iProcessBlock += this.cipher.processBlock(bArr, i7, bArr2, i9 + iProcessBlock);
                i8 -= blockSize;
                i7 += blockSize;
            }
        } else {
            iProcessBlock = 0;
        }
        System.arraycopy(bArr, i7, this.buf, this.bufOff, i8);
        int i12 = this.bufOff + i8;
        this.bufOff = i12;
        byte[] bArr4 = this.buf;
        if (i12 != bArr4.length) {
            return iProcessBlock;
        }
        int iProcessBlock2 = iProcessBlock + this.cipher.processBlock(bArr4, 0, bArr2, i9 + iProcessBlock);
        this.bufOff = 0;
        return iProcessBlock2;
    }

    public void reset() {
        int i7 = 0;
        while (true) {
            byte[] bArr = this.buf;
            if (i7 >= bArr.length) {
                this.bufOff = 0;
                this.cipher.reset();
                return;
            } else {
                bArr[i7] = 0;
                i7++;
            }
        }
    }

    public BufferedBlockCipher(BlockCipher blockCipher) {
        this.cipher = blockCipher;
        this.buf = new byte[blockCipher.getBlockSize()];
        boolean z7 = false;
        this.bufOff = 0;
        String algorithmName = blockCipher.getAlgorithmName();
        int iIndexOf = algorithmName.indexOf(47) + 1;
        boolean z8 = iIndexOf > 0 && algorithmName.startsWith("PGP", iIndexOf);
        this.pgpCFB = z8;
        if (z8 || (blockCipher instanceof StreamCipher)) {
            this.partialBlockOkay = true;
            return;
        }
        if (iIndexOf > 0 && algorithmName.startsWith("OpenPGP", iIndexOf)) {
            z7 = true;
        }
        this.partialBlockOkay = z7;
    }
}
