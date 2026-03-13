package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat128;
import org.spongycastle.math.raw.Nat256;

/* JADX INFO: loaded from: classes6.dex */
public class SecP128R1Field {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154489M = 4294967295L;

    /* JADX INFO: renamed from: P3, reason: collision with root package name */
    private static final int f154491P3 = -3;
    private static final int PExt7 = -4;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final int[] f154490P = {-1, -1, -1, -3};
    static final int[] PExt = {1, 0, 0, 4, -2, -1, 3, -4};
    private static final int[] PExtInv = {-1, -1, -1, -5, 1, 0, -4, 3};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat128.add(iArr, iArr2, iArr3) != 0 || (iArr3[3] == -3 && Nat128.gte(iArr3, f154490P))) {
            addPInvTo(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat256.add(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -4 && Nat256.gte(iArr3, PExt))) {
            int[] iArr4 = PExtInv;
            Nat.addTo(iArr4.length, iArr4, iArr3);
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (Nat.inc(4, iArr, iArr2) != 0 || (iArr2[3] == -3 && Nat128.gte(iArr2, f154490P))) {
            addPInvTo(iArr2);
        }
    }

    private static void addPInvTo(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154489M) + 1;
        iArr[0] = (int) j7;
        long j8 = j7 >> 32;
        if (j8 != 0) {
            long j9 = j8 + (((long) iArr[1]) & f154489M);
            iArr[1] = (int) j9;
            long j10 = (j9 >> 32) + (((long) iArr[2]) & f154489M);
            iArr[2] = (int) j10;
            j8 = j10 >> 32;
        }
        iArr[3] = (int) (j8 + (f154489M & ((long) iArr[3])) + 2);
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat128.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[3] == -3) {
            int[] iArr = f154490P;
            if (Nat128.gte(iArrFromBigInteger, iArr)) {
                Nat128.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            Nat.shiftDownBit(4, iArr, 0, iArr2);
        } else {
            Nat.shiftDownBit(4, iArr2, Nat128.add(iArr, f154490P, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = Nat128.createExt();
        Nat128.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat128.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -4 && Nat256.gte(iArr3, PExt))) {
            int[] iArr4 = PExtInv;
            Nat.addTo(iArr4.length, iArr4, iArr3);
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (Nat128.isZero(iArr)) {
            Nat128.zero(iArr2);
        } else {
            Nat128.sub(f154490P, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[0]) & f154489M;
        long j8 = ((long) iArr[1]) & f154489M;
        long j9 = ((long) iArr[2]) & f154489M;
        long j10 = ((long) iArr[3]) & f154489M;
        long j11 = ((long) iArr[4]) & f154489M;
        long j12 = ((long) iArr[5]) & f154489M;
        long j13 = ((long) iArr[6]) & f154489M;
        long j14 = ((long) iArr[7]) & f154489M;
        long j15 = j10 + j14;
        long j16 = j13 + (j14 << 1);
        long j17 = j9 + j16;
        long j18 = j12 + (j16 << 1);
        long j19 = j8 + j18;
        long j20 = j11 + (j18 << 1);
        long j21 = j7 + j20;
        iArr2[0] = (int) j21;
        long j22 = j19 + (j21 >>> 32);
        iArr2[1] = (int) j22;
        long j23 = j17 + (j22 >>> 32);
        iArr2[2] = (int) j23;
        long j24 = j15 + (j20 << 1) + (j23 >>> 32);
        iArr2[3] = (int) j24;
        reduce32((int) (j24 >>> 32), iArr2);
    }

    public static void reduce32(int i7, int[] iArr) {
        while (i7 != 0) {
            long j7 = ((long) i7) & f154489M;
            long j8 = (((long) iArr[0]) & f154489M) + j7;
            iArr[0] = (int) j8;
            long j9 = j8 >> 32;
            if (j9 != 0) {
                long j10 = j9 + (((long) iArr[1]) & f154489M);
                iArr[1] = (int) j10;
                long j11 = (j10 >> 32) + (((long) iArr[2]) & f154489M);
                iArr[2] = (int) j11;
                j9 = j11 >> 32;
            }
            long j12 = j9 + (f154489M & ((long) iArr[3])) + (j7 << 1);
            iArr[3] = (int) j12;
            i7 = (int) (j12 >> 32);
        }
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = Nat128.createExt();
        Nat128.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i7, int[] iArr2) {
        int[] iArrCreateExt = Nat128.createExt();
        Nat128.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            Nat128.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    private static void subPInvFrom(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154489M) - 1;
        iArr[0] = (int) j7;
        long j8 = j7 >> 32;
        if (j8 != 0) {
            long j9 = j8 + (((long) iArr[1]) & f154489M);
            iArr[1] = (int) j9;
            long j10 = (j9 >> 32) + (((long) iArr[2]) & f154489M);
            iArr[2] = (int) j10;
            j8 = j10 >> 32;
        }
        iArr[3] = (int) (j8 + ((f154489M & ((long) iArr[3])) - 2));
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat128.sub(iArr, iArr2, iArr3) != 0) {
            subPInvFrom(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.sub(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = PExtInv;
            Nat.subFrom(iArr4.length, iArr4, iArr3);
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (Nat.shiftUpBit(4, iArr, 0, iArr2) != 0 || (iArr2[3] == -3 && Nat128.gte(iArr2, f154490P))) {
            addPInvTo(iArr2);
        }
    }
}
