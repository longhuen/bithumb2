package org.spongycastle.math.raw;

import java.math.BigInteger;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Nat192 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154562M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154562M) + (((long) iArr2[0]) & f154562M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154562M) + (((long) iArr2[1]) & f154562M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154562M) + (((long) iArr2[2]) & f154562M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154562M) + (((long) iArr2[3]) & f154562M);
        iArr3[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154562M) + (((long) iArr2[4]) & f154562M);
        iArr3[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154562M) + (((long) iArr2[5]) & f154562M);
        iArr3[5] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154562M) + (((long) iArr2[0]) & f154562M) + (((long) iArr3[0]) & f154562M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154562M) + (((long) iArr2[1]) & f154562M) + (((long) iArr3[1]) & f154562M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154562M) + (((long) iArr2[2]) & f154562M) + (((long) iArr3[2]) & f154562M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154562M) + (((long) iArr2[3]) & f154562M) + (((long) iArr3[3]) & f154562M);
        iArr3[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154562M) + (((long) iArr2[4]) & f154562M) + (((long) iArr3[4]) & f154562M);
        iArr3[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154562M) + (((long) iArr2[5]) & f154562M) + (((long) iArr3[5]) & f154562M);
        iArr3[5] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr[0]) & f154562M) + (((long) iArr2[0]) & f154562M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154562M) + (((long) iArr2[1]) & f154562M);
        iArr2[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154562M) + (((long) iArr2[2]) & f154562M);
        iArr2[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154562M) + (((long) iArr2[3]) & f154562M);
        iArr2[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154562M) + (((long) iArr2[4]) & f154562M);
        iArr2[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154562M) + (f154562M & ((long) iArr2[5]));
        iArr2[5] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr[i7]) & f154562M) + (((long) iArr2[i8]) & f154562M);
        int i9 = (int) j7;
        iArr[i7] = i9;
        iArr2[i8] = i9;
        int i10 = i7 + 1;
        int i11 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i10]) & f154562M) + (((long) iArr2[i11]) & f154562M);
        int i12 = (int) j8;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i7 + 2;
        int i14 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i13]) & f154562M) + (((long) iArr2[i14]) & f154562M);
        int i15 = (int) j9;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i7 + 3;
        int i17 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i16]) & f154562M) + (((long) iArr2[i17]) & f154562M);
        int i18 = (int) j10;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i7 + 4;
        int i20 = i8 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i19]) & f154562M) + (((long) iArr2[i20]) & f154562M);
        int i21 = (int) j11;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i7 + 5;
        int i23 = i8 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i22]) & f154562M) + (f154562M & ((long) iArr2[i23]));
        int i24 = (int) j12;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        return (int) (j12 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static int[] create() {
        return new int[6];
    }

    public static long[] create64() {
        return new long[3];
    }

    public static int[] createExt() {
        return new int[12];
    }

    public static long[] createExt64() {
        return new long[6];
    }

    public static boolean diff(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        boolean zGte = gte(iArr, i7, iArr2, i8);
        if (zGte) {
            sub(iArr, i7, iArr2, i8, iArr3, i9);
        } else {
            sub(iArr2, i8, iArr, i7, iArr3, i9);
        }
        return zGte;
    }

    public static boolean eq(int[] iArr, int[] iArr2) {
        for (int i7 = 5; i7 >= 0; i7--) {
            if (iArr[i7] != iArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i7 = 2; i7 >= 0; i7--) {
            if (jArr[i7] != jArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create();
        int i7 = 0;
        while (bigInteger.signum() != 0) {
            iArrCreate[i7] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i7++;
        }
        return iArrCreate;
    }

    public static long[] fromBigInteger64(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        long[] jArrCreate64 = create64();
        int i7 = 0;
        while (bigInteger.signum() != 0) {
            jArrCreate64[i7] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
            i7++;
        }
        return jArrCreate64;
    }

    public static int getBit(int[] iArr, int i7) {
        int i8;
        if (i7 == 0) {
            i8 = iArr[0];
        } else {
            int i9 = i7 >> 5;
            if (i9 < 0 || i9 >= 6) {
                return 0;
            }
            i8 = iArr[i9] >>> (i7 & 31);
        }
        return i8 & 1;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i7 = 5; i7 >= 0; i7--) {
            int i8 = iArr[i7] ^ Integer.MIN_VALUE;
            int i9 = Integer.MIN_VALUE ^ iArr2[i7];
            if (i8 < i9) {
                return false;
            }
            if (i8 > i9) {
                return true;
            }
        }
        return true;
    }

    public static boolean isOne(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i7 = 1; i7 < 6; i7++) {
            if (iArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOne64(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i7 = 1; i7 < 3; i7++) {
            if (jArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i7 = 0; i7 < 6; i7++) {
            if (iArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i7 = 0; i7 < 3; i7++) {
            if (jArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((long) iArr2[0]) & f154562M;
        long j8 = ((long) iArr2[1]) & f154562M;
        long j9 = ((long) iArr2[2]) & f154562M;
        long j10 = ((long) iArr2[3]) & f154562M;
        long j11 = ((long) iArr2[4]) & f154562M;
        long j12 = ((long) iArr2[5]) & f154562M;
        long j13 = ((long) iArr[0]) & f154562M;
        long j14 = j13 * j7;
        iArr3[0] = (int) j14;
        char c7 = ' ';
        long j15 = (j14 >>> 32) + (j13 * j8);
        iArr3[1] = (int) j15;
        long j16 = (j15 >>> 32) + (j13 * j9);
        iArr3[2] = (int) j16;
        long j17 = (j16 >>> 32) + (j13 * j10);
        iArr3[3] = (int) j17;
        long j18 = (j17 >>> 32) + (j13 * j11);
        iArr3[4] = (int) j18;
        long j19 = (j18 >>> 32) + (j13 * j12);
        iArr3[5] = (int) j19;
        int i7 = (int) (j19 >>> 32);
        iArr3[6] = i7;
        int i8 = 1;
        for (int i9 = 6; i8 < i9; i9 = 6) {
            long j20 = ((long) iArr[i8]) & f154562M;
            long j21 = (j20 * j7) + (((long) iArr3[i8]) & f154562M);
            long j22 = j7;
            iArr3[i8] = (int) j21;
            int i10 = i8 + 1;
            long j23 = j8;
            long j24 = (j21 >>> c7) + (j20 * j8) + (((long) iArr3[i10]) & f154562M);
            iArr3[i10] = (int) j24;
            int i11 = i8 + 2;
            long j25 = (j24 >>> 32) + (j20 * j9) + (((long) iArr3[i11]) & f154562M);
            iArr3[i11] = (int) j25;
            int i12 = i8 + 3;
            long j26 = (j25 >>> 32) + (j20 * j10) + (((long) iArr3[i12]) & f154562M);
            iArr3[i12] = (int) j26;
            int i13 = i8 + 4;
            long j27 = (j26 >>> 32) + (j20 * j11) + (((long) iArr3[i13]) & f154562M);
            iArr3[i13] = (int) j27;
            c7 = ' ';
            int i14 = i8 + 5;
            long j28 = (j27 >>> 32) + (j20 * j12) + (((long) iArr3[i14]) & f154562M);
            iArr3[i14] = (int) j28;
            iArr3[i8 + 6] = (int) (j28 >>> 32);
            j7 = j22;
            i8 = i10;
            j8 = j23;
        }
    }

    public static long mul33Add(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j7 = ((long) i7) & f154562M;
        long j8 = ((long) iArr[i8]) & f154562M;
        long j9 = (j7 * j8) + (((long) iArr2[i9]) & f154562M);
        iArr3[i10] = (int) j9;
        long j10 = ((long) iArr[i8 + 1]) & f154562M;
        long j11 = (j9 >>> 32) + (j7 * j10) + j8 + (((long) iArr2[i9 + 1]) & f154562M);
        iArr3[i10 + 1] = (int) j11;
        long j12 = j11 >>> 32;
        long j13 = ((long) iArr[i8 + 2]) & f154562M;
        long j14 = j12 + (j7 * j13) + j10 + (((long) iArr2[i9 + 2]) & f154562M);
        iArr3[i10 + 2] = (int) j14;
        long j15 = ((long) iArr[i8 + 3]) & f154562M;
        long j16 = (j14 >>> 32) + (j7 * j15) + j13 + (((long) iArr2[i9 + 3]) & f154562M);
        iArr3[i10 + 3] = (int) j16;
        long j17 = ((long) iArr[i8 + 4]) & f154562M;
        long j18 = (j16 >>> 32) + (j7 * j17) + j15 + (((long) iArr2[i9 + 4]) & f154562M);
        iArr3[i10 + 4] = (int) j18;
        long j19 = ((long) iArr[i8 + 5]) & f154562M;
        long j20 = (j18 >>> 32) + (j7 * j19) + j17 + (f154562M & ((long) iArr2[i9 + 5]));
        iArr3[i10 + 5] = (int) j20;
        return (j20 >>> 32) + j19;
    }

    public static int mul33DWordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154562M;
        long j9 = j7 & f154562M;
        long j10 = (j8 * j9) + (((long) iArr[i8]) & f154562M);
        iArr[i8] = (int) j10;
        long j11 = j7 >>> 32;
        long j12 = (j8 * j11) + j9;
        int i9 = i8 + 1;
        long j13 = (j10 >>> 32) + j12 + (((long) iArr[i9]) & f154562M);
        iArr[i9] = (int) j13;
        int i10 = i8 + 2;
        long j14 = (j13 >>> 32) + j11 + (((long) iArr[i10]) & f154562M);
        iArr[i10] = (int) j14;
        long j15 = j14 >>> 32;
        int i11 = i8 + 3;
        long j16 = j15 + (((long) iArr[i11]) & f154562M);
        iArr[i11] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i8, 4);
    }

    public static int mul33WordAdd(int i7, int i8, int[] iArr, int i9) {
        long j7 = ((long) i7) & f154562M;
        long j8 = ((long) i8) & f154562M;
        long j9 = (j7 * j8) + (((long) iArr[i9]) & f154562M);
        iArr[i9] = (int) j9;
        int i10 = i9 + 1;
        long j10 = (j9 >>> 32) + j8 + (((long) iArr[i10]) & f154562M);
        iArr[i10] = (int) j10;
        long j11 = j10 >>> 32;
        int i11 = i9 + 2;
        long j12 = j11 + (((long) iArr[i11]) & f154562M);
        iArr[i11] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i9, 3);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i7 = 0;
        long j7 = iArr2[0];
        long j8 = f154562M;
        long j9 = j7 & f154562M;
        long j10 = ((long) iArr2[1]) & f154562M;
        long j11 = ((long) iArr2[2]) & f154562M;
        long j12 = ((long) iArr2[3]) & f154562M;
        long j13 = ((long) iArr2[4]) & f154562M;
        long j14 = ((long) iArr2[5]) & f154562M;
        long j15 = 0;
        while (i7 < 6) {
            long j16 = j14;
            long j17 = ((long) iArr[i7]) & j8;
            long j18 = j9;
            long j19 = (((long) iArr3[i7]) & j8) + (j17 * j9);
            iArr3[i7] = (int) j19;
            int i8 = i7 + 1;
            long j20 = (j19 >>> 32) + (j17 * j10) + (((long) iArr3[i8]) & j8);
            iArr3[i8] = (int) j20;
            int i9 = i7 + 2;
            long j21 = (j20 >>> 32) + (j17 * j11) + (((long) iArr3[i9]) & j8);
            iArr3[i9] = (int) j21;
            int i10 = i7 + 3;
            long j22 = (j21 >>> 32) + (j17 * j12) + (((long) iArr3[i10]) & j8);
            iArr3[i10] = (int) j22;
            int i11 = i7 + 4;
            long j23 = (j22 >>> 32) + (j17 * j13) + (((long) iArr3[i11]) & j8);
            iArr3[i11] = (int) j23;
            int i12 = i7 + 5;
            long j24 = (j23 >>> 32) + (j17 * j16) + (((long) iArr3[i12]) & j8);
            iArr3[i12] = (int) j24;
            int i13 = i7 + 6;
            long j25 = (j24 >>> 32) + j15 + (((long) iArr3[i13]) & j8);
            iArr3[i13] = (int) j25;
            j15 = j25 >>> 32;
            i7 = i8;
            j14 = j16;
            j9 = j18;
            j10 = j10;
            j8 = f154562M;
        }
        return (int) j15;
    }

    public static int mulWord(int i7, int[] iArr, int[] iArr2, int i8) {
        long j7 = ((long) i7) & f154562M;
        long j8 = 0;
        int i9 = 0;
        do {
            long j9 = j8 + ((((long) iArr[i9]) & f154562M) * j7);
            iArr2[i8 + i9] = (int) j9;
            j8 = j9 >>> 32;
            i9++;
        } while (i9 < 6);
        return (int) j8;
    }

    public static int mulWordAddExt(int i7, int[] iArr, int i8, int[] iArr2, int i9) {
        long j7 = ((long) i7) & f154562M;
        long j8 = ((((long) iArr[i8]) & f154562M) * j7) + (((long) iArr2[i9]) & f154562M);
        iArr2[i9] = (int) j8;
        int i10 = i9 + 1;
        long j9 = (j8 >>> 32) + ((((long) iArr[i8 + 1]) & f154562M) * j7) + (((long) iArr2[i10]) & f154562M);
        iArr2[i10] = (int) j9;
        int i11 = i9 + 2;
        long j10 = (j9 >>> 32) + ((((long) iArr[i8 + 2]) & f154562M) * j7) + (((long) iArr2[i11]) & f154562M);
        iArr2[i11] = (int) j10;
        int i12 = i9 + 3;
        long j11 = (j10 >>> 32) + ((((long) iArr[i8 + 3]) & f154562M) * j7) + (((long) iArr2[i12]) & f154562M);
        iArr2[i12] = (int) j11;
        int i13 = i9 + 4;
        long j12 = (j11 >>> 32) + ((((long) iArr[i8 + 4]) & f154562M) * j7) + (((long) iArr2[i13]) & f154562M);
        iArr2[i13] = (int) j12;
        int i14 = i9 + 5;
        long j13 = (j12 >>> 32) + (j7 * (((long) iArr[i8 + 5]) & f154562M)) + (((long) iArr2[i14]) & f154562M);
        iArr2[i14] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int mulWordDwordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154562M;
        long j9 = ((j7 & f154562M) * j8) + (((long) iArr[i8]) & f154562M);
        iArr[i8] = (int) j9;
        long j10 = j8 * (j7 >>> 32);
        int i9 = i8 + 1;
        long j11 = (j9 >>> 32) + j10 + (((long) iArr[i9]) & f154562M);
        iArr[i9] = (int) j11;
        int i10 = i8 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10]) & f154562M);
        iArr[i10] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(6, iArr, i8, 3);
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[0]) & f154562M;
        int i7 = 12;
        int i8 = 5;
        int i9 = 0;
        while (true) {
            int i10 = i8 - 1;
            long j8 = ((long) iArr[i8]) & f154562M;
            long j9 = j8 * j8;
            iArr2[i7 - 1] = (i9 << 31) | ((int) (j9 >>> 33));
            i7 -= 2;
            iArr2[i7] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i10 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154562M);
                iArr2[0] = (int) j10;
                long j12 = ((long) iArr[1]) & f154562M;
                long j13 = ((long) iArr2[2]) & f154562M;
                long j14 = j11 + (j12 * j7);
                int i11 = (int) j14;
                iArr2[1] = (i11 << 1) | (((int) (j10 >>> 32)) & 1);
                int i12 = i11 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[2]) & f154562M;
                long j17 = ((long) iArr2[3]) & f154562M;
                long j18 = ((long) iArr2[4]) & f154562M;
                long j19 = j15 + (j16 * j7);
                int i13 = (int) j19;
                iArr2[2] = (i13 << 1) | i12;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j18 + (j20 >>> 32);
                long j22 = j20 & f154562M;
                long j23 = ((long) iArr[3]) & f154562M;
                long j24 = ((long) iArr2[5]) & f154562M;
                long j25 = ((long) iArr2[6]) & f154562M;
                long j26 = j22 + (j23 * j7);
                int i14 = (int) j26;
                iArr2[3] = (i14 << 1) | (i13 >>> 31);
                int i15 = i14 >>> 31;
                long j27 = j21 + (j26 >>> 32) + (j23 * j12);
                long j28 = j24 + (j27 >>> 32) + (j23 * j16);
                long j29 = j27 & f154562M;
                long j30 = j25 + (j28 >>> 32);
                long j31 = j28 & f154562M;
                long j32 = ((long) iArr[4]) & f154562M;
                long j33 = ((long) iArr2[7]) & f154562M;
                long j34 = ((long) iArr2[8]) & f154562M;
                long j35 = j29 + (j32 * j7);
                int i16 = (int) j35;
                iArr2[4] = (i16 << 1) | i15;
                int i17 = i16 >>> 31;
                long j36 = j31 + (j35 >>> 32) + (j32 * j12);
                long j37 = j30 + (j36 >>> 32) + (j32 * j16);
                long j38 = j36 & f154562M;
                long j39 = j33 + (j37 >>> 32) + (j32 * j23);
                long j40 = j37 & f154562M;
                long j41 = j34 + (j39 >>> 32);
                long j42 = j39 & f154562M;
                long j43 = ((long) iArr[5]) & f154562M;
                long j44 = ((long) iArr2[9]) & f154562M;
                long j45 = f154562M & ((long) iArr2[10]);
                long j46 = j38 + (j43 * j7);
                int i18 = (int) j46;
                iArr2[5] = (i18 << 1) | i17;
                long j47 = j40 + (j46 >>> 32) + (j43 * j12);
                long j48 = j42 + (j47 >>> 32) + (j16 * j43);
                long j49 = j41 + (j48 >>> 32) + (j43 * j23);
                long j50 = j44 + (j49 >>> 32) + (j43 * j32);
                long j51 = j45 + (j50 >>> 32);
                int i19 = (int) j47;
                iArr2[6] = (i19 << 1) | (i18 >>> 31);
                int i20 = i19 >>> 31;
                int i21 = (int) j48;
                iArr2[7] = i20 | (i21 << 1);
                int i22 = i21 >>> 31;
                int i23 = (int) j49;
                iArr2[8] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) j50;
                iArr2[9] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) j51;
                iArr2[10] = i26 | (i27 << 1);
                iArr2[11] = (i27 >>> 31) | ((iArr2[11] + ((int) (j51 >> 32))) << 1);
                return;
            }
            i8 = i10;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154562M) - (((long) iArr2[0]) & f154562M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[1]) & f154562M) - (((long) iArr2[1]) & f154562M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[2]) & f154562M) - (((long) iArr2[2]) & f154562M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[3]) & f154562M) - (((long) iArr2[3]) & f154562M));
        iArr3[3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[4]) & f154562M) - (((long) iArr2[4]) & f154562M));
        iArr3[4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[5]) & f154562M) - (((long) iArr2[5]) & f154562M));
        iArr3[5] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((((long) iArr3[0]) & f154562M) - (((long) iArr[0]) & f154562M)) - (((long) iArr2[0]) & f154562M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + (((((long) iArr3[1]) & f154562M) - (((long) iArr[1]) & f154562M)) - (((long) iArr2[1]) & f154562M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + (((((long) iArr3[2]) & f154562M) - (((long) iArr[2]) & f154562M)) - (((long) iArr2[2]) & f154562M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + (((((long) iArr3[3]) & f154562M) - (((long) iArr[3]) & f154562M)) - (((long) iArr2[3]) & f154562M));
        iArr3[3] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[4]) & f154562M) - (((long) iArr[4]) & f154562M)) - (((long) iArr2[4]) & f154562M));
        iArr3[4] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[5]) & f154562M) - (((long) iArr[5]) & f154562M)) - (((long) iArr2[5]) & f154562M));
        iArr3[5] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr2[0]) & f154562M) - (((long) iArr[0]) & f154562M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr2[1]) & f154562M) - (((long) iArr[1]) & f154562M));
        iArr2[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr2[2]) & f154562M) - (((long) iArr[2]) & f154562M));
        iArr2[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr2[3]) & f154562M) - (((long) iArr[3]) & f154562M));
        iArr2[3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[4]) & f154562M) - (((long) iArr[4]) & f154562M));
        iArr2[4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[5]) & f154562M) - (f154562M & ((long) iArr[5])));
        iArr2[5] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i7 = 0; i7 < 6; i7++) {
            int i8 = iArr[i7];
            if (i8 != 0) {
                Pack.intToBigEndian(i8, bArr, (5 - i7) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i7 = 0; i7 < 3; i7++) {
            long j7 = jArr[i7];
            if (j7 != 0) {
                Pack.longToBigEndian(j7, bArr, (2 - i7) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
    }

    public static boolean gte(int[] iArr, int i7, int[] iArr2, int i8) {
        for (int i9 = 5; i9 >= 0; i9--) {
            int i10 = iArr[i7 + i9] ^ Integer.MIN_VALUE;
            int i11 = Integer.MIN_VALUE ^ iArr2[i8 + i9];
            if (i10 < i11) {
                return false;
            }
            if (i10 > i11) {
                return true;
            }
        }
        return true;
    }

    public static int addTo(int[] iArr, int i7, int[] iArr2, int i8, int i9) {
        long j7 = (((long) i9) & f154562M) + (((long) iArr[i7]) & f154562M) + (((long) iArr2[i8]) & f154562M);
        iArr2[i8] = (int) j7;
        int i10 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154562M) + (((long) iArr2[i10]) & f154562M);
        iArr2[i10] = (int) j8;
        int i11 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154562M) + (((long) iArr2[i11]) & f154562M);
        iArr2[i11] = (int) j9;
        int i12 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154562M) + (((long) iArr2[i12]) & f154562M);
        iArr2[i12] = (int) j10;
        int i13 = i8 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i7 + 4]) & f154562M) + (((long) iArr2[i13]) & f154562M);
        iArr2[i13] = (int) j11;
        int i14 = i8 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i7 + 5]) & f154562M) + (f154562M & ((long) iArr2[i14]));
        iArr2[i14] = (int) j12;
        return (int) (j12 >>> 32);
    }

    public static int sub(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = (((long) iArr[i7]) & f154562M) - (((long) iArr2[i8]) & f154562M);
        iArr3[i9] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[i7 + 1]) & f154562M) - (((long) iArr2[i8 + 1]) & f154562M));
        iArr3[i9 + 1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[i7 + 2]) & f154562M) - (((long) iArr2[i8 + 2]) & f154562M));
        iArr3[i9 + 2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[i7 + 3]) & f154562M) - (((long) iArr2[i8 + 3]) & f154562M));
        iArr3[i9 + 3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i7 + 4]) & f154562M) - (((long) iArr2[i8 + 4]) & f154562M));
        iArr3[i9 + 4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i7 + 5]) & f154562M) - (((long) iArr2[i8 + 5]) & f154562M));
        iArr3[i9 + 5] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static int subFrom(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr2[i8]) & f154562M) - (((long) iArr[i7]) & f154562M);
        iArr2[i8] = (int) j7;
        int i9 = i8 + 1;
        long j8 = (j7 >> 32) + ((((long) iArr2[i9]) & f154562M) - (((long) iArr[i7 + 1]) & f154562M));
        iArr2[i9] = (int) j8;
        int i10 = i8 + 2;
        long j9 = (j8 >> 32) + ((((long) iArr2[i10]) & f154562M) - (((long) iArr[i7 + 2]) & f154562M));
        iArr2[i10] = (int) j9;
        int i11 = i8 + 3;
        long j10 = (j9 >> 32) + ((((long) iArr2[i11]) & f154562M) - (((long) iArr[i7 + 3]) & f154562M));
        iArr2[i11] = (int) j10;
        int i12 = i8 + 4;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & f154562M) - (((long) iArr[i7 + 4]) & f154562M));
        iArr2[i12] = (int) j11;
        int i13 = i8 + 5;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & f154562M) - (((long) iArr[i7 + 5]) & f154562M));
        iArr2[i13] = (int) j12;
        return (int) (j12 >> 32);
    }

    public static int mulAddTo(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = ((long) iArr2[i8]) & f154562M;
        long j8 = ((long) iArr2[i8 + 1]) & f154562M;
        long j9 = ((long) iArr2[i8 + 2]) & f154562M;
        long j10 = ((long) iArr2[i8 + 3]) & f154562M;
        long j11 = ((long) iArr2[i8 + 4]) & f154562M;
        long j12 = ((long) iArr2[i8 + 5]) & f154562M;
        long j13 = 0;
        int i10 = 0;
        int i11 = i9;
        while (i10 < 6) {
            long j14 = ((long) iArr[i7 + i10]) & f154562M;
            long j15 = j7;
            long j16 = (j14 * j7) + (((long) iArr3[i11]) & f154562M);
            iArr3[i11] = (int) j16;
            int i12 = i11 + 1;
            long j17 = (j16 >>> 32) + (j14 * j8) + (((long) iArr3[i12]) & f154562M);
            iArr3[i12] = (int) j17;
            int i13 = i11 + 2;
            long j18 = (j17 >>> 32) + (j14 * j9) + (((long) iArr3[i13]) & f154562M);
            iArr3[i13] = (int) j18;
            int i14 = i11 + 3;
            long j19 = (j18 >>> 32) + (j14 * j10) + (((long) iArr3[i14]) & f154562M);
            iArr3[i14] = (int) j19;
            int i15 = i11 + 4;
            long j20 = (j19 >>> 32) + (j14 * j11) + (((long) iArr3[i15]) & f154562M);
            iArr3[i15] = (int) j20;
            int i16 = i11 + 5;
            long j21 = (j20 >>> 32) + (j14 * j12) + (((long) iArr3[i16]) & f154562M);
            iArr3[i16] = (int) j21;
            int i17 = i11 + 6;
            long j22 = (j21 >>> 32) + j13 + (((long) iArr3[i17]) & f154562M);
            iArr3[i17] = (int) j22;
            j13 = j22 >>> 32;
            i10++;
            j9 = j9;
            j7 = j15;
            i11 = i12;
            j8 = j8;
        }
        return (int) j13;
    }

    public static void mul(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = ((long) iArr2[i8]) & f154562M;
        long j8 = ((long) iArr2[i8 + 1]) & f154562M;
        long j9 = ((long) iArr2[i8 + 2]) & f154562M;
        long j10 = ((long) iArr2[i8 + 3]) & f154562M;
        long j11 = ((long) iArr2[i8 + 4]) & f154562M;
        long j12 = ((long) iArr2[i8 + 5]) & f154562M;
        long j13 = ((long) iArr[i7]) & f154562M;
        long j14 = j13 * j7;
        iArr3[i9] = (int) j14;
        long j15 = (j14 >>> 32) + (j13 * j8);
        iArr3[i9 + 1] = (int) j15;
        long j16 = (j15 >>> 32) + (j13 * j9);
        iArr3[i9 + 2] = (int) j16;
        long j17 = (j16 >>> 32) + (j13 * j10);
        iArr3[i9 + 3] = (int) j17;
        long j18 = (j17 >>> 32) + (j13 * j11);
        iArr3[i9 + 4] = (int) j18;
        long j19 = (j18 >>> 32) + (j13 * j12);
        iArr3[i9 + 5] = (int) j19;
        iArr3[i9 + 6] = (int) (j19 >>> 32);
        int i10 = i9;
        int i11 = 1;
        while (i11 < 6) {
            int i12 = i10 + 1;
            long j20 = ((long) iArr[i7 + i11]) & f154562M;
            long j21 = j12;
            long j22 = (j20 * j7) + (((long) iArr3[i12]) & f154562M);
            iArr3[i12] = (int) j22;
            int i13 = i10 + 2;
            int i14 = i11;
            long j23 = (j22 >>> 32) + (j20 * j8) + (((long) iArr3[i13]) & f154562M);
            iArr3[i13] = (int) j23;
            int i15 = i10 + 3;
            long j24 = (j23 >>> 32) + (j20 * j9) + (((long) iArr3[i15]) & f154562M);
            iArr3[i15] = (int) j24;
            int i16 = i10 + 4;
            int i17 = i10;
            long j25 = (j24 >>> 32) + (j20 * j10) + (((long) iArr3[i16]) & f154562M);
            iArr3[i16] = (int) j25;
            int i18 = i17 + 5;
            long j26 = (j25 >>> 32) + (j20 * j11) + (((long) iArr3[i18]) & f154562M);
            iArr3[i18] = (int) j26;
            int i19 = i17 + 6;
            long j27 = (j26 >>> 32) + (j20 * j21) + (((long) iArr3[i19]) & f154562M);
            iArr3[i19] = (int) j27;
            iArr3[i17 + 7] = (int) (j27 >>> 32);
            i11 = i14 + 1;
            i10 = i12;
            j12 = j21;
            j9 = j9;
        }
    }

    public static void square(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = ((long) iArr[i7]) & f154562M;
        int i9 = 0;
        int i10 = 12;
        int i11 = 5;
        while (true) {
            int i12 = i11 - 1;
            long j8 = ((long) iArr[i7 + i11]) & f154562M;
            long j9 = j8 * j8;
            iArr2[i8 + (i10 - 1)] = (i9 << 31) | ((int) (j9 >>> 33));
            i10 -= 2;
            iArr2[i8 + i10] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i12 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154562M);
                iArr2[i8] = (int) j10;
                int i13 = ((int) (j10 >>> 32)) & 1;
                long j12 = ((long) iArr[i7 + 1]) & f154562M;
                int i14 = i8 + 2;
                long j13 = ((long) iArr2[i14]) & f154562M;
                long j14 = j11 + (j12 * j7);
                int i15 = (int) j14;
                iArr2[i8 + 1] = (i15 << 1) | i13;
                int i16 = i15 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[i7 + 2]) & f154562M;
                int i17 = i8 + 3;
                long j17 = ((long) iArr2[i17]) & f154562M;
                int i18 = i8 + 4;
                long j18 = ((long) iArr2[i18]) & f154562M;
                long j19 = j15 + (j16 * j7);
                int i19 = (int) j19;
                iArr2[i14] = (i19 << 1) | i16;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j20 & f154562M;
                long j22 = ((long) iArr[i7 + 3]) & f154562M;
                int i20 = i8 + 5;
                long j23 = ((long) iArr2[i20]) & f154562M;
                int i21 = i8 + 6;
                long j24 = ((long) iArr2[i21]) & f154562M;
                long j25 = j21 + (j22 * j7);
                int i22 = (int) j25;
                iArr2[i17] = (i22 << 1) | (i19 >>> 31);
                long j26 = j18 + (j20 >>> 32) + (j25 >>> 32) + (j22 * j12);
                long j27 = j23 + (j26 >>> 32) + (j22 * j16);
                long j28 = j26 & f154562M;
                long j29 = j24 + (j27 >>> 32);
                long j30 = j27 & f154562M;
                long j31 = ((long) iArr[i7 + 4]) & f154562M;
                int i23 = i8 + 7;
                long j32 = ((long) iArr2[i23]) & f154562M;
                int i24 = i8 + 8;
                long j33 = ((long) iArr2[i24]) & f154562M;
                long j34 = j28 + (j31 * j7);
                int i25 = (int) j34;
                iArr2[i18] = (i25 << 1) | (i22 >>> 31);
                int i26 = i25 >>> 31;
                long j35 = j30 + (j34 >>> 32) + (j31 * j12);
                long j36 = j29 + (j35 >>> 32) + (j31 * j16);
                long j37 = j35 & f154562M;
                long j38 = j32 + (j36 >>> 32) + (j31 * j22);
                long j39 = j36 & f154562M;
                long j40 = j33 + (j38 >>> 32);
                long j41 = j38 & f154562M;
                long j42 = ((long) iArr[i7 + 5]) & f154562M;
                int i27 = i8 + 9;
                long j43 = ((long) iArr2[i27]) & f154562M;
                int i28 = i8 + 10;
                long j44 = ((long) iArr2[i28]) & f154562M;
                long j45 = j37 + (j7 * j42);
                int i29 = (int) j45;
                iArr2[i20] = (i29 << 1) | i26;
                long j46 = j39 + (j45 >>> 32) + (j12 * j42);
                long j47 = j41 + (j46 >>> 32) + (j42 * j16);
                long j48 = j40 + (j47 >>> 32) + (j42 * j22);
                long j49 = j43 + (j48 >>> 32) + (j42 * j31);
                long j50 = j44 + (j49 >>> 32);
                int i30 = (int) j46;
                iArr2[i21] = (i29 >>> 31) | (i30 << 1);
                int i31 = i30 >>> 31;
                int i32 = (int) j47;
                iArr2[i23] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) j48;
                iArr2[i24] = i33 | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) j49;
                iArr2[i27] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) j50;
                iArr2[i28] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = i8 + 11;
                iArr2[i40] = i39 | ((iArr2[i40] + ((int) (j50 >> 32))) << 1);
                return;
            }
            i11 = i12;
        }
    }
}
