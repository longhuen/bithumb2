package org.spongycastle.math.raw;

import java.math.BigInteger;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Nat128 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154560M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154560M) + (((long) iArr2[0]) & f154560M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154560M) + (((long) iArr2[1]) & f154560M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154560M) + (((long) iArr2[2]) & f154560M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154560M) + (((long) iArr2[3]) & f154560M);
        iArr3[3] = (int) j10;
        return (int) (j10 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154560M) + (((long) iArr2[0]) & f154560M) + (((long) iArr3[0]) & f154560M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154560M) + (((long) iArr2[1]) & f154560M) + (((long) iArr3[1]) & f154560M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154560M) + (((long) iArr2[2]) & f154560M) + (((long) iArr3[2]) & f154560M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154560M) + (((long) iArr2[3]) & f154560M) + (((long) iArr3[3]) & f154560M);
        iArr3[3] = (int) j10;
        return (int) (j10 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr[0]) & f154560M) + (((long) iArr2[0]) & f154560M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154560M) + (((long) iArr2[1]) & f154560M);
        iArr2[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154560M) + (((long) iArr2[2]) & f154560M);
        iArr2[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154560M) + (f154560M & ((long) iArr2[3]));
        iArr2[3] = (int) j10;
        return (int) (j10 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr[i7]) & f154560M) + (((long) iArr2[i8]) & f154560M);
        int i9 = (int) j7;
        iArr[i7] = i9;
        iArr2[i8] = i9;
        int i10 = i7 + 1;
        int i11 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i10]) & f154560M) + (((long) iArr2[i11]) & f154560M);
        int i12 = (int) j8;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i7 + 2;
        int i14 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i13]) & f154560M) + (((long) iArr2[i14]) & f154560M);
        int i15 = (int) j9;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i7 + 3;
        int i17 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i16]) & f154560M) + (f154560M & ((long) iArr2[i17]));
        int i18 = (int) j10;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        return (int) (j10 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
    }

    public static int[] create() {
        return new int[4];
    }

    public static long[] create64() {
        return new long[2];
    }

    public static int[] createExt() {
        return new int[8];
    }

    public static long[] createExt64() {
        return new long[4];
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
        for (int i7 = 3; i7 >= 0; i7--) {
            if (iArr[i7] != iArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i7 = 1; i7 >= 0; i7--) {
            if (jArr[i7] != jArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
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
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 128) {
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
            if (i9 < 0 || i9 >= 4) {
                return 0;
            }
            i8 = iArr[i9] >>> (i7 & 31);
        }
        return i8 & 1;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i7 = 3; i7 >= 0; i7--) {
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
        for (int i7 = 1; i7 < 4; i7++) {
            if (iArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isOne64(long[] jArr) {
        return jArr[0] == 1 && jArr[1] == 0;
    }

    public static boolean isZero(int[] iArr) {
        for (int i7 = 0; i7 < 4; i7++) {
            if (iArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i7 = 0; i7 < 2; i7++) {
            if (jArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((long) iArr2[0]) & f154560M;
        int i7 = 1;
        long j8 = ((long) iArr2[1]) & f154560M;
        long j9 = ((long) iArr2[2]) & f154560M;
        long j10 = ((long) iArr2[3]) & f154560M;
        long j11 = ((long) iArr[0]) & f154560M;
        long j12 = j11 * j7;
        iArr3[0] = (int) j12;
        char c7 = ' ';
        long j13 = (j12 >>> 32) + (j11 * j8);
        iArr3[1] = (int) j13;
        long j14 = (j13 >>> 32) + (j11 * j9);
        iArr3[2] = (int) j14;
        long j15 = (j14 >>> 32) + (j11 * j10);
        iArr3[3] = (int) j15;
        int i8 = (int) (j15 >>> 32);
        iArr3[4] = i8;
        for (int i9 = 4; i7 < i9; i9 = 4) {
            long j16 = ((long) iArr[i7]) & f154560M;
            long j17 = (j16 * j7) + (((long) iArr3[i7]) & f154560M);
            iArr3[i7] = (int) j17;
            int i10 = i7 + 1;
            long j18 = j7;
            long j19 = (j17 >>> c7) + (j16 * j8) + (((long) iArr3[i10]) & f154560M);
            iArr3[i10] = (int) j19;
            int i11 = i7 + 2;
            long j20 = (j19 >>> 32) + (j16 * j9) + (((long) iArr3[i11]) & f154560M);
            iArr3[i11] = (int) j20;
            c7 = ' ';
            int i12 = i7 + 3;
            long j21 = (j20 >>> 32) + (j16 * j10) + (((long) iArr3[i12]) & f154560M);
            iArr3[i12] = (int) j21;
            iArr3[i7 + 4] = (int) (j21 >>> 32);
            i7 = i10;
            j7 = j18;
            j8 = j8;
        }
    }

    public static long mul33Add(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j7 = ((long) i7) & f154560M;
        long j8 = ((long) iArr[i8]) & f154560M;
        long j9 = (j7 * j8) + (((long) iArr2[i9]) & f154560M);
        iArr3[i10] = (int) j9;
        long j10 = ((long) iArr[i8 + 1]) & f154560M;
        long j11 = (j9 >>> 32) + (j7 * j10) + j8 + (((long) iArr2[i9 + 1]) & f154560M);
        iArr3[i10 + 1] = (int) j11;
        long j12 = j11 >>> 32;
        long j13 = ((long) iArr[i8 + 2]) & f154560M;
        long j14 = j12 + (j7 * j13) + j10 + (((long) iArr2[i9 + 2]) & f154560M);
        iArr3[i10 + 2] = (int) j14;
        long j15 = ((long) iArr[i8 + 3]) & f154560M;
        long j16 = (j14 >>> 32) + (j7 * j15) + j13 + (f154560M & ((long) iArr2[i9 + 3]));
        iArr3[i10 + 3] = (int) j16;
        return (j16 >>> 32) + j15;
    }

    public static int mul33DWordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154560M;
        long j9 = j7 & f154560M;
        long j10 = (j8 * j9) + (((long) iArr[i8]) & f154560M);
        iArr[i8] = (int) j10;
        long j11 = j7 >>> 32;
        long j12 = (j8 * j11) + j9;
        int i9 = i8 + 1;
        long j13 = (j10 >>> 32) + j12 + (((long) iArr[i9]) & f154560M);
        iArr[i9] = (int) j13;
        int i10 = i8 + 2;
        long j14 = (j13 >>> 32) + j11 + (((long) iArr[i10]) & f154560M);
        iArr[i10] = (int) j14;
        int i11 = i8 + 3;
        long j15 = (j14 >>> 32) + (((long) iArr[i11]) & f154560M);
        iArr[i11] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int mul33WordAdd(int i7, int i8, int[] iArr, int i9) {
        long j7 = ((long) i7) & f154560M;
        long j8 = ((long) i8) & f154560M;
        long j9 = (j7 * j8) + (((long) iArr[i9]) & f154560M);
        iArr[i9] = (int) j9;
        int i10 = i9 + 1;
        long j10 = (j9 >>> 32) + j8 + (((long) iArr[i10]) & f154560M);
        iArr[i10] = (int) j10;
        long j11 = j10 >>> 32;
        int i11 = i9 + 2;
        long j12 = j11 + (((long) iArr[i11]) & f154560M);
        iArr[i11] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(4, iArr, i9, 3);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i7 = 0;
        long j7 = ((long) iArr2[0]) & f154560M;
        long j8 = ((long) iArr2[1]) & f154560M;
        long j9 = ((long) iArr2[2]) & f154560M;
        long j10 = ((long) iArr2[3]) & f154560M;
        long j11 = 0;
        while (i7 < 4) {
            long j12 = ((long) iArr[i7]) & f154560M;
            long j13 = j7;
            long j14 = (((long) iArr3[i7]) & f154560M) + (j12 * j7);
            iArr3[i7] = (int) j14;
            int i8 = i7 + 1;
            long j15 = (j14 >>> 32) + (j12 * j8) + (((long) iArr3[i8]) & f154560M);
            iArr3[i8] = (int) j15;
            int i9 = i7 + 2;
            long j16 = (j15 >>> 32) + (j12 * j9) + (((long) iArr3[i9]) & f154560M);
            iArr3[i9] = (int) j16;
            int i10 = i7 + 3;
            long j17 = (j16 >>> 32) + (j12 * j10) + (((long) iArr3[i10]) & f154560M);
            iArr3[i10] = (int) j17;
            int i11 = i7 + 4;
            long j18 = (j17 >>> 32) + j11 + (((long) iArr3[i11]) & f154560M);
            iArr3[i11] = (int) j18;
            j11 = j18 >>> 32;
            i7 = i8;
            j7 = j13;
            j8 = j8;
        }
        return (int) j11;
    }

    public static int mulWord(int i7, int[] iArr, int[] iArr2, int i8) {
        long j7 = ((long) i7) & f154560M;
        long j8 = 0;
        int i9 = 0;
        do {
            long j9 = j8 + ((((long) iArr[i9]) & f154560M) * j7);
            iArr2[i8 + i9] = (int) j9;
            j8 = j9 >>> 32;
            i9++;
        } while (i9 < 4);
        return (int) j8;
    }

    public static int mulWordAddExt(int i7, int[] iArr, int i8, int[] iArr2, int i9) {
        long j7 = ((long) i7) & f154560M;
        long j8 = ((((long) iArr[i8]) & f154560M) * j7) + (((long) iArr2[i9]) & f154560M);
        iArr2[i9] = (int) j8;
        int i10 = i9 + 1;
        long j9 = (j8 >>> 32) + ((((long) iArr[i8 + 1]) & f154560M) * j7) + (((long) iArr2[i10]) & f154560M);
        iArr2[i10] = (int) j9;
        int i11 = i9 + 2;
        long j10 = (j9 >>> 32) + ((((long) iArr[i8 + 2]) & f154560M) * j7) + (((long) iArr2[i11]) & f154560M);
        iArr2[i11] = (int) j10;
        int i12 = i9 + 3;
        long j11 = (j10 >>> 32) + (j7 * (((long) iArr[i8 + 3]) & f154560M)) + (((long) iArr2[i12]) & f154560M);
        iArr2[i12] = (int) j11;
        return (int) (j11 >>> 32);
    }

    public static int mulWordDwordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154560M;
        long j9 = ((j7 & f154560M) * j8) + (((long) iArr[i8]) & f154560M);
        iArr[i8] = (int) j9;
        long j10 = j8 * (j7 >>> 32);
        int i9 = i8 + 1;
        long j11 = (j9 >>> 32) + j10 + (((long) iArr[i9]) & f154560M);
        iArr[i9] = (int) j11;
        int i10 = i8 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10]) & f154560M);
        iArr[i10] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(4, iArr, i8, 3);
    }

    public static int mulWordsAdd(int i7, int i8, int[] iArr, int i9) {
        long j7 = ((((long) i8) & f154560M) * (((long) i7) & f154560M)) + (((long) iArr[i9]) & f154560M);
        iArr[i9] = (int) j7;
        int i10 = i9 + 1;
        long j8 = (j7 >>> 32) + (f154560M & ((long) iArr[i10]));
        iArr[i10] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(4, iArr, i9, 2);
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[0]) & f154560M;
        int i7 = 8;
        int i8 = 3;
        int i9 = 0;
        while (true) {
            int i10 = i8 - 1;
            long j8 = ((long) iArr[i8]) & f154560M;
            long j9 = j8 * j8;
            iArr2[i7 - 1] = (i9 << 31) | ((int) (j9 >>> 33));
            i7 -= 2;
            iArr2[i7] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i10 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154560M);
                iArr2[0] = (int) j10;
                long j12 = ((long) iArr[1]) & f154560M;
                long j13 = ((long) iArr2[2]) & f154560M;
                long j14 = j11 + (j12 * j7);
                int i11 = (int) j14;
                iArr2[1] = (i11 << 1) | (((int) (j10 >>> 32)) & 1);
                int i12 = i11 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[2]) & f154560M;
                long j17 = ((long) iArr2[3]) & f154560M;
                long j18 = ((long) iArr2[4]) & f154560M;
                long j19 = j15 + (j16 * j7);
                int i13 = (int) j19;
                iArr2[2] = (i13 << 1) | i12;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j18 + (j20 >>> 32);
                long j22 = j20 & f154560M;
                long j23 = ((long) iArr[3]) & f154560M;
                long j24 = ((long) iArr2[5]) & f154560M;
                long j25 = ((long) iArr2[6]) & f154560M;
                long j26 = j22 + (j7 * j23);
                int i14 = (int) j26;
                iArr2[3] = (i14 << 1) | (i13 >>> 31);
                long j27 = j21 + (j26 >>> 32) + (j12 * j23);
                long j28 = j24 + (j27 >>> 32) + (j23 * j16);
                long j29 = j25 + (j28 >>> 32);
                long j30 = j28 & f154560M;
                int i15 = (int) j27;
                iArr2[4] = (i14 >>> 31) | (i15 << 1);
                int i16 = (int) j30;
                iArr2[5] = (i15 >>> 31) | (i16 << 1);
                int i17 = (int) j29;
                iArr2[6] = (i16 >>> 31) | (i17 << 1);
                iArr2[7] = (i17 >>> 31) | ((iArr2[7] + ((int) (j29 >> 32))) << 1);
                return;
            }
            i8 = i10;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154560M) - (((long) iArr2[0]) & f154560M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[1]) & f154560M) - (((long) iArr2[1]) & f154560M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[2]) & f154560M) - (((long) iArr2[2]) & f154560M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[3]) & f154560M) - (((long) iArr2[3]) & f154560M));
        iArr3[3] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((((long) iArr3[0]) & f154560M) - (((long) iArr[0]) & f154560M)) - (((long) iArr2[0]) & f154560M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + (((((long) iArr3[1]) & f154560M) - (((long) iArr[1]) & f154560M)) - (((long) iArr2[1]) & f154560M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + (((((long) iArr3[2]) & f154560M) - (((long) iArr[2]) & f154560M)) - (((long) iArr2[2]) & f154560M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + (((((long) iArr3[3]) & f154560M) - (((long) iArr[3]) & f154560M)) - (((long) iArr2[3]) & f154560M));
        iArr3[3] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr2[0]) & f154560M) - (((long) iArr[0]) & f154560M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr2[1]) & f154560M) - (((long) iArr[1]) & f154560M));
        iArr2[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr2[2]) & f154560M) - (((long) iArr[2]) & f154560M));
        iArr2[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr2[3]) & f154560M) - (f154560M & ((long) iArr[3])));
        iArr2[3] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[16];
        for (int i7 = 0; i7 < 4; i7++) {
            int i8 = iArr[i7];
            if (i8 != 0) {
                Pack.intToBigEndian(i8, bArr, (3 - i7) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[16];
        for (int i7 = 0; i7 < 2; i7++) {
            long j7 = jArr[i7];
            if (j7 != 0) {
                Pack.longToBigEndian(j7, bArr, (1 - i7) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
    }

    public static boolean gte(int[] iArr, int i7, int[] iArr2, int i8) {
        for (int i9 = 3; i9 >= 0; i9--) {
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
        long j7 = (((long) i9) & f154560M) + (((long) iArr[i7]) & f154560M) + (((long) iArr2[i8]) & f154560M);
        iArr2[i8] = (int) j7;
        int i10 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154560M) + (((long) iArr2[i10]) & f154560M);
        iArr2[i10] = (int) j8;
        int i11 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154560M) + (((long) iArr2[i11]) & f154560M);
        iArr2[i11] = (int) j9;
        int i12 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154560M) + (f154560M & ((long) iArr2[i12]));
        iArr2[i12] = (int) j10;
        return (int) (j10 >>> 32);
    }

    public static int sub(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = (((long) iArr[i7]) & f154560M) - (((long) iArr2[i8]) & f154560M);
        iArr3[i9] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[i7 + 1]) & f154560M) - (((long) iArr2[i8 + 1]) & f154560M));
        iArr3[i9 + 1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[i7 + 2]) & f154560M) - (((long) iArr2[i8 + 2]) & f154560M));
        iArr3[i9 + 2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[i7 + 3]) & f154560M) - (((long) iArr2[i8 + 3]) & f154560M));
        iArr3[i9 + 3] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static int subFrom(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr2[i8]) & f154560M) - (((long) iArr[i7]) & f154560M);
        iArr2[i8] = (int) j7;
        int i9 = i8 + 1;
        long j8 = (j7 >> 32) + ((((long) iArr2[i9]) & f154560M) - (((long) iArr[i7 + 1]) & f154560M));
        iArr2[i9] = (int) j8;
        int i10 = i8 + 2;
        long j9 = (j8 >> 32) + ((((long) iArr2[i10]) & f154560M) - (((long) iArr[i7 + 2]) & f154560M));
        iArr2[i10] = (int) j9;
        int i11 = i8 + 3;
        long j10 = (j9 >> 32) + ((((long) iArr2[i11]) & f154560M) - (((long) iArr[i7 + 3]) & f154560M));
        iArr2[i11] = (int) j10;
        return (int) (j10 >> 32);
    }

    public static int mulAddTo(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = iArr2[i8];
        long j8 = f154560M;
        long j9 = j7 & f154560M;
        long j10 = ((long) iArr2[i8 + 1]) & f154560M;
        long j11 = ((long) iArr2[i8 + 2]) & f154560M;
        long j12 = ((long) iArr2[i8 + 3]) & f154560M;
        long j13 = 0;
        int i10 = 0;
        int i11 = i9;
        while (i10 < 4) {
            long j14 = ((long) iArr[i7 + i10]) & j8;
            long j15 = j9;
            long j16 = (j14 * j9) + (((long) iArr3[i11]) & j8);
            iArr3[i11] = (int) j16;
            int i12 = i11 + 1;
            long j17 = (j16 >>> 32) + (j14 * j10) + (((long) iArr3[i12]) & f154560M);
            iArr3[i12] = (int) j17;
            int i13 = i11 + 2;
            long j18 = (j17 >>> 32) + (j14 * j11) + (((long) iArr3[i13]) & f154560M);
            iArr3[i13] = (int) j18;
            int i14 = i11 + 3;
            long j19 = (j18 >>> 32) + (j14 * j12) + (((long) iArr3[i14]) & f154560M);
            iArr3[i14] = (int) j19;
            int i15 = i11 + 4;
            long j20 = (j19 >>> 32) + j13 + (((long) iArr3[i15]) & f154560M);
            iArr3[i15] = (int) j20;
            j13 = j20 >>> 32;
            i10++;
            i11 = i12;
            j8 = 4294967295L;
            j9 = j15;
            j10 = j10;
        }
        return (int) j13;
    }

    public static void mul(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = ((long) iArr2[i8]) & f154560M;
        long j8 = ((long) iArr2[i8 + 1]) & f154560M;
        long j9 = ((long) iArr2[i8 + 2]) & f154560M;
        long j10 = ((long) iArr2[i8 + 3]) & f154560M;
        long j11 = ((long) iArr[i7]) & f154560M;
        long j12 = j11 * j7;
        iArr3[i9] = (int) j12;
        char c7 = ' ';
        long j13 = (j12 >>> 32) + (j11 * j8);
        iArr3[i9 + 1] = (int) j13;
        long j14 = (j13 >>> 32) + (j11 * j9);
        iArr3[i9 + 2] = (int) j14;
        long j15 = (j14 >>> 32) + (j11 * j10);
        iArr3[i9 + 3] = (int) j15;
        iArr3[i9 + 4] = (int) (j15 >>> 32);
        int i10 = i9;
        int i11 = 1;
        while (i11 < 4) {
            int i12 = i10 + 1;
            long j16 = ((long) iArr[i7 + i11]) & f154560M;
            long j17 = j7;
            long j18 = (j16 * j7) + (((long) iArr3[i12]) & f154560M);
            iArr3[i12] = (int) j18;
            int i13 = i10 + 2;
            long j19 = (j18 >>> c7) + (j16 * j8) + (((long) iArr3[i13]) & f154560M);
            iArr3[i13] = (int) j19;
            int i14 = i10 + 3;
            long j20 = (j19 >>> 32) + (j16 * j9) + (((long) iArr3[i14]) & f154560M);
            iArr3[i14] = (int) j20;
            int i15 = i10 + 4;
            long j21 = (j20 >>> 32) + (j16 * j10) + (((long) iArr3[i15]) & f154560M);
            iArr3[i15] = (int) j21;
            iArr3[i10 + 5] = (int) (j21 >>> 32);
            i11++;
            i10 = i12;
            j9 = j9;
            j7 = j17;
            j8 = j8;
            c7 = ' ';
        }
    }

    public static void square(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = ((long) iArr[i7]) & f154560M;
        int i9 = 0;
        int i10 = 8;
        int i11 = 3;
        while (true) {
            int i12 = i11 - 1;
            long j8 = ((long) iArr[i7 + i11]) & f154560M;
            long j9 = j8 * j8;
            iArr2[i8 + (i10 - 1)] = (i9 << 31) | ((int) (j9 >>> 33));
            i10 -= 2;
            iArr2[i8 + i10] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i12 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154560M);
                iArr2[i8] = (int) j10;
                int i13 = ((int) (j10 >>> 32)) & 1;
                long j12 = ((long) iArr[i7 + 1]) & f154560M;
                int i14 = i8 + 2;
                long j13 = ((long) iArr2[i14]) & f154560M;
                long j14 = j11 + (j12 * j7);
                int i15 = (int) j14;
                iArr2[i8 + 1] = (i15 << 1) | i13;
                int i16 = i15 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[i7 + 2]) & f154560M;
                int i17 = i8 + 3;
                long j17 = ((long) iArr2[i17]) & f154560M;
                int i18 = i8 + 4;
                long j18 = ((long) iArr2[i18]) & f154560M;
                long j19 = j15 + (j16 * j7);
                int i19 = (int) j19;
                iArr2[i14] = (i19 << 1) | i16;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j20 & f154560M;
                long j22 = ((long) iArr[i7 + 3]) & f154560M;
                int i20 = i8 + 5;
                long j23 = ((long) iArr2[i20]) & f154560M;
                int i21 = i8 + 6;
                long j24 = f154560M & ((long) iArr2[i21]);
                long j25 = j21 + (j7 * j22);
                int i22 = (int) j25;
                iArr2[i17] = (i22 << 1) | (i19 >>> 31);
                long j26 = j18 + (j20 >>> 32) + (j25 >>> 32) + (j12 * j22);
                long j27 = j23 + (j26 >>> 32) + (j22 * j16);
                long j28 = j24 + (j27 >>> 32);
                int i23 = (int) j26;
                iArr2[i18] = (i22 >>> 31) | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) j27;
                iArr2[i20] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) j28;
                iArr2[i21] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = i8 + 7;
                iArr2[i29] = i28 | ((iArr2[i29] + ((int) (j28 >> 32))) << 1);
                return;
            }
            i11 = i12;
        }
    }
}
