package org.spongycastle.crypto.macs;

import androidx.core.view.T;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.w0;
import org.spongycastle.crypto.CipherParameters;
import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.Mac;
import org.spongycastle.crypto.params.KeyParameter;
import org.spongycastle.crypto.params.ParametersWithSBox;

/* JADX INFO: loaded from: classes6.dex */
public class GOST28147Mac implements Mac {
    private int blockSize = 8;
    private int macSize = 4;
    private boolean firstStep = true;
    private int[] workingKey = null;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private byte[] f154288S = {9, 6, 3, 2, 8, 11, 1, 7, 10, 4, 14, 15, oms_ab.f122597c, 0, 13, 5, 3, 7, 14, 9, 8, 10, 15, 0, 5, 2, 6, oms_ab.f122597c, 11, 4, 13, 1, 14, 4, 6, 2, 11, 3, 13, 8, oms_ab.f122597c, 15, 5, 10, 0, 7, 1, 9, 14, 7, 10, oms_ab.f122597c, 13, 1, 3, 9, 0, 2, 11, 4, 15, 8, 5, 6, 11, 5, 1, 9, 8, 13, 15, 0, 14, 4, 2, 3, oms_ab.f122597c, 7, 10, 6, 3, 10, 13, oms_ab.f122597c, 1, 2, 0, 11, 7, 5, 9, 4, 8, 15, 14, 6, 1, 13, 2, 9, 7, 10, 6, 0, 8, oms_ab.f122597c, 4, 5, 15, 3, 11, 14, 11, 10, 15, 5, 0, oms_ab.f122597c, 14, 8, 6, 2, 3, 9, 1, 7, 13, 4};
    private byte[] mac = new byte[8];
    private byte[] buf = new byte[8];
    private int bufOff = 0;

