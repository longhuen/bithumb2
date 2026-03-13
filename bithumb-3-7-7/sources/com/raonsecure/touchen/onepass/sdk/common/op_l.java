package com.raonsecure.touchen.onepass.sdk.common;

import kotlin.jvm.internal.C7394o;
import kotlin.w0;

/* JADX INFO: loaded from: classes5.dex */
public class op_l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f123152f = 1859775393;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f123153g = -899497514;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f123154h = -1894007588;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f123155k = 20;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f123156x = 1518500249;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f123158e;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f123159o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f123160q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f123161s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f123162t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f123163u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f123164v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int[] f123166y = new int[80];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private byte[] f123165w = new byte[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f123157d = 0;

    public op_l() {
        c();
    }

    private /* synthetic */ int J(int i7, int i8, int i9) {
        return (i7 ^ i8) ^ i9;
    }

    private /* synthetic */ int M(int i7, int i8, int i9) {
        return (i7 & i9) | (i7 & i8) | (i8 & i9);
    }

    private /* synthetic */ int c(int i7, int i8) {
        return (i7 >>> (32 - i8)) | (i7 << i8);
    }

    private /* synthetic */ int c(int i7, int i8, int i9) {
        return ((~i7) & i9) | (i8 & i7);
    }

    public void J() {
        long j7 = this.f123164v << 3;
        c(C7394o.f140444b);
        while (this.f123157d != 0) {
            c((byte) 0);
        }
        c(j7);
        M();
    }

    protected void M() {
        for (int i7 = 16; i7 <= 79; i7++) {
            int[] iArr = this.f123166y;
            iArr[i7] = c(((iArr[i7 - 3] ^ iArr[i7 - 8]) ^ iArr[i7 - 14]) ^ iArr[i7 - 16], 1);
        }
        int i8 = this.f123160q;
        int i9 = this.f123162t;
        int i10 = this.f123163u;
        int i11 = this.f123158e;
        int i12 = this.f123161s;
        int i13 = 0;
        while (i13 <= 19) {
            int iC = f123156x + c(i8, 5) + c(i9, i10, i11) + i12 + this.f123166y[i13];
            int iC2 = c(i9, 30);
            i13++;
            i9 = i8;
            i8 = iC;
            i12 = i11;
            i11 = i10;
            i10 = iC2;
        }
        int i14 = 20;
        while (i14 <= 39) {
            int iC3 = f123152f + c(i8, 5) + J(i9, i10, i11) + i12 + this.f123166y[i14];
            int iC4 = c(i9, 30);
            i14++;
            i9 = i8;
            i8 = iC3;
            i12 = i11;
            i11 = i10;
            i10 = iC4;
        }
        int i15 = 40;
        while (i15 <= 59) {
            int iC5 = f123154h + c(i8, 5) + M(i9, i10, i11) + i12 + this.f123166y[i15];
            int iC6 = c(i9, 30);
            i15++;
            i9 = i8;
            i8 = iC5;
            i12 = i11;
            i11 = i10;
            i10 = iC6;
        }
        int i16 = 60;
        while (i16 <= 79) {
            int iC7 = f123153g + c(i8, 5) + J(i9, i10, i11) + i12 + this.f123166y[i16];
            int iC8 = c(i9, 30);
            i16++;
            i9 = i8;
            i8 = iC7;
            i12 = i11;
            i11 = i10;
            i10 = iC8;
        }
        this.f123160q += i8;
        this.f123162t += i9;
        this.f123163u += i10;
        this.f123158e += i11;
        this.f123161s += i12;
        this.f123159o = 0;
        int i17 = 0;
        while (true) {
            int[] iArr2 = this.f123166y;
            if (i17 == iArr2.length) {
                return;
            }
            iArr2[i17] = 0;
            i17++;
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    protected void m847c(byte[] bArr, int i7) {
        int[] iArr = this.f123166y;
        int i8 = this.f123159o;
        int i9 = i8 + 1;
        this.f123159o = i9;
        iArr[i8] = (bArr[i7 + 3] & w0.f144910d) | ((bArr[i7] & w0.f144910d) << 24) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8);
        if (i9 == 16) {
            M();
        }
    }

    private /* synthetic */ void c(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) (i7 >>> 24);
        bArr[i8 + 1] = (byte) (i7 >>> 16);
        bArr[i8 + 2] = (byte) (i7 >>> 8);
        bArr[i8 + 3] = (byte) i7;
    }

    protected void c(long j7) {
        if (this.f123159o > 14) {
            M();
        }
        int[] iArr = this.f123166y;
        iArr[14] = (int) (j7 >>> 32);
        iArr[15] = (int) j7;
    }

    public int c(byte[] bArr, int i7) {
        J();
        c(this.f123160q, bArr, i7);
        c(this.f123162t, bArr, i7 + 4);
        c(this.f123163u, bArr, i7 + 8);
        c(this.f123158e, bArr, i7 + 12);
        c(this.f123161s, bArr, i7 + 16);
        c();
        return 20;
    }

    public void c() {
        this.f123164v = 0L;
        this.f123157d = 0;
        int i7 = 0;
        while (true) {
            byte[] bArr = this.f123165w;
            if (i7 >= bArr.length) {
                break;
            }
            bArr[i7] = 0;
            i7++;
        }
        this.f123160q = 1732584193;
        this.f123162t = -271733879;
        this.f123163u = -1732584194;
        this.f123158e = 271733878;
        this.f123161s = -1009589776;
        this.f123159o = 0;
        int i8 = 0;
        while (true) {
            int[] iArr = this.f123166y;
            if (i8 == iArr.length) {
                return;
            }
            iArr[i8] = 0;
            i8++;
        }
    }

    public void c(byte b7) {
        byte[] bArr = this.f123165w;
        int i7 = this.f123157d;
        int i8 = i7 + 1;
        this.f123157d = i8;
        bArr[i7] = b7;
        if (i8 == bArr.length) {
            m847c(bArr, 0);
            this.f123157d = 0;
        }
        this.f123164v++;
    }

    public void c(byte[] bArr, int i7, int i8) {
        while (this.f123157d != 0 && i8 > 0) {
            c(bArr[i7]);
            i8--;
            i7++;
        }
        while (i8 > this.f123165w.length) {
            m847c(bArr, i7);
            byte[] bArr2 = this.f123165w;
            i7 += bArr2.length;
            i8 -= bArr2.length;
            this.f123164v += (long) bArr2.length;
        }
        while (i8 > 0) {
            c(bArr[i7]);
            i8--;
            i7++;
        }
    }

    public byte[] c(byte[] bArr) {
        byte[] bArr2 = new byte[20];
        c(bArr, 0, bArr.length);
        c(bArr2, 0);
        return bArr2;
    }

    public void c(byte[] bArr, byte[] bArr2) {
        c(bArr2, 0, bArr2.length);
        c(bArr, 0);
    }
}
