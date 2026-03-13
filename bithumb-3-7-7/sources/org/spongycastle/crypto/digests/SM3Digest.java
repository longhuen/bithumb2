package org.spongycastle.crypto.digests;

import kotlin.w0;
import org.spongycastle.util.Memoable;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public class SM3Digest extends GeneralDigest {
    private static final int BLOCK_SIZE = 16;
    private static final int DIGEST_LENGTH = 32;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private static final int[] f154178T = new int[64];

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int[] f154179V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int[] f154180W;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    private int[] f154181W1;
    private int[] inwords;
    private int xOff;

    static {
        int i7;
        int i8 = 0;
        while (true) {
            if (i8 >= 16) {
                break;
            }
            f154178T[i8] = (2043430169 >>> (32 - i8)) | (2043430169 << i8);
            i8++;
        }
        for (i7 = 16; i7 < 64; i7++) {
            int i9 = i7 % 32;
            f154178T[i7] = (2055708042 >>> (32 - i9)) | (2055708042 << i9);
        }
    }

    public SM3Digest() {
        this.f154179V = new int[8];
        this.inwords = new int[16];
        this.f154180W = new int[68];
        this.f154181W1 = new int[64];
        reset();
    }

    private int FF0(int i7, int i8, int i9) {
        return (i7 ^ i8) ^ i9;
    }

    private int FF1(int i7, int i8, int i9) {
        return (i7 & i9) | (i7 & i8) | (i8 & i9);
    }

    private int GG0(int i7, int i8, int i9) {
        return (i7 ^ i8) ^ i9;
    }

    private int GG1(int i7, int i8, int i9) {
        return ((~i7) & i9) | (i8 & i7);
    }

    private int P0(int i7) {
        return (i7 ^ ((i7 << 9) | (i7 >>> 23))) ^ ((i7 << 17) | (i7 >>> 15));
    }

    private int P1(int i7) {
        return (i7 ^ ((i7 << 15) | (i7 >>> 17))) ^ ((i7 << 23) | (i7 >>> 9));
    }

    private void copyIn(SM3Digest sM3Digest) {
        int[] iArr = sM3Digest.f154179V;
        int[] iArr2 = this.f154179V;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
        int[] iArr3 = sM3Digest.inwords;
        int[] iArr4 = this.inwords;
        System.arraycopy(iArr3, 0, iArr4, 0, iArr4.length);
        this.xOff = sM3Digest.xOff;
    }

    @Override // org.spongycastle.util.Memoable
    public Memoable copy() {
        return new SM3Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        finish();
        Pack.intToBigEndian(this.f154179V[0], bArr, i7);
        Pack.intToBigEndian(this.f154179V[1], bArr, i7 + 4);
        Pack.intToBigEndian(this.f154179V[2], bArr, i7 + 8);
        Pack.intToBigEndian(this.f154179V[3], bArr, i7 + 12);
        Pack.intToBigEndian(this.f154179V[4], bArr, i7 + 16);
        Pack.intToBigEndian(this.f154179V[5], bArr, i7 + 20);
        Pack.intToBigEndian(this.f154179V[6], bArr, i7 + 24);
        Pack.intToBigEndian(this.f154179V[7], bArr, i7 + 28);
        reset();
        return 32;
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "SM3";
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 32;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for (int i7 = 0; i7 < 16; i7++) {
            this.f154180W[i7] = this.inwords[i7];
        }
        for (int i8 = 16; i8 < 68; i8++) {
            int[] iArr = this.f154180W;
            int i9 = iArr[i8 - 3];
            int i10 = iArr[i8 - 13];
            iArr[i8] = (P1(((i9 >>> 17) | (i9 << 15)) ^ (iArr[i8 - 16] ^ iArr[i8 - 9])) ^ ((i10 >>> 25) | (i10 << 7))) ^ this.f154180W[i8 - 6];
        }
        for (int i11 = 0; i11 < 64; i11++) {
            int[] iArr2 = this.f154181W1;
            int[] iArr3 = this.f154180W;
            iArr2[i11] = iArr3[i11 + 4] ^ iArr3[i11];
        }
        int[] iArr4 = this.f154179V;
        int i12 = iArr4[0];
        int i13 = iArr4[1];
        int i14 = iArr4[2];
        int i15 = iArr4[3];
        int iP0 = iArr4[4];
        int i16 = iArr4[5];
        int i17 = iArr4[6];
        int i18 = iArr4[7];
        int i19 = i17;
        int i20 = 0;
        while (i20 < 16) {
            int i21 = (i12 << 12) | (i12 >>> 20);
            int i22 = i21 + iP0 + f154178T[i20];
            int i23 = (i22 << 7) | (i22 >>> 25);
            int iFF0 = FF0(i12, i13, i14) + i15 + (i23 ^ i21) + this.f154181W1[i20];
            int iGG0 = GG0(iP0, i16, i19) + i18 + i23 + this.f154180W[i20];
            int i24 = (i13 << 9) | (i13 >>> 23);
            i20++;
            int i25 = iP0;
            iP0 = P0(iGG0);
            i18 = i19;
            i19 = (i16 << 19) | (i16 >>> 13);
            i16 = i25;
            i13 = i12;
            i12 = iFF0;
            i15 = i14;
            i14 = i24;
        }
        int i26 = i18;
        int i27 = i15;
        int i28 = i19;
        int i29 = i14;
        int i30 = i13;
        int i31 = i12;
        int i32 = 16;
        while (i32 < 64) {
            int i33 = (i31 << 12) | (i31 >>> 20);
            int i34 = i33 + iP0 + f154178T[i32];
            int i35 = (i34 << 7) | (i34 >>> 25);
            int iFF1 = FF1(i31, i30, i29) + i27 + (i35 ^ i33) + this.f154181W1[i32];
            int iGG1 = GG1(iP0, i16, i28) + i26 + i35 + this.f154180W[i32];
            int i36 = (i30 >>> 23) | (i30 << 9);
            int i37 = (i16 << 19) | (i16 >>> 13);
            i32++;
            i16 = iP0;
            iP0 = P0(iGG1);
            i26 = i28;
            i28 = i37;
            i30 = i31;
            i31 = iFF1;
            i27 = i29;
            i29 = i36;
        }
        int[] iArr5 = this.f154179V;
        iArr5[0] = iArr5[0] ^ i31;
        iArr5[1] = iArr5[1] ^ i30;
        iArr5[2] = iArr5[2] ^ i29;
        iArr5[3] = iArr5[3] ^ i27;
        iArr5[4] = iArr5[4] ^ iP0;
        iArr5[5] = iArr5[5] ^ i16;
        iArr5[6] = i28 ^ iArr5[6];
        iArr5[7] = iArr5[7] ^ i26;
        this.xOff = 0;
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processLength(long j7) {
        int i7 = this.xOff;
        if (i7 > 14) {
            this.inwords[i7] = 0;
            this.xOff = i7 + 1;
            processBlock();
        }
        while (true) {
            int i8 = this.xOff;
            if (i8 >= 14) {
                int[] iArr = this.inwords;
                iArr[i8] = (int) (j7 >>> 32);
                this.xOff = i8 + 2;
                iArr[i8 + 1] = (int) j7;
                return;
            }
            this.inwords[i8] = 0;
            this.xOff = i8 + 1;
        }
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i7) {
        int i8 = (bArr[i7 + 3] & w0.f144910d) | ((bArr[i7] & w0.f144910d) << 24) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8);
        int[] iArr = this.inwords;
        int i9 = this.xOff;
        iArr[i9] = i8;
        int i10 = i9 + 1;
        this.xOff = i10;
        if (i10 >= 16) {
            processBlock();
        }
    }

    @Override // org.spongycastle.util.Memoable
    public void reset(Memoable memoable) {
        SM3Digest sM3Digest = (SM3Digest) memoable;
        super.copyIn((GeneralDigest) sM3Digest);
        copyIn(sM3Digest);
    }

    @Override // org.spongycastle.crypto.digests.GeneralDigest, org.spongycastle.crypto.Digest
    public void reset() {
        super.reset();
        int[] iArr = this.f154179V;
        iArr[0] = 1937774191;
        iArr[1] = 1226093241;
        iArr[2] = 388252375;
        iArr[3] = -628488704;
        iArr[4] = -1452330820;
        iArr[5] = 372324522;
        iArr[6] = -477237683;
        iArr[7] = -1325724082;
        this.xOff = 0;
    }

    public SM3Digest(SM3Digest sM3Digest) {
        super(sM3Digest);
        this.f154179V = new int[8];
        this.inwords = new int[16];
        this.f154180W = new int[68];
        this.f154181W1 = new int[64];
        copyIn(sM3Digest);
    }
}
