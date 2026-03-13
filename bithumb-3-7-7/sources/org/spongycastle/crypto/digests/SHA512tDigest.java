package org.spongycastle.crypto.digests;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import org.spongycastle.util.Memoable;
import org.spongycastle.util.MemoableResetException;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class SHA512tDigest extends LongDigest {
    private long H1t;
    private long H2t;
    private long H3t;
    private long H4t;
    private long H5t;
    private long H6t;
    private long H7t;
    private long H8t;
    private int digestLength;

    public SHA512tDigest(int i7) {
        if (i7 >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i7 % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i7 == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        int i8 = i7 / 8;
        this.digestLength = i8;
        tIvGenerate(i8 * 8);
        reset();
    }

    private static void intToBigEndian(int i7, byte[] bArr, int i8, int i9) {
        int iMin = Math.min(4, i9);
        while (true) {
            iMin--;
            if (iMin < 0) {
                return;
            } else {
                bArr[i8 + iMin] = (byte) (i7 >>> ((3 - iMin) * 8));
            }
        }
    }

    private static void longToBigEndian(long j7, byte[] bArr, int i7, int i8) {
        if (i8 > 0) {
            intToBigEndian((int) (j7 >>> 32), bArr, i7, i8);
            if (i8 > 4) {
                intToBigEndian((int) (j7 & 4294967295L), bArr, i7 + 4, i8 - 4);
            }
        }
    }

    private static int readDigestLength(byte[] bArr) {
        return Pack.bigEndianToInt(bArr, bArr.length - 4);
    }

    private void tIvGenerate(int i7) {
        this.f154104H1 = -3482333909917012819L;
        this.f154105H2 = 2216346199247487646L;
        this.f154106H3 = -7364697282686394994L;
        this.f154107H4 = 65953792586715988L;
        this.f154108H5 = -816286391624063116L;
        this.f154109H6 = 4512832404995164602L;
        this.H7 = -5033199132376557362L;
        this.H8 = -124578254951840548L;
        update((byte) 83);
        update((byte) 72);
        update((byte) 65);
        update((byte) 45);
        update((byte) 53);
        update(oms_ab.f122601o);
        update((byte) 50);
        update((byte) 47);
        if (i7 > 100) {
            update((byte) ((i7 / 100) + 48));
            int i8 = i7 % 100;
            update((byte) ((i8 / 10) + 48));
            update((byte) ((i8 % 10) + 48));
        } else if (i7 > 10) {
            update((byte) ((i7 / 10) + 48));
            update((byte) ((i7 % 10) + 48));
        } else {
            update((byte) (i7 + 48));
        }
        finish();
        this.H1t = this.f154104H1;
        this.H2t = this.f154105H2;
        this.H3t = this.f154106H3;
        this.H4t = this.f154107H4;
        this.H5t = this.f154108H5;
        this.H6t = this.f154109H6;
        this.H7t = this.H7;
        this.H8t = this.H8;
    }

    @Override // org.spongycastle.util.Memoable
    public Memoable copy() {
        return new SHA512tDigest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        finish();
        longToBigEndian(this.f154104H1, bArr, i7, this.digestLength);
        longToBigEndian(this.f154105H2, bArr, i7 + 8, this.digestLength - 8);
        longToBigEndian(this.f154106H3, bArr, i7 + 16, this.digestLength - 16);
        longToBigEndian(this.f154107H4, bArr, i7 + 24, this.digestLength - 24);
        longToBigEndian(this.f154108H5, bArr, i7 + 32, this.digestLength - 32);
        longToBigEndian(this.f154109H6, bArr, i7 + 40, this.digestLength - 40);
        longToBigEndian(this.H7, bArr, i7 + 48, this.digestLength - 48);
        longToBigEndian(this.H8, bArr, i7 + 56, this.digestLength - 56);
        reset();
        return this.digestLength;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-512/" + Integer.toString(this.digestLength * 8);
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return this.digestLength;
    }

    @Override // org.spongycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        int encodedStateSize = getEncodedStateSize();
        byte[] bArr = new byte[encodedStateSize + 4];
        populateState(bArr);
        Pack.intToBigEndian(this.digestLength * 8, bArr, encodedStateSize);
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.LongDigest, org.spongycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f154104H1 = this.H1t;
        this.f154105H2 = this.H2t;
        this.f154106H3 = this.H3t;
        this.f154107H4 = this.H4t;
        this.f154108H5 = this.H5t;
        this.f154109H6 = this.H6t;
        this.H7 = this.H7t;
        this.H8 = this.H8t;
    }

    public SHA512tDigest(SHA512tDigest sHA512tDigest) {
        super(sHA512tDigest);
        this.digestLength = sHA512tDigest.digestLength;
        reset(sHA512tDigest);
    }

    @Override // org.spongycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA512tDigest sHA512tDigest = (SHA512tDigest) memoable;
        if (this.digestLength == sHA512tDigest.digestLength) {
            super.copyIn(sHA512tDigest);
            this.H1t = sHA512tDigest.H1t;
            this.H2t = sHA512tDigest.H2t;
            this.H3t = sHA512tDigest.H3t;
            this.H4t = sHA512tDigest.H4t;
            this.H5t = sHA512tDigest.H5t;
            this.H6t = sHA512tDigest.H6t;
            this.H7t = sHA512tDigest.H7t;
            this.H8t = sHA512tDigest.H8t;
            return;
        }
        throw new MemoableResetException("digestLength inappropriate in other");
    }

    public SHA512tDigest(byte[] bArr) {
        this(readDigestLength(bArr));
        restoreState(bArr);
    }
}
