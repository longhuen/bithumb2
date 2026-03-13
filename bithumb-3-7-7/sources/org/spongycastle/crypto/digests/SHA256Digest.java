package org.spongycastle.crypto.digests;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.w0;
import org.spongycastle.util.Memoable;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class SHA256Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 32;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    static final int[] f154170K = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    private int f154171H1;

    /* JADX INFO: renamed from: H2, reason: collision with root package name */
    private int f154172H2;

    /* JADX INFO: renamed from: H3, reason: collision with root package name */
    private int f154173H3;

    /* JADX INFO: renamed from: H4, reason: collision with root package name */
    private int f154174H4;

    /* JADX INFO: renamed from: H5, reason: collision with root package name */
    private int f154175H5;

    /* JADX INFO: renamed from: H6, reason: collision with root package name */
    private int f154176H6;
    private int H7;
    private int H8;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int[] f154177X;
    private int xOff;

    public SHA256Digest() {
        this.f154177X = new int[64];
        reset();
    }

    private int Ch(int i7, int i8, int i9) {
        return ((~i7) & i9) ^ (i8 & i7);
    }

    private int Maj(int i7, int i8, int i9) {
        return ((i7 & i9) ^ (i7 & i8)) ^ (i8 & i9);
    }

    private int Sum0(int i7) {
        return ((i7 << 10) | (i7 >>> 22)) ^ (((i7 >>> 2) | (i7 << 30)) ^ ((i7 >>> 13) | (i7 << 19)));
    }

    private int Sum1(int i7) {
        return ((i7 << 7) | (i7 >>> 25)) ^ (((i7 >>> 6) | (i7 << 26)) ^ ((i7 >>> 11) | (i7 << 21)));
    }

    private int Theta0(int i7) {
        return (i7 >>> 3) ^ (((i7 >>> 7) | (i7 << 25)) ^ ((i7 >>> 18) | (i7 << 14)));
    }

    private int Theta1(int i7) {
        return (i7 >>> 10) ^ (((i7 >>> 17) | (i7 << 15)) ^ ((i7 >>> 19) | (i7 << 13)));
    }

    private void copyIn(SHA256Digest sHA256Digest) {
        super.copyIn((GeneralDigest) sHA256Digest);
        this.f154171H1 = sHA256Digest.f154171H1;
        this.f154172H2 = sHA256Digest.f154172H2;
        this.f154173H3 = sHA256Digest.f154173H3;
        this.f154174H4 = sHA256Digest.f154174H4;
        this.f154175H5 = sHA256Digest.f154175H5;
        this.f154176H6 = sHA256Digest.f154176H6;
        this.H7 = sHA256Digest.H7;
        this.H8 = sHA256Digest.H8;
        int[] iArr = sHA256Digest.f154177X;
        System.arraycopy(iArr, 0, this.f154177X, 0, iArr.length);
        this.xOff = sHA256Digest.xOff;
    }

    @Override // org.spongycastle.util.Memoable
    public Memoable copy() {
        return new SHA256Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        finish();
        Pack.intToBigEndian(this.f154171H1, bArr, i7);
        Pack.intToBigEndian(this.f154172H2, bArr, i7 + 4);
        Pack.intToBigEndian(this.f154173H3, bArr, i7 + 8);
        Pack.intToBigEndian(this.f154174H4, bArr, i7 + 12);
        Pack.intToBigEndian(this.f154175H5, bArr, i7 + 16);
        Pack.intToBigEndian(this.f154176H6, bArr, i7 + 20);
        Pack.intToBigEndian(this.H7, bArr, i7 + 24);
        Pack.intToBigEndian(this.H8, bArr, i7 + 28);
        reset();
        return 32;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-256";
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // org.spongycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 52];
        super.populateState(bArr);
        Pack.intToBigEndian(this.f154171H1, bArr, 16);
        Pack.intToBigEndian(this.f154172H2, bArr, 20);
        Pack.intToBigEndian(this.f154173H3, bArr, 24);
        Pack.intToBigEndian(this.f154174H4, bArr, 28);
        Pack.intToBigEndian(this.f154175H5, bArr, 32);
        Pack.intToBigEndian(this.f154176H6, bArr, 36);
        Pack.intToBigEndian(this.H7, bArr, 40);
        Pack.intToBigEndian(this.H8, bArr, 44);
        Pack.intToBigEndian(this.xOff, bArr, 48);
        for (int i7 = 0; i7 != this.xOff; i7++) {
            Pack.intToBigEndian(this.f154177X[i7], bArr, (i7 * 4) + 52);
        }
        return bArr;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for (int i7 = 16; i7 <= 63; i7++) {
            int[] iArr = this.f154177X;
            int iTheta1 = Theta1(iArr[i7 - 2]);
            int[] iArr2 = this.f154177X;
            iArr[i7] = iTheta1 + iArr2[i7 - 7] + Theta0(iArr2[i7 - 15]) + this.f154177X[i7 - 16];
        }
        int iSum0 = this.f154171H1;
        int iSum02 = this.f154172H2;
        int iSum03 = this.f154173H3;
        int iSum04 = this.f154174H4;
        int i8 = this.f154175H5;
        int i9 = this.f154176H6;
        int i10 = this.H7;
        int i11 = this.H8;
        int i12 = 0;
        for (int i13 = 0; i13 < 8; i13++) {
            int iSum1 = Sum1(i8) + Ch(i8, i9, i10);
            int[] iArr3 = f154170K;
            int i14 = i11 + iSum1 + iArr3[i12] + this.f154177X[i12];
            int i15 = iSum04 + i14;
            int iSum05 = i14 + Sum0(iSum0) + Maj(iSum0, iSum02, iSum03);
            int i16 = i12 + 1;
            int iSum12 = i10 + Sum1(i15) + Ch(i15, i8, i9) + iArr3[i16] + this.f154177X[i16];
            int i17 = iSum03 + iSum12;
            int iSum06 = iSum12 + Sum0(iSum05) + Maj(iSum05, iSum0, iSum02);
            int i18 = i12 + 2;
            int iSum13 = i9 + Sum1(i17) + Ch(i17, i15, i8) + iArr3[i18] + this.f154177X[i18];
            int i19 = iSum02 + iSum13;
            int iSum07 = iSum13 + Sum0(iSum06) + Maj(iSum06, iSum05, iSum0);
            int i20 = i12 + 3;
            int iSum14 = i8 + Sum1(i19) + Ch(i19, i17, i15) + iArr3[i20] + this.f154177X[i20];
            int i21 = iSum0 + iSum14;
            int iSum08 = iSum14 + Sum0(iSum07) + Maj(iSum07, iSum06, iSum05);
            int i22 = i12 + 4;
            int iSum15 = i15 + Sum1(i21) + Ch(i21, i19, i17) + iArr3[i22] + this.f154177X[i22];
            i11 = iSum05 + iSum15;
            iSum04 = iSum15 + Sum0(iSum08) + Maj(iSum08, iSum07, iSum06);
            int i23 = i12 + 5;
            int iSum16 = i17 + Sum1(i11) + Ch(i11, i21, i19) + iArr3[i23] + this.f154177X[i23];
            i10 = iSum06 + iSum16;
            iSum03 = iSum16 + Sum0(iSum04) + Maj(iSum04, iSum08, iSum07);
            int i24 = i12 + 6;
            int iSum17 = i19 + Sum1(i10) + Ch(i10, i11, i21) + iArr3[i24] + this.f154177X[i24];
            i9 = iSum07 + iSum17;
            iSum02 = iSum17 + Sum0(iSum03) + Maj(iSum03, iSum04, iSum08);
            int i25 = i12 + 7;
            int iSum18 = i21 + Sum1(i9) + Ch(i9, i10, i11) + iArr3[i25] + this.f154177X[i25];
            i8 = iSum08 + iSum18;
            iSum0 = iSum18 + Sum0(iSum02) + Maj(iSum02, iSum03, iSum04);
            i12 += 8;
        }
        this.f154171H1 += iSum0;
        this.f154172H2 += iSum02;
        this.f154173H3 += iSum03;
        this.f154174H4 += iSum04;
        this.f154175H5 += i8;
        this.f154176H6 += i9;
        this.H7 += i10;
        this.H8 += i11;
        this.xOff = 0;
        for (int i26 = 0; i26 < 16; i26++) {
            this.f154177X[i26] = 0;
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processLength(long j7) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f154177X;
        iArr[14] = (int) (j7 >>> 32);
        iArr[15] = (int) j7;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i7) {
        int i8 = (bArr[i7 + 3] & w0.f144910d) | (bArr[i7] << oms_ab.f122600i) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8);
        int[] iArr = this.f154177X;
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
        this.f154171H1 = 1779033703;
        this.f154172H2 = -1150833019;
        this.f154173H3 = 1013904242;
        this.f154174H4 = -1521486534;
        this.f154175H5 = 1359893119;
        this.f154176H6 = -1694144372;
        this.H7 = 528734635;
        this.H8 = 1541459225;
        this.xOff = 0;
        int i7 = 0;
        while (true) {
            int[] iArr = this.f154177X;
            if (i7 == iArr.length) {
                return;
            }
            iArr[i7] = 0;
            i7++;
        }
    }

    public SHA256Digest(SHA256Digest sHA256Digest) {
        super(sHA256Digest);
        this.f154177X = new int[64];
        copyIn(sHA256Digest);
    }

    public SHA256Digest(byte[] bArr) {
        super(bArr);
        this.f154177X = new int[64];
        this.f154171H1 = Pack.bigEndianToInt(bArr, 16);
        this.f154172H2 = Pack.bigEndianToInt(bArr, 20);
        this.f154173H3 = Pack.bigEndianToInt(bArr, 24);
        this.f154174H4 = Pack.bigEndianToInt(bArr, 28);
        this.f154175H5 = Pack.bigEndianToInt(bArr, 32);
        this.f154176H6 = Pack.bigEndianToInt(bArr, 36);
        this.H7 = Pack.bigEndianToInt(bArr, 40);
        this.H8 = Pack.bigEndianToInt(bArr, 44);
        this.xOff = Pack.bigEndianToInt(bArr, 48);
        for (int i7 = 0; i7 != this.xOff; i7++) {
            this.f154177X[i7] = Pack.bigEndianToInt(bArr, (i7 * 4) + 52);
        }
    }

    @Override // org.spongycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((SHA256Digest) memoable);
    }
}
