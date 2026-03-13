package org.spongycastle.crypto.digests;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.w0;
import org.spongycastle.util.Memoable;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 20;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    private static final int f154152Y1 = 1518500249;

    /* JADX INFO: renamed from: Y2, reason: collision with root package name */
    private static final int f154153Y2 = 1859775393;

    /* JADX INFO: renamed from: Y3, reason: collision with root package name */
    private static final int f154154Y3 = -1894007588;

    /* JADX INFO: renamed from: Y4, reason: collision with root package name */
    private static final int f154155Y4 = -899497514;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    private int f154156H1;

    /* JADX INFO: renamed from: H2, reason: collision with root package name */
    private int f154157H2;

    /* JADX INFO: renamed from: H3, reason: collision with root package name */
    private int f154158H3;

    /* JADX INFO: renamed from: H4, reason: collision with root package name */
    private int f154159H4;

    /* JADX INFO: renamed from: H5, reason: collision with root package name */
    private int f154160H5;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int[] f154161X;
    private int xOff;

    public SHA1Digest() {
        this.f154161X = new int[80];
        reset();
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.f154156H1 = sHA1Digest.f154156H1;
        this.f154157H2 = sHA1Digest.f154157H2;
        this.f154158H3 = sHA1Digest.f154158H3;
        this.f154159H4 = sHA1Digest.f154159H4;
        this.f154160H5 = sHA1Digest.f154160H5;
        int[] iArr = sHA1Digest.f154161X;
        System.arraycopy(iArr, 0, this.f154161X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    private int f(int i7, int i8, int i9) {
        return ((~i7) & i9) | (i8 & i7);
    }

    private int g(int i7, int i8, int i9) {
        return (i7 & i9) | (i7 & i8) | (i8 & i9);
    }

    private int h(int i7, int i8, int i9) {
        return (i7 ^ i8) ^ i9;
    }

    @Override // org.spongycastle.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        finish();
        Pack.intToBigEndian(this.f154156H1, bArr, i7);
        Pack.intToBigEndian(this.f154157H2, bArr, i7 + 4);
        Pack.intToBigEndian(this.f154158H3, bArr, i7 + 8);
        Pack.intToBigEndian(this.f154159H4, bArr, i7 + 12);
        Pack.intToBigEndian(this.f154160H5, bArr, i7 + 16);
        reset();
        return 20;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.spongycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        super.populateState(bArr);
        Pack.intToBigEndian(this.f154156H1, bArr, 16);
        Pack.intToBigEndian(this.f154157H2, bArr, 20);
        Pack.intToBigEndian(this.f154158H3, bArr, 24);
        Pack.intToBigEndian(this.f154159H4, bArr, 28);
        Pack.intToBigEndian(this.f154160H5, bArr, 32);
        Pack.intToBigEndian(this.xOff, bArr, 36);
        for (int i7 = 0; i7 != this.xOff; i7++) {
            Pack.intToBigEndian(this.f154161X[i7], bArr, (i7 * 4) + 40);
        }
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for (int i7 = 16; i7 < 80; i7++) {
            int[] iArr = this.f154161X;
            int i8 = ((iArr[i7 - 3] ^ iArr[i7 - 8]) ^ iArr[i7 - 14]) ^ iArr[i7 - 16];
            iArr[i7] = (i8 >>> 31) | (i8 << 1);
        }
        int iH = this.f154156H1;
        int iH2 = this.f154157H2;
        int i9 = this.f154158H3;
        int i10 = this.f154159H4;
        int i11 = this.f154160H5;
        int i12 = 0;
        for (int i13 = 0; i13 < 4; i13++) {
            int iF = i11 + ((iH << 5) | (iH >>> 27)) + f(iH2, i9, i10) + this.f154161X[i12] + f154152Y1;
            int i14 = (iH2 >>> 2) | (iH2 << 30);
            int iF2 = i10 + ((iF << 5) | (iF >>> 27)) + f(iH, i14, i9) + this.f154161X[i12 + 1] + f154152Y1;
            int i15 = (iH >>> 2) | (iH << 30);
            int iF3 = i9 + ((iF2 << 5) | (iF2 >>> 27)) + f(iF, i15, i14) + this.f154161X[i12 + 2] + f154152Y1;
            i11 = (iF >>> 2) | (iF << 30);
            int i16 = i12 + 4;
            iH2 = i14 + ((iF3 << 5) | (iF3 >>> 27)) + f(iF2, i11, i15) + this.f154161X[i12 + 3] + f154152Y1;
            i10 = (iF2 >>> 2) | (iF2 << 30);
            i12 += 5;
            iH = i15 + ((iH2 << 5) | (iH2 >>> 27)) + f(iF3, i10, i11) + this.f154161X[i16] + f154152Y1;
            i9 = (iF3 >>> 2) | (iF3 << 30);
        }
        for (int i17 = 0; i17 < 4; i17++) {
            int iH3 = i11 + ((iH << 5) | (iH >>> 27)) + h(iH2, i9, i10) + this.f154161X[i12] + f154153Y2;
            int i18 = (iH2 >>> 2) | (iH2 << 30);
            int iH4 = i10 + ((iH3 << 5) | (iH3 >>> 27)) + h(iH, i18, i9) + this.f154161X[i12 + 1] + f154153Y2;
            int i19 = (iH >>> 2) | (iH << 30);
            int iH5 = i9 + ((iH4 << 5) | (iH4 >>> 27)) + h(iH3, i19, i18) + this.f154161X[i12 + 2] + f154153Y2;
            i11 = (iH3 >>> 2) | (iH3 << 30);
            int i20 = i12 + 4;
            iH2 = i18 + ((iH5 << 5) | (iH5 >>> 27)) + h(iH4, i11, i19) + this.f154161X[i12 + 3] + f154153Y2;
            i10 = (iH4 >>> 2) | (iH4 << 30);
            i12 += 5;
            iH = i19 + ((iH2 << 5) | (iH2 >>> 27)) + h(iH5, i10, i11) + this.f154161X[i20] + f154153Y2;
            i9 = (iH5 >>> 2) | (iH5 << 30);
        }
        for (int i21 = 0; i21 < 4; i21++) {
            int iG = i11 + ((iH << 5) | (iH >>> 27)) + g(iH2, i9, i10) + this.f154161X[i12] + f154154Y3;
            int i22 = (iH2 >>> 2) | (iH2 << 30);
            int iG2 = i10 + ((iG << 5) | (iG >>> 27)) + g(iH, i22, i9) + this.f154161X[i12 + 1] + f154154Y3;
            int i23 = (iH >>> 2) | (iH << 30);
            int iG3 = i9 + ((iG2 << 5) | (iG2 >>> 27)) + g(iG, i23, i22) + this.f154161X[i12 + 2] + f154154Y3;
            i11 = (iG >>> 2) | (iG << 30);
            int i24 = i12 + 4;
            iH2 = i22 + ((iG3 << 5) | (iG3 >>> 27)) + g(iG2, i11, i23) + this.f154161X[i12 + 3] + f154154Y3;
            i10 = (iG2 >>> 2) | (iG2 << 30);
            i12 += 5;
            iH = i23 + ((iH2 << 5) | (iH2 >>> 27)) + g(iG3, i10, i11) + this.f154161X[i24] + f154154Y3;
            i9 = (iG3 >>> 2) | (iG3 << 30);
        }
        for (int i25 = 0; i25 <= 3; i25++) {
            int iH6 = i11 + ((iH << 5) | (iH >>> 27)) + h(iH2, i9, i10) + this.f154161X[i12] + f154155Y4;
            int i26 = (iH2 >>> 2) | (iH2 << 30);
            int iH7 = i10 + ((iH6 << 5) | (iH6 >>> 27)) + h(iH, i26, i9) + this.f154161X[i12 + 1] + f154155Y4;
            int i27 = (iH >>> 2) | (iH << 30);
            int iH8 = i9 + ((iH7 << 5) | (iH7 >>> 27)) + h(iH6, i27, i26) + this.f154161X[i12 + 2] + f154155Y4;
            i11 = (iH6 >>> 2) | (iH6 << 30);
            int i28 = i12 + 4;
            iH2 = i26 + ((iH8 << 5) | (iH8 >>> 27)) + h(iH7, i11, i27) + this.f154161X[i12 + 3] + f154155Y4;
            i10 = (iH7 >>> 2) | (iH7 << 30);
            i12 += 5;
            iH = i27 + ((iH2 << 5) | (iH2 >>> 27)) + h(iH8, i10, i11) + this.f154161X[i28] + f154155Y4;
            i9 = (iH8 >>> 2) | (iH8 << 30);
        }
        this.f154156H1 += iH;
        this.f154157H2 += iH2;
        this.f154158H3 += i9;
        this.f154159H4 += i10;
        this.f154160H5 += i11;
        this.xOff = 0;
        for (int i29 = 0; i29 < 16; i29++) {
            this.f154161X[i29] = 0;
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processLength(long j7) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f154161X;
        iArr[14] = (int) (j7 >>> 32);
        iArr[15] = (int) j7;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i7) {
        int i8 = (bArr[i7 + 3] & w0.f144910d) | (bArr[i7] << oms_ab.f122600i) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8);
        int[] iArr = this.f154161X;
        int i9 = this.xOff;
        iArr[i9] = i8;
        int i10 = i9 + 1;
        this.xOff = i10;
        if (i10 == 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, org.spongycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.f154156H1 = 1732584193;
        this.f154157H2 = -271733879;
        this.f154158H3 = -1732584194;
        this.f154159H4 = 271733878;
        this.f154160H5 = -1009589776;
        this.xOff = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.f154161X;
            if (i7 == iArr.length) {
                return;
            }
            iArr[i7] = 0;
            i7++;
        }
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.f154161X = new int[80];
        copyIn(sHA1Digest);
    }

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.f154161X = new int[80];
        this.f154156H1 = Pack.bigEndianToInt(bArr, 16);
        this.f154157H2 = Pack.bigEndianToInt(bArr, 20);
        this.f154158H3 = Pack.bigEndianToInt(bArr, 24);
        this.f154159H4 = Pack.bigEndianToInt(bArr, 28);
        this.f154160H5 = Pack.bigEndianToInt(bArr, 32);
        this.xOff = Pack.bigEndianToInt(bArr, 36);
        for (int i7 = 0; i7 != this.xOff; i7++) {
            this.f154161X[i7] = Pack.bigEndianToInt(bArr, (i7 * 4) + 40);
        }
    }

    @Override // org.spongycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }
}
