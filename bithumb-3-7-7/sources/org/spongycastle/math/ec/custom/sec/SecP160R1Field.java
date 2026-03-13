package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat160;

/* JADX INFO: loaded from: classes6.dex */
public class SecP160R1Field {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154496M = 4294967295L;

    /* JADX INFO: renamed from: P4, reason: collision with root package name */
    private static final int f154498P4 = -1;
    private static final int PExt9 = -1;
    private static final int PInv = -2147483647;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final int[] f154497P = {Integer.MAX_VALUE, -1, -1, -1, -1};
    static final int[] PExt = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};
    private static final int[] PExtInv = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat160.add(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && Nat160.gte(iArr3, f154497P))) {
            Nat.addWordTo(5, -2147483647, iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.add(10, iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && Nat.gte(10, iArr3, PExt))) {
            int[] iArr4 = PExtInv;
            if (Nat.addTo(iArr4.length, iArr4, iArr3) != 0) {
                Nat.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        if (Nat.inc(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && Nat160.gte(iArr2, f154497P))) {
            Nat.addWordTo(5, -2147483647, iArr2);
        }
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat160.fromBigInteger(bigInteger);
        if (iArrFromBigInteger[4] == -1) {
            int[] iArr = f154497P;
            if (Nat160.gte(iArrFromBigInteger, iArr)) {
                Nat160.subFrom(iArr, iArrFromBigInteger);
            }
        }
        return iArrFromBigInteger;
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            Nat.shiftDownBit(5, iArr, 0, iArr2);
        } else {
            Nat.shiftDownBit(5, iArr2, Nat160.add(iArr, f154497P, iArr2));
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = Nat160.createExt();
        Nat160.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat160.mulAddTo(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && Nat.gte(10, iArr3, PExt))) {
            int[] iArr4 = PExtInv;
            if (Nat.addTo(iArr4.length, iArr4, iArr3) != 0) {
                Nat.incAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (Nat160.isZero(iArr)) {
            Nat160.zero(iArr2);
        } else {
            Nat160.sub(f154497P, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[5]) & f154496M;
        long j8 = ((long) iArr[6]) & f154496M;
        long j9 = ((long) iArr[7]) & f154496M;
        long j10 = ((long) iArr[8]) & f154496M;
        long j11 = ((long) iArr[9]) & f154496M;
        long j12 = (((long) iArr[0]) & f154496M) + j7 + (j7 << 31);
        iArr2[0] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[1]) & f154496M) + j8 + (j8 << 31);
        iArr2[1] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[2]) & f154496M) + j9 + (j9 << 31);
        iArr2[2] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[3]) & f154496M) + j10 + (j10 << 31);
        iArr2[3] = (int) j15;
        long j16 = (j15 >>> 32) + (f154496M & ((long) iArr[4])) + j11 + (j11 << 31);
        iArr2[4] = (int) j16;
        reduce32((int) (j16 >>> 32), iArr2);
    }

    public static void reduce32(int i7, int[] iArr) {
        if ((i7 == 0 || Nat160.mulWordsAdd(-2147483647, i7, iArr, 0) == 0) && !(iArr[4] == -1 && Nat160.gte(iArr, f154497P))) {
            return;
        }
        Nat.addWordTo(5, -2147483647, iArr);
    }

    public static void square(int[] iArr, int[] iArr2) {
        int[] iArrCreateExt = Nat160.createExt();
        Nat160.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
    }

    public static void squareN(int[] iArr, int i7, int[] iArr2) {
        int[] iArrCreateExt = Nat160.createExt();
        Nat160.square(iArr, iArrCreateExt);
        reduce(iArrCreateExt, iArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            Nat160.square(iArr2, iArrCreateExt);
            reduce(iArrCreateExt, iArr2);
        }
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat160.sub(iArr, iArr2, iArr3) != 0) {
            Nat.subWordFrom(5, -2147483647, iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.sub(10, iArr, iArr2, iArr3) != 0) {
            int[] iArr4 = PExtInv;
            if (Nat.subFrom(iArr4.length, iArr4, iArr3) != 0) {
                Nat.decAt(10, iArr3, iArr4.length);
            }
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        if (Nat.shiftUpBit(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && Nat160.gte(iArr2, f154497P))) {
            Nat.addWordTo(5, -2147483647, iArr2);
        }
    }
}
