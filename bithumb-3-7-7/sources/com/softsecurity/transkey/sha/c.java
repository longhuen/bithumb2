package com.softsecurity.transkey.sha;

import com.softsecurity.transkey.C6919x;
import java.io.PrintStream;
import kotlin.jvm.internal.C7394o;
import kotlin.w0;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f127090a = {1732584193, -271733879, -1732584194, 271733878, -1009589776};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f127091b = new int[5];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f127092c = new int[80];

    private synchronized /* synthetic */ int a(int i7, int i8, int i9) {
        return (i7 ^ i8) ^ i9;
    }

    private synchronized /* synthetic */ int b(int i7, int i8, int i9) {
        return ((~i7) & i9) | (i8 & i7);
    }

    private static /* synthetic */ String c(byte[] bArr) {
        String string = "";
        int i7 = 0;
        while (i7 < bArr.length) {
            StringBuilder sbInsert = new StringBuilder().insert(0, string);
            String strI = i(bArr[i7]);
            i7++;
            sbInsert.append(strI);
            string = sbInsert.toString();
        }
        return string;
    }

    private /* synthetic */ byte[] d(byte[] bArr) {
        int i7;
        int i8;
        int length = bArr.length;
        int i9 = length % 64;
        if (i9 < 56) {
            i7 = 55 - i9;
            i8 = (length - i9) + 64;
        } else if (i9 == 56) {
            i8 = length + 72;
            i7 = 63;
        } else {
            i7 = 119 - i9;
            i8 = ((length + 64) - i9) + 64;
        }
        byte[] bArr2 = new byte[i8];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        int i10 = length + 1;
        bArr2[length] = C7394o.f140444b;
        int i11 = 0;
        while (i11 < i7) {
            i11++;
            bArr2[i10] = 0;
            i10++;
        }
        long j7 = ((long) length) * 8;
        bArr2[i10] = (byte) (j7 >> 56);
        bArr2[i10 + 1] = (byte) (255 & (j7 >> 48));
        bArr2[i10 + 2] = (byte) ((j7 >> 40) & 255);
        bArr2[i10 + 3] = (byte) ((j7 >> 32) & 255);
        bArr2[i10 + 4] = (byte) ((j7 >> 24) & 255);
        bArr2[i10 + 5] = (byte) ((j7 >> 16) & 255);
        bArr2[i10 + 6] = (byte) ((j7 >> 8) & 255);
        bArr2[i10 + 7] = (byte) (j7 & 255);
        return bArr2;
    }

    private synchronized /* synthetic */ int e(int i7, int i8) {
        return (i7 >>> (32 - i8)) | (i7 << i8);
    }

    private synchronized /* synthetic */ int f(int i7, int i8, int i9) {
        return (i7 & i9) | (i7 & i8) | (i8 & i9);
    }

    private /* synthetic */ int g(byte[] bArr) {
        int[] iArr = this.f127090a;
        System.arraycopy(iArr, 0, this.f127091b, 0, iArr.length);
        byte[] bArrD = d(bArr);
        int length = bArrD.length / 64;
        int i7 = 0;
        while (i7 < length) {
            for (int i8 = 0; i8 < 16; i8++) {
                this.f127092c[i8] = h(bArrD, (i7 * 64) + (i8 * 4));
            }
            i7++;
            k();
        }
        return 20;
    }

    private /* synthetic */ int h(byte[] bArr, int i7) {
        return (bArr[i7 + 3] & w0.f144910d) | ((bArr[i7] & w0.f144910d) << 24) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8);
    }

    private static /* synthetic */ String i(byte b7) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        return new String(new char[]{cArr[(b7 >>> 4) & 15], cArr[b7 & 15]});
    }

    private /* synthetic */ void k() {
        for (int i7 = 16; i7 <= 79; i7++) {
            int[] iArr = this.f127092c;
            iArr[i7] = e(((iArr[i7 - 3] ^ iArr[i7 - 8]) ^ iArr[i7 - 14]) ^ iArr[i7 - 16], 1);
        }
        int[] iArr2 = new int[5];
        for (int i8 = 0; i8 < 5; i8++) {
            iArr2[i8] = this.f127091b[i8];
        }
        int i9 = 0;
        while (i9 <= 19) {
            int iE = e(iArr2[0], 5) + b(iArr2[1], iArr2[2], iArr2[3]) + iArr2[4] + this.f127092c[i9] + 1518500249;
            iArr2[4] = iArr2[3];
            iArr2[3] = iArr2[2];
            iArr2[2] = e(iArr2[1], 30);
            iArr2[1] = iArr2[0];
            i9++;
            iArr2[0] = iE;
        }
        int i10 = 20;
        while (i10 <= 39) {
            int iE2 = e(iArr2[0], 5) + a(iArr2[1], iArr2[2], iArr2[3]) + iArr2[4] + this.f127092c[i10] + 1859775393;
            iArr2[4] = iArr2[3];
            iArr2[3] = iArr2[2];
            iArr2[2] = e(iArr2[1], 30);
            iArr2[1] = iArr2[0];
            i10++;
            iArr2[0] = iE2;
        }
        int i11 = 40;
        while (i11 <= 59) {
            int iE3 = (((e(iArr2[0], 5) + f(iArr2[1], iArr2[2], iArr2[3])) + iArr2[4]) + this.f127092c[i11]) - 1894007588;
            iArr2[4] = iArr2[3];
            iArr2[3] = iArr2[2];
            iArr2[2] = e(iArr2[1], 30);
            iArr2[1] = iArr2[0];
            i11++;
            iArr2[0] = iE3;
        }
        int i12 = 60;
        while (i12 <= 79) {
            int iE4 = (((e(iArr2[0], 5) + a(iArr2[1], iArr2[2], iArr2[3])) + iArr2[4]) + this.f127092c[i12]) - 899497514;
            iArr2[4] = iArr2[3];
            iArr2[3] = iArr2[2];
            iArr2[2] = e(iArr2[1], 30);
            iArr2[1] = iArr2[0];
            i12++;
            iArr2[0] = iE4;
        }
        for (int i13 = 0; i13 < 5; i13++) {
            int[] iArr3 = this.f127091b;
            iArr3[i13] = iArr3[i13] + iArr2[i13];
        }
        int i14 = 0;
        while (true) {
            int[] iArr4 = this.f127092c;
            if (i14 >= iArr4.length) {
                return;
            }
            iArr4[i14] = 0;
            i14++;
        }
    }

    private /* synthetic */ void l(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) (i7 >>> 24);
        bArr[i8 + 1] = (byte) (i7 >>> 16);
        bArr[i8 + 2] = (byte) (i7 >>> 8);
        bArr[i8 + 3] = (byte) i7;
    }

    public static void n(String[] strArr) {
        String strA = C6919x.a("h");
        PrintStream printStream = System.out;
        printStream.println(strA);
        printStream.println(new c().j(strA.getBytes()));
    }

    public String j(byte[] bArr) {
        return c(m(bArr));
    }

    public byte[] m(byte[] bArr) {
        g(bArr);
        byte[] bArr2 = new byte[20];
        int i7 = 0;
        while (true) {
            int[] iArr = this.f127091b;
            if (i7 >= iArr.length) {
                return bArr2;
            }
            l(iArr[i7], bArr2, i7 * 4);
            i7++;
        }
    }
}
