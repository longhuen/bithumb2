package org.spongycastle.crypto;

/* JADX INFO: loaded from: classes6.dex */
public class BufferedAsymmetricBlockCipher {
    protected byte[] buf;
    protected int bufOff;
    private final AsymmetricBlockCipher cipher;

    public BufferedAsymmetricBlockCipher(AsymmetricBlockCipher asymmetricBlockCipher) {
        this.cipher = asymmetricBlockCipher;
    }

    public byte[] doFinal() throws InvalidCipherTextException {
        byte[] bArrProcessBlock = this.cipher.processBlock(this.buf, 0, this.bufOff);
        reset();
        return bArrProcessBlock;
    }

    public int getBufferPosition() {
        return this.bufOff;
    }

    public int getInputBlockSize() {
        return this.cipher.getInputBlockSize();
    }

    public int getOutputBlockSize() {
        return this.cipher.getOutputBlockSize();
    }

    public AsymmetricBlockCipher getUnderlyingCipher() {
        return this.cipher;
    }

    public void init(boolean z7, CipherParameters cipherParameters) {
        reset();
        this.cipher.init(z7, cipherParameters);
        this.buf = new byte[this.cipher.getInputBlockSize() + (z7 ? 1 : 0)];
        this.bufOff = 0;
    }

    public void processByte(byte b7) {
        int i7 = this.bufOff;
        byte[] bArr = this.buf;
        if (i7 >= bArr.length) {
            throw new DataLengthException("attempt to process message too long for cipher");
        }
        this.bufOff = i7 + 1;
        bArr[i7] = b7;
    }

    public void processBytes(byte[] bArr, int i7, int i8) {
        if (i8 == 0) {
            return;
        }
        if (i8 < 0) {
            throw new IllegalArgumentException("Can't have a negative input length!");
        }
        int i9 = this.bufOff;
        int i10 = i9 + i8;
        byte[] bArr2 = this.buf;
        if (i10 > bArr2.length) {
            throw new DataLengthException("attempt to process message too long for cipher");
        }
        System.arraycopy(bArr, i7, bArr2, i9, i8);
        this.bufOff += i8;
    }

    public void reset() {
        if (this.buf != null) {
            int i7 = 0;
            while (true) {
                byte[] bArr = this.buf;
                if (i7 >= bArr.length) {
                    break;
                }
                bArr[i7] = 0;
                i7++;
            }
        }
        this.bufOff = 0;
    }
}
