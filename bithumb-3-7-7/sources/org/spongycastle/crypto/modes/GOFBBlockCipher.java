package org.spongycastle.crypto.modes;

import androidx.core.view.T;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.w0;
import org.spongycastle.crypto.BlockCipher;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.StreamBlockCipher;
import org.spongycastle.crypto.params.ParametersWithIV;

/* JADX INFO: loaded from: classes6.dex */
public class GOFBBlockCipher extends StreamBlockCipher {

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    static final int f154329C1 = 16843012;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    static final int f154330C2 = 16843009;
    private byte[] IV;

    /* JADX INFO: renamed from: N3, reason: collision with root package name */
    int f154331N3;

    /* JADX INFO: renamed from: N4, reason: collision with root package name */
    int f154332N4;
    private final int blockSize;
    private int byteCount;
    private final BlockCipher cipher;
    boolean firstStep;
    private byte[] ofbOutV;
    private byte[] ofbV;

    public GOFBBlockCipher(BlockCipher blockCipher) {
        super(blockCipher);
        this.firstStep = true;
        this.cipher = blockCipher;
        int blockSize = blockCipher.getBlockSize();
        this.blockSize = blockSize;
        if (blockSize != 8) {
            throw new IllegalArgumentException("GCTR only for 64 bit block ciphers");
        }
        this.IV = new byte[blockCipher.getBlockSize()];
        this.ofbV = new byte[blockCipher.getBlockSize()];
        this.ofbOutV = new byte[blockCipher.getBlockSize()];
    }

    private int bytesToint(byte[] bArr, int i7) {
        return ((bArr[i7 + 3] << oms_ab.f122600i) & (-16777216)) + ((bArr[i7 + 2] << 16) & 16711680) + ((bArr[i7 + 1] << 8) & T.f19215f) + (bArr[i7] & w0.f144910d);
    }

    private void intTobytes(int i7, byte[] bArr, int i8) {
        bArr[i8 + 3] = (byte) (i7 >>> 24);
        bArr[i8 + 2] = (byte) (i7 >>> 16);
        bArr[i8 + 1] = (byte) (i7 >>> 8);
        bArr[i8] = (byte) i7;
    }

    @Override // org.spongycastle.crypto.StreamBlockCipher
    protected byte calculateByte(byte b7) {
        if (this.byteCount == 0) {
            if (this.firstStep) {
                this.firstStep = false;
                this.cipher.processBlock(this.ofbV, 0, this.ofbOutV, 0);
                this.f154331N3 = bytesToint(this.ofbOutV, 0);
                this.f154332N4 = bytesToint(this.ofbOutV, 4);
            }
            int i7 = this.f154331N3 + 16843009;
            this.f154331N3 = i7;
            this.f154332N4 += 16843012;
            intTobytes(i7, this.ofbV, 0);
            intTobytes(this.f154332N4, this.ofbV, 4);
            this.cipher.processBlock(this.ofbV, 0, this.ofbOutV, 0);
        }
        byte[] bArr = this.ofbOutV;
        int i8 = this.byteCount;
        int i9 = i8 + 1;
        this.byteCount = i9;
        byte b8 = (byte) (b7 ^ bArr[i8]);
        int i10 = this.blockSize;
        if (i9 == i10) {
            this.byteCount = 0;
            byte[] bArr2 = this.ofbV;
            System.arraycopy(bArr2, i10, bArr2, 0, bArr2.length - i10);
            byte[] bArr3 = this.ofbOutV;
            byte[] bArr4 = this.ofbV;
            int length = bArr4.length;
            int i11 = this.blockSize;
            System.arraycopy(bArr3, 0, bArr4, length - i11, i11);
        }
        return b8;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public String getAlgorithmName() {
        return this.cipher.getAlgorithmName() + "/GCTR";
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public int getBlockSize() {
        return this.blockSize;
    }

    @Override // org.spongycastle.crypto.BlockCipher
    public void init(boolean z7, CipherParameters cipherParameters) throws IllegalArgumentException {
        this.firstStep = true;
        this.f154331N3 = 0;
        this.f154332N4 = 0;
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
        this.firstStep = true;
        this.f154331N3 = 0;
        this.f154332N4 = 0;
        byte[] bArr = this.IV;
        System.arraycopy(bArr, 0, this.ofbV, 0, bArr.length);
        this.byteCount = 0;
        this.cipher.reset();
    }
}
