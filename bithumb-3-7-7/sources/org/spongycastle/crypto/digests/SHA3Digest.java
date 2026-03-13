package org.spongycastle.crypto.digests;

/* JADX INFO: loaded from: classes6.dex */
public class SHA3Digest extends KeccakDigest {
    public SHA3Digest() {
        this(256);
    }

    private static int checkBitLength(int i7) {
        if (i7 == 224 || i7 == 256 || i7 == 384 || i7 == 512) {
            return i7;
        }
        throw new IllegalArgumentException("'bitLength' " + i7 + " not supported for SHA-3");
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest, org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        absorb(new byte[]{2}, 0, 2L);
        return super.doFinal(bArr, i7);
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest, org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA3-" + this.fixedOutputLength;
    }

    public SHA3Digest(int i7) {
        super(checkBitLength(i7));
    }

    public SHA3Digest(SHA3Digest sHA3Digest) {
        super(sHA3Digest);
    }

    @Override // org.spongycastle.crypto.digests.KeccakDigest
    protected int doFinal(byte[] bArr, int i7, byte b7, int i8) {
        if (i8 >= 0 && i8 <= 7) {
            int i9 = (b7 & ((1 << i8) - 1)) | (2 << i8);
            int i10 = i8 + 2;
            if (i10 >= 8) {
                byte[] bArr2 = this.oneByte;
                bArr2[0] = (byte) i9;
                absorb(bArr2, 0, 8L);
                i10 = i8 - 6;
                i9 >>>= 8;
            }
            return super.doFinal(bArr, i7, (byte) i9, i10);
        }
        throw new IllegalArgumentException("'partialBits' must be in the range [0,7]");
    }
}
