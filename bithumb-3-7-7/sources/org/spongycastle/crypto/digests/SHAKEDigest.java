package org.spongycastle.crypto.digests;

import org.spongycastle.crypto.Xof;

/* JADX INFO: loaded from: classes6.dex */
public class SHAKEDigest extends KeccakDigest implements Xof {
    public SHAKEDigest() {
        this(128);
    }

    private static int checkBitLength(int i7) {
        if (i7 == 128 || i7 == 256) {
            return i7;
        }
        throw new IllegalArgumentException("'bitLength' " + i7 + " not supported for SHAKE");
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest, org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        return doFinal(bArr, i7, getDigestSize());
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest, org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHAKE" + this.fixedOutputLength;
    }

    public SHAKEDigest(int i7) {
        super(checkBitLength(i7));
    }

    @Override // org.spongycastle.crypto.Xof
    public int doFinal(byte[] bArr, int i7, int i8) {
        absorb(new byte[]{15}, 0, 4L);
        squeeze(bArr, i7, ((long) i8) * 8);
        reset();
        return i8;
    }

    public SHAKEDigest(SHAKEDigest sHAKEDigest) {
        super(sHAKEDigest);
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest
    protected int doFinal(byte[] bArr, int i7, byte b7, int i8) {
        return doFinal(bArr, i7, getDigestSize(), b7, i8);
    }

    protected int doFinal(byte[] bArr, int i7, int i8, byte b7, int i9) {
        if (i9 >= 0 && i9 <= 7) {
            int i10 = (b7 & ((1 << i9) - 1)) | (15 << i9);
            int i11 = i9 + 4;
            if (i11 >= 8) {
                byte[] bArr2 = this.oneByte;
                bArr2[0] = (byte) i10;
                absorb(bArr2, 0, 8L);
                i11 = i9 - 4;
                i10 >>>= 8;
            }
            if (i11 > 0) {
                byte[] bArr3 = this.oneByte;
                bArr3[0] = (byte) i10;
                absorb(bArr3, 0, i11);
            }
            squeeze(bArr, i7, ((long) i8) * 8);
            reset();
            return i8;
        }
        throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
    }
}
