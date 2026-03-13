package com.raonsecure.oms.auth.utility.crypto;

import kotlin.jvm.internal.C7394o;
import kotlin.w0;

/* JADX INFO: loaded from: classes5.dex */
public class oms_l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f122788e = -1894007588;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f122789q = 20;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f122790w = 1518500249;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f122791x = 1859775393;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f122792y = -899497514;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f122794c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f122796i;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f122797o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f122798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f122799s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f122801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f122802v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f122795f = new int[80];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte[] f122800t = new byte[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f122793b = 0;

    public oms_l() {
        m();
    }

    private /* synthetic */ int L(int i7, int i8) {
        return (i7 >>> (32 - i8)) | (i7 << i8);
    }

    private /* synthetic */ int j(int i7, int i8, int i9) {
        return (i7 & i9) | (i7 & i8) | (i8 & i9);
    }

    private /* synthetic */ int m(int i7, int i8, int i9) {
        return (i7 ^ i8) ^ i9;
    }

    private /* synthetic */ int L(int i7, int i8, int i9) {
        return ((~i7) & i9) | (i8 & i7);
    }

    protected void j() {
        for (int i7 = 16; i7 <= 79; i7++) {
            int[] iArr = this.f122795f;
            iArr[i7] = L(((iArr[i7 - 3] ^ iArr[i7 - 8]) ^ iArr[i7 - 14]) ^ iArr[i7 - 16], 1);
        }
        int i8 = this.f122794c;
        int i9 = this.f122796i;
        int i10 = this.f122797o;
        int i11 = this.f122798r;
        int i12 = this.f122802v;
        int i13 = 0;
        while (i13 <= 19) {
            int iL = f122790w + L(i8, 5) + L(i9, i10, i11) + i12 + this.f122795f[i13];
            int iL2 = L(i9, 30);
            i13++;
            i9 = i8;
            i8 = iL;
            i12 = i11;
            i11 = i10;
            i10 = iL2;
        }
        int i14 = 20;
        while (i14 <= 39) {
            int iL3 = f122791x + L(i8, 5) + m(i9, i10, i11) + i12 + this.f122795f[i14];
            int iL4 = L(i9, 30);
            i14++;
            i9 = i8;
            i8 = iL3;
            i12 = i11;
            i11 = i10;
            i10 = iL4;
        }
        int i15 = 40;
        while (i15 <= 59) {
            int iL5 = f122788e + L(i8, 5) + j(i9, i10, i11) + i12 + this.f122795f[i15];
            int iL6 = L(i9, 30);
            i15++;
            i9 = i8;
            i8 = iL5;
            i12 = i11;
            i11 = i10;
            i10 = iL6;
        }
        int i16 = 60;
        while (i16 <= 79) {
            int iL7 = f122792y + L(i8, 5) + m(i9, i10, i11) + i12 + this.f122795f[i16];
            int iL8 = L(i9, 30);
            i16++;
            i9 = i8;
            i8 = iL7;
            i12 = i11;
            i11 = i10;
            i10 = iL8;
        }
        this.f122794c += i8;
        this.f122796i += i9;
        this.f122797o += i10;
        this.f122798r += i11;
        this.f122802v += i12;
        this.f122801u = 0;
        int i17 = 0;
        while (true) {
            int[] iArr2 = this.f122795f;
            if (i17 == iArr2.length) {
                return;
            }
            iArr2[i17] = 0;
            i17++;
        }
    }

    public void m() {
        this.f122799s = 0L;
        this.f122793b = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f122800t;
            if (i7 >= bArr.length) {
                break;
            }
            bArr[i7] = 0;
            i7++;
        }
        this.f122794c = 1732584193;
        this.f122796i = -271733879;
        this.f122797o = -1732584194;
        this.f122798r = 271733878;
        this.f122802v = -1009589776;
        this.f122801u = 0;
        int i8 = 0;
        while (true) {
            int[] iArr = this.f122795f;
            if (i8 == iArr.length) {
                return;
            }
            iArr[i8] = 0;
            i8++;
        }
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    protected void m764L(byte[] bArr, int i7) {
        int[] iArr = this.f122795f;
        int i8 = this.f122801u;
        int i9 = i8 + 1;
        this.f122801u = i9;
        iArr[i8] = (bArr[i7 + 3] & w0.f144910d) | ((bArr[i7] & w0.f144910d) << 24) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8);
        if (i9 == 16) {
            j();
        }
    }

    private /* synthetic */ void L(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) (i7 >>> 24);
        bArr[i8 + 1] = (byte) (i7 >>> 16);
        bArr[i8 + 2] = (byte) (i7 >>> 8);
        bArr[i8 + 3] = (byte) i7;
    }

    protected void L(long j7) {
        if (this.f122801u > 14) {
            j();
        }
        int[] iArr = this.f122795f;
        iArr[14] = (int) (j7 >>> 32);
        iArr[15] = (int) j7;
    }

    public int L(byte[] bArr, int i7) {
        L();
        L(this.f122794c, bArr, i7);
        L(this.f122796i, bArr, i7 + 4);
        L(this.f122797o, bArr, i7 + 8);
        L(this.f122798r, bArr, i7 + 12);
        L(this.f122802v, bArr, i7 + 16);
        m();
        return 20;
    }

    public void L(byte b7) {
        byte[] bArr = this.f122800t;
        int i7 = this.f122793b;
        int i8 = i7 + 1;
        this.f122793b = i8;
        bArr[i7] = b7;
        if (i8 == bArr.length) {
            m764L(bArr, 0);
            this.f122793b = 0;
        }
        this.f122799s++;
    }

    public void L(byte[] bArr, int i7, int i8) {
        while (this.f122793b != 0 && i8 > 0) {
            L(bArr[i7]);
            i8--;
            i7++;
        }
        while (i8 > this.f122800t.length) {
            m764L(bArr, i7);
            byte[] bArr2 = this.f122800t;
            i7 += bArr2.length;
            i8 -= bArr2.length;
            this.f122799s += (long) bArr2.length;
        }
        while (i8 > 0) {
            L(bArr[i7]);
            i8--;
            i7++;
        }
    }

    public void L() {
        long j7 = this.f122799s << 3;
        L(C7394o.f140444b);
        while (this.f122793b != 0) {
            L((byte) 0);
        }
        L(j7);
        j();
    }

    public byte[] L(byte[] bArr) {
        byte[] bArr2 = new byte[20];
        L(bArr, 0, bArr.length);
        L(bArr2, 0);
        return bArr2;
    }

    public void L(byte[] bArr, byte[] bArr2) {
        L(bArr2, 0, bArr2.length);
        L(bArr, 0);
    }
}
