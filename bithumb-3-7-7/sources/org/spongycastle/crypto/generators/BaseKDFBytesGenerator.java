package org.spongycastle.crypto.generators;

import org.spongycastle.crypto.DataLengthException;
import org.spongycastle.crypto.DerivationParameters;
import org.spongycastle.crypto.Digest;
import org.spongycastle.crypto.DigestDerivationFunction;
import org.spongycastle.crypto.params.ISO18033KDFParameters;
import org.spongycastle.crypto.params.KDFParameters;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class BaseKDFBytesGenerator implements DigestDerivationFunction {
    private int counterStart;
    private Digest digest;
    private byte[] iv;
    private byte[] shared;

    protected BaseKDFBytesGenerator(int i7, Digest digest) {
        this.counterStart = i7;
        this.digest = digest;
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i7, int i8) throws DataLengthException, IllegalArgumentException {
        int i9 = i8;
        int i10 = i7;
        if (bArr.length - i9 < i10) {
            throw new DataLengthException("output buffer too small");
        }
        long j7 = i9;
        int digestSize = this.digest.getDigestSize();
        if (j7 > 8589934591L) {
            throw new IllegalArgumentException("Output length too large");
        }
        long j8 = digestSize;
        int i11 = (int) (((j7 + j8) - 1) / j8);
        byte[] bArr2 = new byte[this.digest.getDigestSize()];
        byte[] bArr3 = new byte[4];
        Pack.intToBigEndian(this.counterStart, bArr3, 0);
        int i12 = this.counterStart & (-256);
        for (int i13 = 0; i13 < i11; i13++) {
            Digest digest = this.digest;
            byte[] bArr4 = this.shared;
            digest.update(bArr4, 0, bArr4.length);
            this.digest.update(bArr3, 0, 4);
            byte[] bArr5 = this.iv;
            if (bArr5 != null) {
                this.digest.update(bArr5, 0, bArr5.length);
            }
            this.digest.doFinal(bArr2, 0);
            if (i9 > digestSize) {
                System.arraycopy(bArr2, 0, bArr, i10, digestSize);
                i10 += digestSize;
                i9 -= digestSize;
            } else {
                System.arraycopy(bArr2, 0, bArr, i10, i9);
            }
            byte b7 = (byte) (bArr3[3] + 1);
            bArr3[3] = b7;
            if (b7 == 0) {
                i12 += 256;
                Pack.intToBigEndian(i12, bArr3, 0);
            }
        }
        this.digest.reset();
        return (int) j7;
    }

    @Override // org.spongycastle.crypto.DigestDerivationFunction
    public Digest getDigest() {
        return this.digest;
    }

    @Override // org.spongycastle.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
        if (derivationParameters instanceof KDFParameters) {
            KDFParameters kDFParameters = (KDFParameters) derivationParameters;
            this.shared = kDFParameters.getSharedSecret();
            this.iv = kDFParameters.getIV();
        } else {
            if (!(derivationParameters instanceof ISO18033KDFParameters)) {
                throw new IllegalArgumentException("KDF parameters required for KDF2Generator");
            }
            this.shared = ((ISO18033KDFParameters) derivationParameters).getSeed();
            this.iv = null;
        }
    }
}