    private byte[] CM5func(byte[] bArr, int i7, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length - i7];
        System.arraycopy(bArr, i7, bArr3, 0, bArr2.length);
        for (int i8 = 0; i8 != bArr2.length; i8++) {
            bArr3[i8] = (byte) (bArr3[i8] ^ bArr2[i8]);
        }
        return bArr3;
    }

    private int bytesToint(byte[] bArr, int i7) {
        return ((bArr[i7 + 3] << oms_ab.f122600i) & (-16777216)) + ((bArr[i7 + 2] << 16) & 16711680) + ((bArr[i7 + 1] << 8) & T.f19215f) + (bArr[i7] & w0.f144910d);
    }

    private int[] generateWorkingKey(byte[] bArr) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("Key length invalid. Key needs to be 32 byte - 256 bit!!!");
        }
        int[] iArr = new int[8];
        for (int i7 = 0; i7 != 8; i7++) {
            iArr[i7] = bytesToint(bArr, i7 * 4);
        }
        return iArr;
    }

    private void gost28147MacFunc(int[] iArr, byte[] bArr, int i7, byte[] bArr2, int i8) {
        int iBytesToint = bytesToint(bArr, i7);
        int iBytesToint2 = bytesToint(bArr, i7 + 4);
        for (int i9 = 0; i9 < 2; i9++) {
            int i10 = 0;
            while (i10 < 8) {
                int iGost28147_mainStep = iBytesToint2 ^ gost28147_mainStep(iBytesToint, iArr[i10]);
                i10++;
                int i11 = iBytesToint;
                iBytesToint = iGost28147_mainStep;
                iBytesToint2 = i11;
            }
        }
        intTobytes(iBytesToint, bArr2, i8);
        intTobytes(iBytesToint2, bArr2, i8 + 4);
    }

    private int gost28147_mainStep(int i7, int i8) {
        int i9 = i8 + i7;
        byte[] bArr = this.f154288S;
        int i10 = bArr[i9 & 15] + (bArr[((i9 >> 4) & 15) + 16] << 4) + (bArr[((i9 >> 8) & 15) + 32] << 8) + (bArr[((i9 >> 12) & 15) + 48] << oms_ab.f122597c) + (bArr[((i9 >> 16) & 15) + 64] << 16) + (bArr[((i9 >> 20) & 15) + 80] << 20) + (bArr[((i9 >> 24) & 15) + 96] << oms_ab.f122600i) + (bArr[((i9 >> 28) & 15) + 112] << 28);
        return (i10 << 11) | (i10 >>> 21);
    }

    private void intTobytes(int i7, byte[] bArr, int i8) {
        bArr[i8 + 3] = (byte) (i7 >>> 24);
        bArr[i8 + 2] = (byte) (i7 >>> 16);
        bArr[i8 + 1] = (byte) (i7 >>> 8);
        bArr[i8] = (byte) i7;
    }

    @Override // org.spongycastle.crypto.Mac
    public int doFinal(byte[] bArr, int i7) throws IllegalStateException, DataLengthException {
        while (true) {
            int i8 = this.bufOff;
            if (i8 >= this.blockSize) {
                break;
            }
            this.buf[i8] = 0;
            this.bufOff = i8 + 1;
        }
        byte[] bArr2 = this.buf;
        byte[] bArrCM5func = new byte[bArr2.length];
        System.arraycopy(bArr2, 0, bArrCM5func, 0, this.mac.length);
        if (this.firstStep) {
            this.firstStep = false;
        } else {
            bArrCM5func = CM5func(this.buf, 0, this.mac);
        }
        gost28147MacFunc(this.workingKey, bArrCM5func, 0, this.mac, 0);
        byte[] bArr3 = this.mac;
        int length = bArr3.length / 2;
        int i9 = this.macSize;
        System.arraycopy(bArr3, length - i9, bArr, i7, i9);
        reset();
        return this.macSize;
    }

    @Override // org.spongycastle.crypto.Mac
    public String getAlgorithmName() {
        return "GOST28147Mac";
    }

    @Override // org.spongycastle.crypto.Mac
    public int getMacSize() {
        return this.macSize;
    }

    @Override // org.spongycastle.crypto.Mac
    public void init(CipherParameters cipherParameters) throws IllegalArgumentException {
        reset();
        this.buf = new byte[this.blockSize];
        if (cipherParameters instanceof ParametersWithSBox) {
            ParametersWithSBox parametersWithSBox = (ParametersWithSBox) cipherParameters;
            System.arraycopy(parametersWithSBox.getSBox(), 0, this.f154288S, 0, parametersWithSBox.getSBox().length);
            if (parametersWithSBox.getParameters() != null) {
                this.workingKey = generateWorkingKey(((KeyParameter) parametersWithSBox.getParameters()).getKey());
                return;
            }
            return;
        }
        if (cipherParameters instanceof KeyParameter) {
            this.workingKey = generateWorkingKey(((KeyParameter) cipherParameters).getKey());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to GOST28147 init - " + cipherParameters.getClass().getName());
    }

    @Override // org.spongycastle.crypto.Mac
    public void reset() {
        int i7 = 0;
        while (true) {
            byte[] bArr = this.buf;
            if (i7 >= bArr.length) {
                this.bufOff = 0;
                this.firstStep = true;
                return;
            } else {
                bArr[i7] = 0;
                i7++;
            }
        }
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte b7) throws IllegalStateException {
        int i7 = this.bufOff;
        byte[] bArr = this.buf;
        if (i7 == bArr.length) {
            byte[] bArrCM5func = new byte[bArr.length];
            System.arraycopy(bArr, 0, bArrCM5func, 0, this.mac.length);
            if (this.firstStep) {
                this.firstStep = false;
            } else {
                bArrCM5func = CM5func(this.buf, 0, this.mac);
            }
            gost28147MacFunc(this.workingKey, bArrCM5func, 0, this.mac, 0);
            this.bufOff = 0;
        }
        byte[] bArr2 = this.buf;
        int i8 = this.bufOff;
        this.bufOff = i8 + 1;
        bArr2[i8] = b7;
    }

    @Override // org.spongycastle.crypto.Mac
    public void update(byte[] bArr, int i7, int i8) throws IllegalStateException, DataLengthException {
        if (i8 >= 0) {
            int i9 = this.blockSize;
            int i10 = this.bufOff;
            int i11 = i9 - i10;
            if (i8 > i11) {
                System.arraycopy(bArr, i7, this.buf, i10, i11);
                byte[] bArr2 = this.buf;
                byte[] bArrCM5func = new byte[bArr2.length];
                System.arraycopy(bArr2, 0, bArrCM5func, 0, this.mac.length);
                if (this.firstStep) {
                    this.firstStep = false;
                } else {
                    bArrCM5func = CM5func(this.buf, 0, this.mac);
                }
                gost28147MacFunc(this.workingKey, bArrCM5func, 0, this.mac, 0);
                this.bufOff = 0;
                while (true) {
                    i8 -= i11;
                    i7 += i11;
                    if (i8 <= this.blockSize) {
                        break;
                    }
                    gost28147MacFunc(this.workingKey, CM5func(bArr, i7, this.mac), 0, this.mac, 0);
                    i11 = this.blockSize;
                }
            }
            System.arraycopy(bArr, i7, this.buf, this.bufOff, i8);
            this.bufOff += i8;
            return;
        }
        throw new IllegalArgumentException("Can't have a negative input length!");
    }
}
