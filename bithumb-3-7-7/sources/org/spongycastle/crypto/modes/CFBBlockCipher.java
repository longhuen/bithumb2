package org.spongycastle.crypto.modes;

import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.StreamBlockCipher;
import org.spongycastle.crypto.params.ParametersWithIV;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class CFBBlockCipher extends StreamBlockCipher {
    private byte[] IV;
    private int blockSize;
    private int byteCount;
    private byte[] cfbOutV;
    private byte[] cfbV;
    private BlockCipher cipher;
    private boolean encrypting;
    private byte[] inBuf;

    public CFBBlockCipher(BlockCipher blockCipher, int i7) {
        super(blockCipher);
        this.cipher = blockCipher;
        this.blockSize = i7 / 8;
        this.IV = new byte[blockCipher.getBlockSize()];
        this.cfbV = new byte[blockCipher.getBlockSize()];
        this.cfbOutV = new byte[blockCipher.getBlockSize()];
        this.inBuf = new byte[this.blockSize];
    }

    private byte decryptByte(byte b7) {
        if (this.byteCount == 0) {
            this.cipher.processBlock(this.cfbV, 0, this.cfbOutV, 0);
        }
        byte[] bArr = this.inBuf;
        int i7 = this.byteCount;
        bArr[i7] = b7;
        byte[] bArr2 = this.cfbOutV;
        int i8 = i7 + 1;
        this.byteCount = i8;
        byte b8 = (byte) (b7 ^ bArr2[i7]);
        int i9 = this.blockSize;
        if (i8 == i9) {
            this.byteCount = 0;
            byte[] bArr3 = this.cfbV;
            System.arraycopy(bArr3, i9, bArr3, 0, bArr3.length - i9);
            byte[] bArr4 = this.inBuf;
            byte[] bArr5 = this.cfbV;
            int length = bArr5.length;
            int i10 = this.blockSize;
            System.arraycopy(bArr4, 0, bArr5, length - i10, i10);
        }
        return b8;
    }

    private byte encryptByte(byte b7) {
        if (this.byteCount == 0) {
            this.cipher.processBlock(this.cfbV, 0, this.cfbOutV, 0);
        }
        byte[] bArr = this.cfbOutV;
        int i7 = this.byteCount;
        byte b8 = (byte) (b7 ^ bArr[i7]);
        byte[] bArr2 = this.inBuf;
        int i8 = i7 + 1;
        this.byteCount = i8;
        bArr2[i7] = b8;
        int i9 = this.blockSize;
        if (i8 == i9) {
            this.byteCount = 0;
            byte[] bArr3 = this.cfbV;
            System.arraycopy(bArr3, i9, bArr3, 0, bArr3.length - i9);
            byte[] bArr4 = this.inBuf;
            byte[] bArr5 = this.cfbV;
            int length = bArr5.length;
            int i10 = this.blockSize;
            System.arraycopy(bArr4, 0, bArr5, length - i10, i10);
        }
        return b8;
    }

    @Override // org.spongycastle.crypto.StreamBlockCipher
    protected byte calculateByte(byte b7) throws IllegalStateException, DataLengthException {
        return this.encrypting ? encryptByte(b7) : decryptByte(b7);
    }

    public int decryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        processBytes(bArr, i7, this.blockSize, bArr2, i8);
        return this.blockSize;
    }

    public int encryptBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        processBytes(bArr, i7, this.blockSize, bArr2, i8);
        return this.blockSize;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/CFB" + (this.blockSize * 8);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.blockSize;
    }

    public byte[] getCurrentIV() {
        return Arrays.clone(this.cfbV);
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.encrypting = z7;
        if (!(cipherParameters instanceof ParametersWithIV)) {
            reset();
            if (cipherParameters != null) {
                this.cipher.init(true, cipherParameters);
                return;
            }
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
        if (parametersWithIV.getParameters() != null) {
            this.cipher.init(true, parametersWithIV.getParameters());
        }
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int processBlock(byte[] bArr, int i7, byte[] bArr2, int i8) throws IllegalStateException, DataLengthException {
        processBytes(bArr, i7, this.blockSize, bArr2, i8);
        return this.blockSize;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void reset() {
        byte[] bArr = this.IV;
        System.arraycopy(bArr, 0, this.cfbV, 0, bArr.length);
        Arrays.fill(this.inBuf, (byte) 0);
        this.byteCount = 0;
        this.cipher.reset();
    }
}
