package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat384;

/* JADX INFO: loaded from: classes6.dex */
public class SecP384R1Field {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154538M = 4294967295L;
    private static final int P11 = -1;
    private static final int PExt23 = -1;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final int[] f154539P = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};
    static final int[] PExt = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};
    private static final int[] PExtInv = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.add(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && Nat.gte(12, iArr3, f154539P))) {
            addPInvTo(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.add(24, iArr, iArr2, iArr3) != 0 || (iArr3[23] == -1 && Nat.gte(24, iArr3, PExt))) {
            int[] iArr4 = PExtInv;
            if (Nat.addTo(iArr4.length, iArr4, iArr3) != 0) {
                Nat.incAt(24, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (Nat.inc(12, iArr, iArr2) != 0 || (iArr2[11] == -1 && Nat.gte(12, iArr2, f154539P))) {
            addPInvTo(iArr2);
        }
    }

    private static void addPInvTo(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154538M) + 1;
        iArr[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[1]) & f154538M) - 1);
        iArr[1] = (int) j8;
        long j9 = j8 >> 32;
        if (j9 != 0) {
            long j10 = j9 + (((long) iArr[2]) & f154538M);
            iArr[2] = (int) j10;
            j9 = j10 >> 32;
        }
        long j11 = j9 + (((long) iArr[3]) & f154538M) + 1;
        iArr[3] = (int) j11;
        long j12 = (j11 >> 32) + (f154538M & ((long) iArr[4])) + 1;
        iArr[4] = (int) j12;
        if ((j12 >> 32) != 0) {
            Nat.incAt(12, iArr, 5);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat.fromBigInteger(384, bigInteger);
        if (iArrFromBigInteger[11] == -1) {
            int[] iArr = f154539P;
            if (Nat.gte(12, iArrFromBigInteger, iArr)) {
                Nat.subFrom(12, iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            Nat.shiftDownBit(12, iArr, 0, iArr2);
        } else {
            Nat.shiftDownBit(12, iArr2, Nat.add(12, iArr, f154539P, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = Nat.create(24);
        Nat384.mul(iArr, iArr2, iArrCreate);
        reduce(iArrCreate, iArr3);
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (Nat.isZero(12, iArr)) {
            Nat.zero(12, iArr2);
        } else {
            Nat.sub(12, f154539P, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[16]) & f154538M;
        long j8 = ((long) iArr[17]) & f154538M;
        long j9 = ((long) iArr[18]) & f154538M;
        long j10 = ((long) iArr[19]) & f154538M;
        long j11 = ((long) iArr[20]) & f154538M;
        long j12 = ((long) iArr[21]) & f154538M;
        long j13 = ((long) iArr[22]) & f154538M;
        long j14 = ((long) iArr[23]) & f154538M;
        long j15 = ((((long) iArr[12]) & f154538M) + j11) - 1;
        long j16 = (((long) iArr[13]) & f154538M) + j13;
        long j17 = (((long) iArr[14]) & f154538M) + j13 + j14;
        long j18 = (((long) iArr[15]) & f154538M) + j14;
        long j19 = j8 + j12;
        long j20 = j12 - j14;
        long j21 = j13 - j14;
        long j22 = (((long) iArr[0]) & f154538M) + j15 + j20;
        iArr2[0] = (int) j22;
        long j23 = (j22 >> 32) + (((((long) iArr[1]) & f154538M) + j14) - j15) + j16;
        iArr2[1] = (int) j23;
        long j24 = (j23 >> 32) + (((((long) iArr[2]) & f154538M) - j12) - j16) + j17;
        iArr2[2] = (int) j24;
        long j25 = (j24 >> 32) + (((((long) iArr[3]) & f154538M) + j15) - j17) + j18 + j20;
        iArr2[3] = (int) j25;
        long j26 = (j25 >> 32) + ((((((((long) iArr[4]) & f154538M) + j7) + j12) + j15) + j16) - j18) + j20;
        iArr2[4] = (int) j26;
        long j27 = (j26 >> 32) + ((((long) iArr[5]) & f154538M) - j7) + j16 + j17 + j19;
        iArr2[5] = (int) j27;
        long j28 = (j27 >> 32) + (((((long) iArr[6]) & f154538M) + j9) - j8) + j17 + j18;
        iArr2[6] = (int) j28;
        long j29 = (j28 >> 32) + ((((((long) iArr[7]) & f154538M) + j7) + j10) - j9) + j18;
        iArr2[7] = (int) j29;
        long j30 = (j29 >> 32) + (((((((long) iArr[8]) & f154538M) + j7) + j8) + j11) - j10);
        iArr2[8] = (int) j30;
        long j31 = (j30 >> 32) + (((((long) iArr[9]) & f154538M) + j9) - j11) + j19;
        iArr2[9] = (int) j31;
        long j32 = (j31 >> 32) + ((((((long) iArr[10]) & f154538M) + j9) + j10) - j20) + j21;
        iArr2[10] = (int) j32;
        long j33 = (j32 >> 32) + ((((((long) iArr[11]) & f154538M) + j10) + j11) - j21);
        iArr2[11] = (int) j33;
        reduce32((int) ((j33 >> 32) + 1), iArr2);
    }

    public static void reduce32(int i7, int[] iArr) {
        long j7;
        if (i7 != 0) {
            long j8 = ((long) i7) & f154538M;
            long j9 = (((long) iArr[0]) & f154538M) + j8;
            iArr[0] = (int) j9;
            long j10 = (j9 >> 32) + ((((long) iArr[1]) & f154538M) - j8);
            iArr[1] = (int) j10;
            long j11 = j10 >> 32;
            if (j11 != 0) {
                long j12 = j11 + (((long) iArr[2]) & f154538M);
                iArr[2] = (int) j12;
                j11 = j12 >> 32;
            }
            long j13 = j11 + (((long) iArr[3]) & f154538M) + j8;
            iArr[3] = (int) j13;
            long j14 = (j13 >> 32) + (f154538M & ((long) iArr[4])) + j8;
            iArr[4] = (int) j14;
            j7 = j14 >> 32;
        } else {
            j7 = 0;
        }
        if ((j7 == 0 || Nat.incAt(12, iArr, 5) == 0) && !(iArr[11] == -1 && Nat.gte(12, iArr, f154539P))) {
            return;
        }
        addPInvTo(iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreate = Nat.create(24);
        Nat384.square(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
    }

    public static void squareN(int[] iArr, int i7, int[] iArr2) {
        int[] iArrCreate = Nat.create(24);
        Nat384.square(iArr, iArrCreate);
        reduce(iArrCreate, iArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            Nat384.square(iArr2, iArrCreate);
            reduce(iArrCreate, iArr2);
        }
    }

    private static void subPInvFrom(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154538M) - 1;
        iArr[0] = (int) j7;
        long j8 = (j7 >> 32) + (((long) iArr[1]) & f154538M) + 1;
        iArr[1] = (int) j8;
        long j9 = j8 >> 32;
        if (j9 != 0) {
            long j10 = j9 + (((long) iArr[2]) & f154538M);
            iArr[2] = (int) j10;
            j9 = j10 >> 32;
        }
        long j11 = j9 + ((((long) iArr[3]) & f154538M) - 1);
        iArr[3] = (int) j11;
        long j12 = (j11 >> 32) + ((f154538M & ((long) iArr[4])) - 1);
        iArr[4] = (int) j12;
        if ((j12 >> 32) != 0) {
            Nat.decAt(12, iArr, 5);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.sub(12, iArr, iArr2, iArr3) != 0) {
            subPInvFrom(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.sub(24, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = PExtInv;
            if (Nat.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                Nat.decAt(24, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (Nat.shiftUpBit(12, iArr, 0, iArr2) != 0 || (iArr2[11] == -1 && Nat.gte(12, iArr2, f154539P))) {
            addPInvTo(iArr2);
        }
    }
}
