package org.spongycastle.crypto.digests;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.io.encoding.a;
import kotlin.jvm.internal.C7394o;
import kotlin.w0;
import okio.k0;
import org.spongycastle.crypto.ExtendedDigest;
import org.spongycastle.crypto.signers.PSSSigner;
import org.spongycastle.util.Memoable;

/* JADX INFO: loaded from: classes6.dex */
public class MD2Digest implements ExtendedDigest, Memoable {
    private static final int DIGEST_LENGTH = 16;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private static final byte[] f154111S = {41, 46, 67, -55, -94, -40, 124, 1, a.f140210i, 54, 84, -95, -20, -16, 6, oms_ab.f122599f, 98, -89, 5, -13, -64, -57, 115, -116, -104, -109, 43, -39, PSSSigner.TRAILER_IMPLICIT, 76, -126, -54, 30, -101, 87, 60, -3, -44, -32, oms_ab.f122602r, 103, 66, 111, oms_ab.f122600i, -118, oms_ab.f122609y, -27, 18, -66, 78, -60, -42, -38, -98, -34, 73, oms_ab.f122607w, -5, -11, -114, -69, 47, -18, 122, -87, 104, 121, -111, 21, -78, 7, k0.f150821a, -108, -62, 16, -119, 11, 34, 95, 33, C7394o.f140444b, C7394o.f140445c, 93, -102, 90, -112, 50, 39, 53, 62, -52, -25, -65, -9, -105, 3, -1, 25, oms_ab.f122604t, -77, 72, -91, -75, -47, -41, 94, -110, 42, -84, 86, -86, -58, 79, -72, 56, -46, -106, -92, 125, -74, 118, -4, 107, -30, -100, 116, 4, -15, 69, -99, 112, 89, 100, 113, -121, 32, -122, 91, -49, 101, -26, 45, -88, 2, 27, 96, 37, -83, -82, -80, -71, -10, 28, 70, 97, 105, 52, 64, 126, 15, 85, 71, -93, 35, -35, 81, -81, 58, -61, 92, -7, -50, -70, -59, -22, 38, 44, 83, 13, 110, -123, 40, -124, 9, -45, -33, -51, -12, 65, -127, 77, 82, 106, -36, 55, -56, 108, -63, -85, -6, 36, -31, 123, 8, oms_ab.f122597c, -67, -79, 74, 120, -120, -107, -117, -29, 99, -24, 109, -23, -53, -43, -2, 59, 0, 29, 57, -14, -17, -73, 14, 102, 88, -48, -28, -90, 119, 114, -8, -21, 117, 75, 10, oms_ab.f122601o, 68, 80, -76, -113, -19, 31, 26, -37, -103, -115, 51, -97, 17, -125, 20};

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private byte[] f154112C;
    private int COff;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private byte[] f154113M;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private byte[] f154114X;
    private int mOff;
    private int xOff;

    public MD2Digest() {
        this.f154114X = new byte[48];
        this.f154113M = new byte[16];
        this.f154112C = new byte[16];
        reset();
    }

    private void copyIn(MD2Digest mD2Digest) {
        byte[] bArr = mD2Digest.f154114X;
        System.arraycopy(bArr, 0, this.f154114X, 0, bArr.length);
        this.xOff = mD2Digest.xOff;
        byte[] bArr2 = mD2Digest.f154113M;
        System.arraycopy(bArr2, 0, this.f154113M, 0, bArr2.length);
        this.mOff = mD2Digest.mOff;
        byte[] bArr3 = mD2Digest.f154112C;
        System.arraycopy(bArr3, 0, this.f154112C, 0, bArr3.length);
        this.COff = mD2Digest.COff;
    }

    @Override // org.spongycastle.util.Memoable
    public Memoable copy() {
        return new MD2Digest(this);
    }

    @Override // org.spongycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i7) {
        int length = this.f154113M.length;
        int i8 = this.mOff;
        byte b7 = (byte) (length - i8);
        while (true) {
            byte[] bArr2 = this.f154113M;
            if (i8 >= bArr2.length) {
                processCheckSum(bArr2);
                processBlock(this.f154113M);
                processBlock(this.f154112C);
                System.arraycopy(this.f154114X, this.xOff, bArr, i7, 16);
                reset();
                return 16;
            }
            bArr2[i8] = b7;
            i8++;
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public String getAlgorithmName() {
        return "MD2";
    }

    @Override // org.spongycastle.crypto.ExtendedDigest
    public int getByteLength() {
        return 16;
    }

    @Override // org.spongycastle.crypto.Digest
    public int getDigestSize() {
        return 16;
    }

    protected void processBlock(byte[] bArr) {
        for (int i7 = 0; i7 < 16; i7++) {
            byte[] bArr2 = this.f154114X;
            bArr2[i7 + 16] = bArr[i7];
            bArr2[i7 + 32] = (byte) (bArr[i7] ^ bArr2[i7]);
        }
        int i8 = 0;
        for (int i9 = 0; i9 < 18; i9++) {
            for (int i10 = 0; i10 < 48; i10++) {
                byte[] bArr3 = this.f154114X;
                byte b7 = (byte) (f154111S[i8] ^ bArr3[i10]);
                bArr3[i10] = b7;
                i8 = b7 & w0.f144910d;
            }
            i8 = (i8 + i9) % 256;
        }
    }

    protected void processCheckSum(byte[] bArr) {
        byte b7 = this.f154112C[15];
        for (int i7 = 0; i7 < 16; i7++) {
            byte[] bArr2 = this.f154112C;
            b7 = (byte) (f154111S[(b7 ^ bArr[i7]) & 255] ^ bArr2[i7]);
            bArr2[i7] = b7;
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public void reset() {
        this.xOff = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f154114X;
            if (i7 == bArr.length) {
                break;
            }
            bArr[i7] = 0;
            i7++;
        }
        this.mOff = 0;
        int i8 = 0;
        while (true) {
            byte[] bArr2 = this.f154113M;
            if (i8 == bArr2.length) {
                break;
            }
            bArr2[i8] = 0;
            i8++;
        }
        this.COff = 0;
        int i9 = 0;
        while (true) {
            byte[] bArr3 = this.f154112C;
            if (i9 == bArr3.length) {
                return;
            }
            bArr3[i9] = 0;
            i9++;
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte b7) {
        byte[] bArr = this.f154113M;
        int i7 = this.mOff;
        int i8 = i7 + 1;
        this.mOff = i8;
        bArr[i7] = b7;
        if (i8 == 16) {
            processCheckSum(bArr);
            processBlock(this.f154113M);
            this.mOff = 0;
        }
    }

    @Override // org.spongycastle.crypto.Digest
    public void update(byte[] bArr, int i7, int i8) {
        while (this.mOff != 0 && i8 > 0) {
            update(bArr[i7]);
            i7++;
            i8--;
        }
        while (i8 > 16) {
            System.arraycopy(bArr, i7, this.f154113M, 0, 16);
            processCheckSum(this.f154113M);
            processBlock(this.f154113M);
            i8 -= 16;
            i7 += 16;
        }
        while (i8 > 0) {
            update(bArr[i7]);
            i7++;
            i8--;
        }
    }

    public MD2Digest(MD2Digest mD2Digest) {
        this.f154114X = new byte[48];
        this.f154113M = new byte[16];
        this.f154112C = new byte[16];
        copyIn(mD2Digest);
    }

    @Override // org.spongycastle.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((MD2Digest) memoable);
    }
}
