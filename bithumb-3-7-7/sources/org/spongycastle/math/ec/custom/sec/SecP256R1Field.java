package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat256;

/* JADX INFO: loaded from: classes6.dex */
public class SecP256R1Field {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154533M = 4294967295L;
    private static final int P7 = -1;
    private static final int PExt15 = -1;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final int[] f154534P = {-1, -1, -1, 0, 0, 0, 1, -1};
    static final int[] PExt = {1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat256.add(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && Nat256.gte(iArr3, f154534P))) {
            addPInvTo(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.add(16, iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && Nat.gte(16, iArr3, PExt))) {
            Nat.subFrom(16, PExt, iArr3);
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (Nat.inc(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && Nat256.gte(iArr2, f154534P))) {
            addPInvTo(iArr2);
        }
    }

    private static void addPInvTo(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154533M) + 1;
        iArr[0] = (int) j7;
        long j8 = j7 >> 32;
        if (j8 != 0) {
            long j9 = j8 + (((long) iArr[1]) & f154533M);
            iArr[1] = (int) j9;
            long j10 = (j9 >> 32) + (((long) iArr[2]) & f154533M);
            iArr[2] = (int) j10;
            j8 = j10 >> 32;
        }
        long j11 = j8 + ((((long) iArr[3]) & f154533M) - 1);
        iArr[3] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[4]) & f154533M);
            iArr[4] = (int) j13;
            long j14 = (j13 >> 32) + (((long) iArr[5]) & f154533M);
            iArr[5] = (int) j14;
            j12 = j14 >> 32;
        }
        long j15 = j12 + ((((long) iArr[6]) & f154533M) - 1);
        iArr[6] = (int) j15;
        iArr[7] = (int) ((j15 >> 32) + (f154533M & ((long) iArr[7])) + 1);
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat256.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[7] == -1) {
            int[] iArr = f154534P;
            if (Nat256.gte(iArrFromBigInteger, iArr)) {
                Nat256.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            Nat.shiftDownBit(8, iArr, 0, iArr2);
        } else {
            Nat.shiftDownBit(8, iArr2, Nat256.add(iArr, f154534P, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = Nat256.createExt();
        Nat256.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat256.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && Nat.gte(16, iArr3, PExt))) {
            Nat.subFrom(16, PExt, iArr3);
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (Nat256.isZero(iArr)) {
            Nat256.zero(iArr2);
        } else {
            Nat256.sub(f154534P, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[8]) & f154533M;
        long j8 = ((long) iArr[9]) & f154533M;
        long j9 = ((long) iArr[10]) & f154533M;
        long j10 = ((long) iArr[11]) & f154533M;
        long j11 = ((long) iArr[12]) & f154533M;
        long j12 = ((long) iArr[13]) & f154533M;
        long j13 = ((long) iArr[14]) & f154533M;
        long j14 = ((long) iArr[15]) & f154533M;
        long j15 = j7 - 6;
        long j16 = j15 + j8;
        long j17 = j8 + j9;
        long j18 = (j9 + j10) - j14;
        long j19 = j10 + j11;
        long j20 = j11 + j12;
        long j21 = j12 + j13;
        long j22 = j13 + j14;
        long j23 = (((((long) iArr[0]) & f154533M) + j16) - j19) - j21;
        iArr2[0] = (int) j23;
        long j24 = (j23 >> 32) + ((((((long) iArr[1]) & f154533M) + j17) - j20) - j22);
        iArr2[1] = (int) j24;
        long j25 = (j24 >> 32) + (((((long) iArr[2]) & f154533M) + j18) - j21);
        iArr2[2] = (int) j25;
        long j26 = (j25 >> 32) + (((((((long) iArr[3]) & f154533M) + (j19 << 1)) + j12) - j14) - j16);
        iArr2[3] = (int) j26;
        long j27 = (j26 >> 32) + ((((((long) iArr[4]) & f154533M) + (j20 << 1)) + j13) - j17);
        iArr2[4] = (int) j27;
        long j28 = (j27 >> 32) + (((((long) iArr[5]) & f154533M) + (j21 << 1)) - j18);
        iArr2[5] = (int) j28;
        long j29 = (j28 >> 32) + ((((((long) iArr[6]) & f154533M) + (j22 << 1)) + j21) - j16);
        iArr2[6] = (int) j29;
        long j30 = (j29 >> 32) + (((((((long) iArr[7]) & f154533M) + (j14 << 1)) + j15) - j18) - j20);
        iArr2[7] = (int) j30;
        reduce32((int) ((j30 >> 32) + 6), iArr2);
    }

    public static void reduce32(int i7, int[] iArr) {
        long j7;
        if (i7 != 0) {
            long j8 = ((long) i7) & f154533M;
            long j9 = (((long) iArr[0]) & f154533M) + j8;
            iArr[0] = (int) j9;
            long j10 = j9 >> 32;
            if (j10 != 0) {
                long j11 = j10 + (((long) iArr[1]) & f154533M);
                iArr[1] = (int) j11;
                long j12 = (j11 >> 32) + (((long) iArr[2]) & f154533M);
                iArr[2] = (int) j12;
                j10 = j12 >> 32;
            }
            long j13 = j10 + ((((long) iArr[3]) & f154533M) - j8);
            iArr[3] = (int) j13;
            long j14 = j13 >> 32;
            if (j14 != 0) {
                long j15 = j14 + (((long) iArr[4]) & f154533M);
                iArr[4] = (int) j15;
                long j16 = (j15 >> 32) + (((long) iArr[5]) & f154533M);
                iArr[5] = (int) j16;
                j14 = j16 >> 32;
            }
            long j17 = j14 + ((((long) iArr[6]) & f154533M) - j8);
            iArr[6] = (int) j17;
            long j18 = (j17 >> 32) + (f154533M & ((long) iArr[7])) + j8;
            iArr[7] = (int) j18;
            j7 = j18 >> 32;
        } else {
            j7 = 0;
        }
        if (j7 != 0 || (iArr[7] == -1 && Nat256.gte(iArr, f154534P))) {
            addPInvTo(iArr);
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = Nat256.createExt();
        Nat256.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i7, int[] iArr2) {
        int[] iArrCreateExt = Nat256.createExt();
        Nat256.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            Nat256.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    private static void subPInvFrom(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154533M) - 1;
        iArr[0] = (int) j7;
        long j8 = j7 >> 32;
        if (j8 != 0) {
            long j9 = j8 + (((long) iArr[1]) & f154533M);
            iArr[1] = (int) j9;
            long j10 = (j9 >> 32) + (((long) iArr[2]) & f154533M);
            iArr[2] = (int) j10;
            j8 = j10 >> 32;
        }
        long j11 = j8 + (((long) iArr[3]) & f154533M) + 1;
        iArr[3] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[4]) & f154533M);
            iArr[4] = (int) j13;
            long j14 = (j13 >> 32) + (((long) iArr[5]) & f154533M);
            iArr[5] = (int) j14;
            j12 = j14 >> 32;
        }
        long j15 = j12 + (((long) iArr[6]) & f154533M) + 1;
        iArr[6] = (int) j15;
        iArr[7] = (int) ((j15 >> 32) + ((f154533M & ((long) iArr[7])) - 1));
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat256.sub(iArr, iArr2, iArr3) != 0) {
            subPInvFrom(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.sub(16, iArr, iArr2, iArr3) != 0) {
            Nat.addTo(16, PExt, iArr3);
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (Nat.shiftUpBit(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && Nat256.gte(iArr2, f154534P))) {
            addPInvTo(iArr2);
        }
    }
}
