package org.spongycastle.math.ec.custom.djb;

import java.math.BigInteger;
import kotlinx.coroutines.internal.C;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat256;

/* JADX INFO: loaded from: classes6.dex */
public class Curve25519Field {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154484M = 4294967295L;
    private static final int P7 = Integer.MAX_VALUE;
    private static final int PInv = 19;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    static final int[] f154485P = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final int[] PExt = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, C.f146426j};

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        Nat256.add(iArr, iArr2, iArr3);
        if (Nat256.gte(iArr3, f154485P)) {
            subPFrom(iArr3);
        }
    }

    public static void addExt(int[] iArr, int[] iArr2, int[] iArr3) {
        Nat.add(16, iArr, iArr2, iArr3);
        if (Nat.gte(16, iArr3, PExt)) {
            subPExtFrom(iArr3);
        }
    }

    public static void addOne(int[] iArr, int[] iArr2) {
        Nat.inc(8, iArr, iArr2);
        if (Nat256.gte(iArr2, f154485P)) {
            subPFrom(iArr2);
        }
    }

    private static int addPExtTo(int[] iArr) {
        long j7 = ((long) iArr[0]) & f154484M;
        int[] iArr2 = PExt;
        long j8 = j7 + (((long) iArr2[0]) & f154484M);
        iArr[0] = (int) j8;
        long jIncAt = j8 >> 32;
        if (jIncAt != 0) {
            jIncAt = Nat.incAt(8, iArr, 1);
        }
        long j9 = jIncAt + ((((long) iArr[8]) & f154484M) - 19);
        iArr[8] = (int) j9;
        long jDecAt = j9 >> 32;
        if (jDecAt != 0) {
            jDecAt = Nat.decAt(15, iArr, 9);
        }
        long j10 = jDecAt + (((long) iArr[15]) & f154484M) + (f154484M & ((long) (iArr2[15] + 1)));
        iArr[15] = (int) j10;
        return (int) (j10 >> 32);
    }

    private static int addPTo(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154484M) - 19;
        iArr[0] = (int) j7;
        long jDecAt = j7 >> 32;
        if (jDecAt != 0) {
            jDecAt = Nat.decAt(7, iArr, 1);
        }
        long j8 = jDecAt + (f154484M & ((long) iArr[7])) + 2147483648L;
        iArr[7] = (int) j8;
        return (int) (j8 >> 32);
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        int[] iArrFromBigInteger = Nat256.fromBigInteger(bigInteger);
        while (true) {
            int[] iArr = f154485P;
            if (!Nat256.gte(iArrFromBigInteger, iArr)) {
                return iArrFromBigInteger;
            }
            Nat256.subFrom(iArr, iArrFromBigInteger);
        }
    }

    public static void half(int[] iArr, int[] iArr2) {
        if ((iArr[0] & 1) == 0) {
            Nat.shiftDownBit(8, iArr, 0, iArr2);
        } else {
            Nat256.add(iArr, f154485P, iArr2);
            Nat.shiftDownBit(8, iArr2, 0);
        }
    }

    public static void multiply(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreateExt = Nat256.createExt();
        Nat256.mul(iArr, iArr2, iArrCreateExt);
        reduce(iArrCreateExt, iArr3);
    }

    public static void multiplyAddToExt(int[] iArr, int[] iArr2, int[] iArr3) {
        Nat256.mulAddTo(iArr, iArr2, iArr3);
        if (Nat.gte(16, iArr3, PExt)) {
            subPExtFrom(iArr3);
        }
    }

    public static void negate(int[] iArr, int[] iArr2) {
        if (Nat256.isZero(iArr)) {
            Nat256.zero(iArr2);
        } else {
            Nat256.sub(f154485P, iArr, iArr2);
        }
    }

    public static void reduce(int[] iArr, int[] iArr2) {
        int i7 = iArr[7];
        Nat.shiftUpBit(8, iArr, 8, i7, iArr2, 0);
        int iMulByWordAddTo = Nat256.mulByWordAddTo(19, iArr, iArr2) << 1;
        int i8 = iArr2[7];
        iArr2[7] = (i8 & Integer.MAX_VALUE) + Nat.addWordTo(7, (iMulByWordAddTo + ((i8 >>> 31) - (i7 >>> 31))) * 19, iArr2);
        if (Nat256.gte(iArr2, f154485P)) {
            subPFrom(iArr2);
        }
    }

    public static void reduce27(int i7, int[] iArr) {
        int i8 = iArr[7];
        iArr[7] = (i8 & Integer.MAX_VALUE) + Nat.addWordTo(7, ((i7 << 1) | (i8 >>> 31)) * 19, iArr);
        if (Nat256.gte(iArr, f154485P)) {
            subPFrom(iArr);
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

    private static int subPExtFrom(int[] iArr) {
        long j7 = ((long) iArr[0]) & f154484M;
        int[] iArr2 = PExt;
        long j8 = j7 - (((long) iArr2[0]) & f154484M);
        iArr[0] = (int) j8;
        long jDecAt = j8 >> 32;
        if (jDecAt != 0) {
            jDecAt = Nat.decAt(8, iArr, 1);
        }
        long j9 = jDecAt + (((long) iArr[8]) & f154484M) + 19;
        iArr[8] = (int) j9;
        long jIncAt = j9 >> 32;
        if (jIncAt != 0) {
            jIncAt = Nat.incAt(15, iArr, 9);
        }
        long j10 = jIncAt + ((((long) iArr[15]) & f154484M) - (f154484M & ((long) (iArr2[15] + 1))));
        iArr[15] = (int) j10;
        return (int) (j10 >> 32);
    }

    private static int subPFrom(int[] iArr) {
        long j7 = (((long) iArr[0]) & f154484M) + 19;
        iArr[0] = (int) j7;
        long jIncAt = j7 >> 32;
        if (jIncAt != 0) {
            jIncAt = Nat.incAt(7, iArr, 1);
        }
        long j8 = jIncAt + ((f154484M & ((long) iArr[7])) - 2147483648L);
        iArr[7] = (int) j8;
        return (int) (j8 >> 32);
    }

    public static void subtract(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat256.sub(iArr, iArr2, iArr3) != 0) {
            addPTo(iArr3);
        }
    }

    public static void subtractExt(int[] iArr, int[] iArr2, int[] iArr3) {
        if (Nat.sub(16, iArr, iArr2, iArr3) != 0) {
            addPExtTo(iArr3);
        }
    }

    public static void twice(int[] iArr, int[] iArr2) {
        Nat.shiftUpBit(8, iArr, 0, iArr2);
        if (Nat256.gte(iArr2, f154485P)) {
            subPFrom(iArr2);
        }
    }
}
