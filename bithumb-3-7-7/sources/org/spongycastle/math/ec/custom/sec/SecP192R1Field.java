package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat192;

/* JADX INFO: loaded from: classes6.dex */
public class SecP192R1Field {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154512M = 4294967295L;

    /* JADX INFO: renamed from: P5, reason: collision with root package name */
    private static final int f154514P5 = -1;
    private static final int PExt11 = -1;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final int[] f154513P = {-1, -1, -2, -1, -1, -1};
    static final int[] PExt = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};
    private static final int[] PExtInv = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat192.add(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && Nat192.gte(iArr3, f154513P))) {
            addPInvTo(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.add(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && Nat.gte(12, iArr3, PExt))) {
            int[] iArr4 = PExtInv;
            if (Nat.addTo(iArr4.length, iArr4, iArr3) != 0) {
                Nat.incAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (Nat.inc(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && Nat192.gte(iArr2, f154513P))) {
            addPInvTo(iArr2);
        }
    }

    private static void addPInvTo(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154512M) + 1;
        iArr[0] = (int) j7;
        long j8 = j7 >> 32;
        if (j8 != 0) {
            long j9 = j8 + (((long) iArr[1]) & f154512M);
            iArr[1] = (int) j9;
            j8 = j9 >> 32;
        }
        long j10 = j8 + (f154512M & ((long) iArr[2])) + 1;
        iArr[2] = (int) j10;
        if ((j10 >> 32) != 0) {
            Nat.incAt(6, iArr, 3);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat192.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[5] == -1) {
            int[] iArr = f154513P;
            if (Nat192.gte(iArrFromBigInteger, iArr)) {
                Nat192.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            Nat.shiftDownBit(6, iArr, 0, iArr2);
        } else {
            Nat.shiftDownBit(6, iArr2, Nat192.add(iArr, f154513P, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = Nat192.createExt();
        Nat192.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat192.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && Nat.gte(12, iArr3, PExt))) {
            int[] iArr4 = PExtInv;
            if (Nat.addTo(iArr4.length, iArr4, iArr3) != 0) {
                Nat.incAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (Nat192.isZero(iArr)) {
            Nat192.zero(iArr2);
        } else {
            Nat192.sub(f154513P, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[6]) & f154512M;
        long j8 = ((long) iArr[7]) & f154512M;
        long j9 = ((long) iArr[8]) & f154512M;
        long j10 = ((long) iArr[9]) & f154512M;
        long j11 = (((long) iArr[10]) & f154512M) + j7;
        long j12 = (((long) iArr[11]) & f154512M) + j8;
        long j13 = (((long) iArr[0]) & f154512M) + j11;
        int i7 = (int) j13;
        long j14 = (j13 >> 32) + (((long) iArr[1]) & f154512M) + j12;
        int i8 = (int) j14;
        iArr2[1] = i8;
        long j15 = j11 + j9;
        long j16 = j12 + j10;
        long j17 = (j14 >> 32) + (((long) iArr[2]) & f154512M) + j15;
        long j18 = j17 & f154512M;
        long j19 = (j17 >> 32) + (((long) iArr[3]) & f154512M) + j16;
        iArr2[3] = (int) j19;
        long j20 = j16 - j8;
        long j21 = (j19 >> 32) + (((long) iArr[4]) & f154512M) + (j15 - j7);
        iArr2[4] = (int) j21;
        long j22 = (j21 >> 32) + (((long) iArr[5]) & f154512M) + j20;
        iArr2[5] = (int) j22;
        long j23 = j22 >> 32;
        long j24 = j18 + j23;
        long j25 = j23 + (((long) i7) & f154512M);
        iArr2[0] = (int) j25;
        long j26 = j25 >> 32;
        if (j26 != 0) {
            long j27 = j26 + (f154512M & ((long) i8));
            iArr2[1] = (int) j27;
            j24 += j27 >> 32;
        }
        iArr2[2] = (int) j24;
        if (((j24 >> 32) == 0 || Nat.incAt(6, iArr2, 3) == 0) && !(iArr2[5] == -1 && Nat192.gte(iArr2, f154513P))) {
            return;
        }
        addPInvTo(iArr2);
    }

    public static void reduce32(int i7, int[] iArr) {
        long j7;
        if (i7 != 0) {
            long j8 = ((long) i7) & f154512M;
            long j9 = (((long) iArr[0]) & f154512M) + j8;
            iArr[0] = (int) j9;
            long j10 = j9 >> 32;
            if (j10 != 0) {
                long j11 = j10 + (((long) iArr[1]) & f154512M);
                iArr[1] = (int) j11;
                j10 = j11 >> 32;
            }
            long j12 = j10 + (f154512M & ((long) iArr[2])) + j8;
            iArr[2] = (int) j12;
            j7 = j12 >> 32;
        } else {
            j7 = 0;
        }
        if ((j7 == 0 || Nat.incAt(6, iArr, 3) == 0) && !(iArr[5] == -1 && Nat192.gte(iArr, f154513P))) {
            return;
        }
        addPInvTo(iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = Nat192.createExt();
        Nat192.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i7, int[] iArr2) {
        int[] iArrCreateExt = Nat192.createExt();
        Nat192.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            Nat192.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    private static void subPInvFrom(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154512M) - 1;
        iArr[0] = (int) j7;
        long j8 = j7 >> 32;
        if (j8 != 0) {
            long j9 = j8 + (((long) iArr[1]) & f154512M);
            iArr[1] = (int) j9;
            j8 = j9 >> 32;
        }
        long j10 = j8 + ((f154512M & ((long) iArr[2])) - 1);
        iArr[2] = (int) j10;
        if ((j10 >> 32) != 0) {
            Nat.decAt(6, iArr, 3);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat192.sub(iArr, iArr2, iArr3) != 0) {
            subPInvFrom(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.sub(12, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = PExtInv;
            if (Nat.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                Nat.decAt(12, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (Nat.shiftUpBit(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && Nat192.gte(iArr2, f154513P))) {
            addPInvTo(iArr2);
        }
    }
}
