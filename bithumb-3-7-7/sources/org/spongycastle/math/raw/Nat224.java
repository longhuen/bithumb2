package org.spongycastle.math.raw;

import java.math.BigInteger;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Nat224 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154563M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154563M) + (((long) iArr2[0]) & f154563M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154563M) + (((long) iArr2[1]) & f154563M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154563M) + (((long) iArr2[2]) & f154563M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154563M) + (((long) iArr2[3]) & f154563M);
        iArr3[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154563M) + (((long) iArr2[4]) & f154563M);
        iArr3[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154563M) + (((long) iArr2[5]) & f154563M);
        iArr3[5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[6]) & f154563M) + (((long) iArr2[6]) & f154563M);
        iArr3[6] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154563M) + (((long) iArr2[0]) & f154563M) + (((long) iArr3[0]) & f154563M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154563M) + (((long) iArr2[1]) & f154563M) + (((long) iArr3[1]) & f154563M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154563M) + (((long) iArr2[2]) & f154563M) + (((long) iArr3[2]) & f154563M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154563M) + (((long) iArr2[3]) & f154563M) + (((long) iArr3[3]) & f154563M);
        iArr3[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154563M) + (((long) iArr2[4]) & f154563M) + (((long) iArr3[4]) & f154563M);
        iArr3[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154563M) + (((long) iArr2[5]) & f154563M) + (((long) iArr3[5]) & f154563M);
        iArr3[5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[6]) & f154563M) + (((long) iArr2[6]) & f154563M) + (((long) iArr3[6]) & f154563M);
        iArr3[6] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr[0]) & f154563M) + (((long) iArr2[0]) & f154563M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154563M) + (((long) iArr2[1]) & f154563M);
        iArr2[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154563M) + (((long) iArr2[2]) & f154563M);
        iArr2[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154563M) + (((long) iArr2[3]) & f154563M);
        iArr2[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154563M) + (((long) iArr2[4]) & f154563M);
        iArr2[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154563M) + (((long) iArr2[5]) & f154563M);
        iArr2[5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[6]) & f154563M) + (f154563M & ((long) iArr2[6]));
        iArr2[6] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr[i7]) & f154563M) + (((long) iArr2[i8]) & f154563M);
        int i9 = (int) j7;
        iArr[i7] = i9;
        iArr2[i8] = i9;
        int i10 = i7 + 1;
        int i11 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i10]) & f154563M) + (((long) iArr2[i11]) & f154563M);
        int i12 = (int) j8;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i7 + 2;
        int i14 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i13]) & f154563M) + (((long) iArr2[i14]) & f154563M);
        int i15 = (int) j9;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i7 + 3;
        int i17 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i16]) & f154563M) + (((long) iArr2[i17]) & f154563M);
        int i18 = (int) j10;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i7 + 4;
        int i20 = i8 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i19]) & f154563M) + (((long) iArr2[i20]) & f154563M);
        int i21 = (int) j11;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i7 + 5;
        int i23 = i8 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i22]) & f154563M) + (((long) iArr2[i23]) & f154563M);
        int i24 = (int) j12;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i7 + 6;
        int i26 = i8 + 6;
        long j13 = (j12 >>> 32) + (((long) iArr[i25]) & f154563M) + (f154563M & ((long) iArr2[i26]));
        int i27 = (int) j13;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        return (int) (j13 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }

    public static int[] create() {
        return new int[7];
    }

    public static int[] createExt() {
        return new int[14];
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
        for (int i7 = 6; i7 >= 0; i7--) {
            if (iArr[i7] != iArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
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

    public static int getBit(int[] iArr, int i7) {
        int i8;
        if (i7 == 0) {
            i8 = iArr[0];
        } else {
            int i9 = i7 >> 5;
            if (i9 < 0 || i9 >= 7) {
                return 0;
            }
            i8 = iArr[i9] >>> (i7 & 31);
        }
        return i8 & 1;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i7 = 6; i7 >= 0; i7--) {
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
        for (int i7 = 1; i7 < 7; i7++) {
            if (iArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i7 = 0; i7 < 7; i7++) {
            if (iArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((long) iArr2[0]) & f154563M;
        long j8 = ((long) iArr2[1]) & f154563M;
        long j9 = ((long) iArr2[2]) & f154563M;
        long j10 = ((long) iArr2[3]) & f154563M;
        long j11 = ((long) iArr2[4]) & f154563M;
        long j12 = ((long) iArr2[5]) & f154563M;
        long j13 = ((long) iArr2[6]) & f154563M;
        long j14 = ((long) iArr[0]) & f154563M;
        long j15 = j14 * j7;
        iArr3[0] = (int) j15;
        char c7 = ' ';
        long j16 = (j15 >>> 32) + (j14 * j8);
        iArr3[1] = (int) j16;
        long j17 = (j16 >>> 32) + (j14 * j9);
        iArr3[2] = (int) j17;
        long j18 = (j17 >>> 32) + (j14 * j10);
        iArr3[3] = (int) j18;
        long j19 = (j18 >>> 32) + (j14 * j11);
        iArr3[4] = (int) j19;
        long j20 = (j19 >>> 32) + (j14 * j12);
        iArr3[5] = (int) j20;
        long j21 = (j20 >>> 32) + (j14 * j13);
        iArr3[6] = (int) j21;
        int i7 = (int) (j21 >>> 32);
        iArr3[7] = i7;
        int i8 = 1;
        for (int i9 = 7; i8 < i9; i9 = 7) {
            long j22 = ((long) iArr[i8]) & f154563M;
            long j23 = (j22 * j7) + (((long) iArr3[i8]) & f154563M);
            long j24 = j7;
            iArr3[i8] = (int) j23;
            int i10 = i8 + 1;
            long j25 = j8;
            long j26 = (j23 >>> c7) + (j22 * j8) + (((long) iArr3[i10]) & f154563M);
            iArr3[i10] = (int) j26;
            int i11 = i8 + 2;
            long j27 = (j26 >>> 32) + (j22 * j9) + (((long) iArr3[i11]) & f154563M);
            iArr3[i11] = (int) j27;
            int i12 = i8 + 3;
            long j28 = (j27 >>> 32) + (j22 * j10) + (((long) iArr3[i12]) & f154563M);
            iArr3[i12] = (int) j28;
            int i13 = i8 + 4;
            long j29 = (j28 >>> 32) + (j22 * j11) + (((long) iArr3[i13]) & f154563M);
            iArr3[i13] = (int) j29;
            int i14 = i8 + 5;
            long j30 = (j29 >>> 32) + (j22 * j12) + (((long) iArr3[i14]) & f154563M);
            iArr3[i14] = (int) j30;
            c7 = ' ';
            int i15 = i8 + 6;
            long j31 = (j30 >>> 32) + (j22 * j13) + (((long) iArr3[i15]) & f154563M);
            iArr3[i15] = (int) j31;
            iArr3[i8 + 7] = (int) (j31 >>> 32);
            j7 = j24;
            i8 = i10;
            j8 = j25;
        }
    }

    public static long mul33Add(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j7 = ((long) i7) & f154563M;
        long j8 = ((long) iArr[i8]) & f154563M;
        long j9 = (j7 * j8) + (((long) iArr2[i9]) & f154563M);
        iArr3[i10] = (int) j9;
        long j10 = ((long) iArr[i8 + 1]) & f154563M;
        long j11 = (j9 >>> 32) + (j7 * j10) + j8 + (((long) iArr2[i9 + 1]) & f154563M);
        iArr3[i10 + 1] = (int) j11;
        long j12 = j11 >>> 32;
        long j13 = ((long) iArr[i8 + 2]) & f154563M;
        long j14 = j12 + (j7 * j13) + j10 + (((long) iArr2[i9 + 2]) & f154563M);
        iArr3[i10 + 2] = (int) j14;
        long j15 = ((long) iArr[i8 + 3]) & f154563M;
        long j16 = (j14 >>> 32) + (j7 * j15) + j13 + (((long) iArr2[i9 + 3]) & f154563M);
        iArr3[i10 + 3] = (int) j16;
        long j17 = ((long) iArr[i8 + 4]) & f154563M;
        long j18 = (j16 >>> 32) + (j7 * j17) + j15 + (((long) iArr2[i9 + 4]) & f154563M);
        iArr3[i10 + 4] = (int) j18;
        long j19 = ((long) iArr[i8 + 5]) & f154563M;
        long j20 = (j18 >>> 32) + (j7 * j19) + j17 + (((long) iArr2[i9 + 5]) & f154563M);
        iArr3[i10 + 5] = (int) j20;
        long j21 = ((long) iArr[i8 + 6]) & f154563M;
        long j22 = (j20 >>> 32) + (j7 * j21) + j19 + (f154563M & ((long) iArr2[i9 + 6]));
        iArr3[i10 + 6] = (int) j22;
        return (j22 >>> 32) + j21;
    }

    public static int mul33DWordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154563M;
        long j9 = j7 & f154563M;
        long j10 = (j8 * j9) + (((long) iArr[i8]) & f154563M);
        iArr[i8] = (int) j10;
        long j11 = j7 >>> 32;
        long j12 = (j8 * j11) + j9;
        int i9 = i8 + 1;
        long j13 = (j10 >>> 32) + j12 + (((long) iArr[i9]) & f154563M);
        iArr[i9] = (int) j13;
        int i10 = i8 + 2;
        long j14 = (j13 >>> 32) + j11 + (((long) iArr[i10]) & f154563M);
        iArr[i10] = (int) j14;
        long j15 = j14 >>> 32;
        int i11 = i8 + 3;
        long j16 = j15 + (((long) iArr[i11]) & f154563M);
        iArr[i11] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(7, iArr, i8, 4);
    }

    public static int mul33WordAdd(int i7, int i8, int[] iArr, int i9) {
        long j7 = ((long) i7) & f154563M;
        long j8 = ((long) i8) & f154563M;
        long j9 = (j7 * j8) + (((long) iArr[i9]) & f154563M);
        iArr[i9] = (int) j9;
        int i10 = i9 + 1;
        long j10 = (j9 >>> 32) + j8 + (((long) iArr[i10]) & f154563M);
        iArr[i10] = (int) j10;
        long j11 = j10 >>> 32;
        int i11 = i9 + 2;
        long j12 = j11 + (((long) iArr[i11]) & f154563M);
        iArr[i11] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(7, iArr, i9, 3);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = iArr2[0];
        long j8 = f154563M;
        long j9 = j7 & f154563M;
        long j10 = ((long) iArr2[1]) & f154563M;
        long j11 = ((long) iArr2[2]) & f154563M;
        long j12 = ((long) iArr2[3]) & f154563M;
        long j13 = ((long) iArr2[4]) & f154563M;
        long j14 = ((long) iArr2[5]) & f154563M;
        long j15 = ((long) iArr2[6]) & f154563M;
        long j16 = 0;
        int i7 = 0;
        while (i7 < 7) {
            long j17 = j15;
            long j18 = ((long) iArr[i7]) & j8;
            long j19 = j14;
            long j20 = (((long) iArr3[i7]) & j8) + (j18 * j9);
            iArr3[i7] = (int) j20;
            int i8 = i7 + 1;
            long j21 = j10;
            long j22 = (j20 >>> 32) + (j18 * j10) + (((long) iArr3[i8]) & j8);
            iArr3[i8] = (int) j22;
            int i9 = i7 + 2;
            long j23 = (j22 >>> 32) + (j18 * j11) + (((long) iArr3[i9]) & j8);
            iArr3[i9] = (int) j23;
            int i10 = i7 + 3;
            long j24 = (j23 >>> 32) + (j18 * j12) + (((long) iArr3[i10]) & j8);
            iArr3[i10] = (int) j24;
            int i11 = i7 + 4;
            long j25 = (j24 >>> 32) + (j18 * j13) + (((long) iArr3[i11]) & j8);
            iArr3[i11] = (int) j25;
            int i12 = i7 + 5;
            long j26 = (j25 >>> 32) + (j18 * j19) + (((long) iArr3[i12]) & j8);
            iArr3[i12] = (int) j26;
            int i13 = i7 + 6;
            long j27 = (j26 >>> 32) + (j18 * j17) + (((long) iArr3[i13]) & j8);
            iArr3[i13] = (int) j27;
            int i14 = i7 + 7;
            long j28 = (j27 >>> 32) + j16 + (((long) iArr3[i14]) & j8);
            iArr3[i14] = (int) j28;
            j16 = j28 >>> 32;
            i7 = i8;
            j15 = j17;
            j14 = j19;
            j10 = j21;
            j8 = f154563M;
        }
        return (int) j16;
    }

    public static int mulByWord(int i7, int[] iArr) {
        long j7 = ((long) i7) & f154563M;
        long j8 = (((long) iArr[0]) & f154563M) * j7;
        iArr[0] = (int) j8;
        long j9 = (j8 >>> 32) + ((((long) iArr[1]) & f154563M) * j7);
        iArr[1] = (int) j9;
        long j10 = (j9 >>> 32) + ((((long) iArr[2]) & f154563M) * j7);
        iArr[2] = (int) j10;
        long j11 = (j10 >>> 32) + ((((long) iArr[3]) & f154563M) * j7);
        iArr[3] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr[4]) & f154563M) * j7);
        iArr[4] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr[5]) & f154563M) * j7);
        iArr[5] = (int) j13;
        long j14 = (j13 >>> 32) + (j7 * (f154563M & ((long) iArr[6])));
        iArr[6] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int mulByWordAddTo(int i7, int[] iArr, int[] iArr2) {
        long j7 = ((long) i7) & f154563M;
        long j8 = ((((long) iArr2[0]) & f154563M) * j7) + (((long) iArr[0]) & f154563M);
        iArr2[0] = (int) j8;
        long j9 = (j8 >>> 32) + ((((long) iArr2[1]) & f154563M) * j7) + (((long) iArr[1]) & f154563M);
        iArr2[1] = (int) j9;
        long j10 = (j9 >>> 32) + ((((long) iArr2[2]) & f154563M) * j7) + (((long) iArr[2]) & f154563M);
        iArr2[2] = (int) j10;
        long j11 = (j10 >>> 32) + ((((long) iArr2[3]) & f154563M) * j7) + (((long) iArr[3]) & f154563M);
        iArr2[3] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr2[4]) & f154563M) * j7) + (((long) iArr[4]) & f154563M);
        iArr2[4] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr2[5]) & f154563M) * j7) + (((long) iArr[5]) & f154563M);
        iArr2[5] = (int) j13;
        long j14 = (j13 >>> 32) + (j7 * (((long) iArr2[6]) & f154563M)) + (f154563M & ((long) iArr[6]));
        iArr2[6] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int mulWord(int i7, int[] iArr, int[] iArr2, int i8) {
        long j7 = ((long) i7) & f154563M;
        long j8 = 0;
        int i9 = 0;
        do {
            long j9 = j8 + ((((long) iArr[i9]) & f154563M) * j7);
            iArr2[i8 + i9] = (int) j9;
            j8 = j9 >>> 32;
            i9++;
        } while (i9 < 7);
        return (int) j8;
    }

    public static int mulWordAddTo(int i7, int[] iArr, int i8, int[] iArr2, int i9) {
        long j7 = ((long) i7) & f154563M;
        long j8 = ((((long) iArr[i8]) & f154563M) * j7) + (((long) iArr2[i9]) & f154563M);
        iArr2[i9] = (int) j8;
        int i10 = i9 + 1;
        long j9 = (j8 >>> 32) + ((((long) iArr[i8 + 1]) & f154563M) * j7) + (((long) iArr2[i10]) & f154563M);
        iArr2[i10] = (int) j9;
        int i11 = i9 + 2;
        long j10 = (j9 >>> 32) + ((((long) iArr[i8 + 2]) & f154563M) * j7) + (((long) iArr2[i11]) & f154563M);
        iArr2[i11] = (int) j10;
        int i12 = i9 + 3;
        long j11 = (j10 >>> 32) + ((((long) iArr[i8 + 3]) & f154563M) * j7) + (((long) iArr2[i12]) & f154563M);
        iArr2[i12] = (int) j11;
        int i13 = i9 + 4;
        long j12 = (j11 >>> 32) + ((((long) iArr[i8 + 4]) & f154563M) * j7) + (((long) iArr2[i13]) & f154563M);
        iArr2[i13] = (int) j12;
        int i14 = i9 + 5;
        long j13 = (j12 >>> 32) + ((((long) iArr[i8 + 5]) & f154563M) * j7) + (((long) iArr2[i14]) & f154563M);
        iArr2[i14] = (int) j13;
        int i15 = i9 + 6;
        long j14 = (j13 >>> 32) + (j7 * (((long) iArr[i8 + 6]) & f154563M)) + (((long) iArr2[i15]) & f154563M);
        iArr2[i15] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int mulWordDwordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154563M;
        long j9 = ((j7 & f154563M) * j8) + (((long) iArr[i8]) & f154563M);
        iArr[i8] = (int) j9;
        long j10 = j8 * (j7 >>> 32);
        int i9 = i8 + 1;
        long j11 = (j9 >>> 32) + j10 + (((long) iArr[i9]) & f154563M);
        iArr[i9] = (int) j11;
        int i10 = i8 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10]) & f154563M);
        iArr[i10] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(7, iArr, i8, 3);
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[0]) & f154563M;
        int i7 = 14;
        int i8 = 6;
        int i9 = 0;
        while (true) {
            int i10 = i8 - 1;
            long j8 = ((long) iArr[i8]) & f154563M;
            long j9 = j8 * j8;
            iArr2[i7 - 1] = (i9 << 31) | ((int) (j9 >>> 33));
            i7 -= 2;
            iArr2[i7] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i10 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154563M);
                iArr2[0] = (int) j10;
                long j12 = ((long) iArr[1]) & f154563M;
                long j13 = ((long) iArr2[2]) & f154563M;
                long j14 = j11 + (j12 * j7);
                int i11 = (int) j14;
                iArr2[1] = (i11 << 1) | (((int) (j10 >>> 32)) & 1);
                int i12 = i11 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[2]) & f154563M;
                long j17 = ((long) iArr2[3]) & f154563M;
                long j18 = ((long) iArr2[4]) & f154563M;
                long j19 = j15 + (j16 * j7);
                int i13 = (int) j19;
                iArr2[2] = (i13 << 1) | i12;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j18 + (j20 >>> 32);
                long j22 = j20 & f154563M;
                long j23 = ((long) iArr[3]) & f154563M;
                long j24 = ((long) iArr2[5]) & f154563M;
                long j25 = ((long) iArr2[6]) & f154563M;
                long j26 = j22 + (j23 * j7);
                int i14 = (int) j26;
                iArr2[3] = (i14 << 1) | (i13 >>> 31);
                int i15 = i14 >>> 31;
                long j27 = j21 + (j26 >>> 32) + (j23 * j12);
                long j28 = j24 + (j27 >>> 32) + (j23 * j16);
                long j29 = j27 & f154563M;
                long j30 = j25 + (j28 >>> 32);
                long j31 = j28 & f154563M;
                long j32 = ((long) iArr[4]) & f154563M;
                long j33 = ((long) iArr2[7]) & f154563M;
                long j34 = ((long) iArr2[8]) & f154563M;
                long j35 = j29 + (j32 * j7);
                int i16 = (int) j35;
                iArr2[4] = (i16 << 1) | i15;
                int i17 = i16 >>> 31;
                long j36 = j31 + (j35 >>> 32) + (j32 * j12);
                long j37 = j30 + (j36 >>> 32) + (j32 * j16);
                long j38 = j36 & f154563M;
                long j39 = j33 + (j37 >>> 32) + (j32 * j23);
                long j40 = j37 & f154563M;
                long j41 = j34 + (j39 >>> 32);
                long j42 = j39 & f154563M;
                long j43 = ((long) iArr[5]) & f154563M;
                long j44 = ((long) iArr2[9]) & f154563M;
                long j45 = ((long) iArr2[10]) & f154563M;
                long j46 = j38 + (j43 * j7);
                int i18 = (int) j46;
                iArr2[5] = (i18 << 1) | i17;
                int i19 = i18 >>> 31;
                long j47 = j40 + (j46 >>> 32) + (j43 * j12);
                long j48 = j42 + (j47 >>> 32) + (j43 * j16);
                long j49 = j47 & f154563M;
                long j50 = j41 + (j48 >>> 32) + (j43 * j23);
                long j51 = j48 & f154563M;
                long j52 = j44 + (j50 >>> 32) + (j43 * j32);
                long j53 = j50 & f154563M;
                long j54 = j45 + (j52 >>> 32);
                long j55 = j52 & f154563M;
                long j56 = ((long) iArr[6]) & f154563M;
                long j57 = ((long) iArr2[11]) & f154563M;
                long j58 = f154563M & ((long) iArr2[12]);
                long j59 = j49 + (j56 * j7);
                int i20 = (int) j59;
                iArr2[6] = (i20 << 1) | i19;
                long j60 = j51 + (j59 >>> 32) + (j56 * j12);
                long j61 = j53 + (j60 >>> 32) + (j16 * j56);
                long j62 = j55 + (j61 >>> 32) + (j56 * j23);
                long j63 = j54 + (j62 >>> 32) + (j56 * j32);
                long j64 = j57 + (j63 >>> 32) + (j56 * j43);
                long j65 = j58 + (j64 >>> 32);
                int i21 = (int) j60;
                iArr2[7] = (i21 << 1) | (i20 >>> 31);
                int i22 = (int) j61;
                iArr2[8] = (i22 << 1) | (i21 >>> 31);
                int i23 = (int) j62;
                iArr2[9] = (i23 << 1) | (i22 >>> 31);
                int i24 = i23 >>> 31;
                int i25 = (int) j63;
                iArr2[10] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) j64;
                iArr2[11] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) j65;
                iArr2[12] = i28 | (i29 << 1);
                iArr2[13] = (i29 >>> 31) | ((iArr2[13] + ((int) (j65 >> 32))) << 1);
                return;
            }
            i8 = i10;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154563M) - (((long) iArr2[0]) & f154563M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[1]) & f154563M) - (((long) iArr2[1]) & f154563M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[2]) & f154563M) - (((long) iArr2[2]) & f154563M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[3]) & f154563M) - (((long) iArr2[3]) & f154563M));
        iArr3[3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[4]) & f154563M) - (((long) iArr2[4]) & f154563M));
        iArr3[4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[5]) & f154563M) - (((long) iArr2[5]) & f154563M));
        iArr3[5] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[6]) & f154563M) - (((long) iArr2[6]) & f154563M));
        iArr3[6] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((((long) iArr3[0]) & f154563M) - (((long) iArr[0]) & f154563M)) - (((long) iArr2[0]) & f154563M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + (((((long) iArr3[1]) & f154563M) - (((long) iArr[1]) & f154563M)) - (((long) iArr2[1]) & f154563M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + (((((long) iArr3[2]) & f154563M) - (((long) iArr[2]) & f154563M)) - (((long) iArr2[2]) & f154563M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + (((((long) iArr3[3]) & f154563M) - (((long) iArr[3]) & f154563M)) - (((long) iArr2[3]) & f154563M));
        iArr3[3] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[4]) & f154563M) - (((long) iArr[4]) & f154563M)) - (((long) iArr2[4]) & f154563M));
        iArr3[4] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[5]) & f154563M) - (((long) iArr[5]) & f154563M)) - (((long) iArr2[5]) & f154563M));
        iArr3[5] = (int) j12;
        long j13 = (j12 >> 32) + (((((long) iArr3[6]) & f154563M) - (((long) iArr[6]) & f154563M)) - (((long) iArr2[6]) & f154563M));
        iArr3[6] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr2[0]) & f154563M) - (((long) iArr[0]) & f154563M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr2[1]) & f154563M) - (((long) iArr[1]) & f154563M));
        iArr2[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr2[2]) & f154563M) - (((long) iArr[2]) & f154563M));
        iArr2[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr2[3]) & f154563M) - (((long) iArr[3]) & f154563M));
        iArr2[3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[4]) & f154563M) - (((long) iArr[4]) & f154563M));
        iArr2[4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[5]) & f154563M) - (((long) iArr[5]) & f154563M));
        iArr2[5] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[6]) & f154563M) - (f154563M & ((long) iArr[6])));
        iArr2[6] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i7 = 0; i7 < 7; i7++) {
            int i8 = iArr[i7];
            if (i8 != 0) {
                Pack.intToBigEndian(i8, bArr, (6 - i7) << 2);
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
        iArr[6] = 0;
    }

    public static boolean gte(int[] iArr, int i7, int[] iArr2, int i8) {
        for (int i9 = 6; i9 >= 0; i9--) {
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

    public static int add(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = (((long) iArr[i7]) & f154563M) + (((long) iArr2[i8]) & f154563M);
        iArr3[i9] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154563M) + (((long) iArr2[i8 + 1]) & f154563M);
        iArr3[i9 + 1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154563M) + (((long) iArr2[i8 + 2]) & f154563M);
        iArr3[i9 + 2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154563M) + (((long) iArr2[i8 + 3]) & f154563M);
        iArr3[i9 + 3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[i7 + 4]) & f154563M) + (((long) iArr2[i8 + 4]) & f154563M);
        iArr3[i9 + 4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[i7 + 5]) & f154563M) + (((long) iArr2[i8 + 5]) & f154563M);
        iArr3[i9 + 5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[i7 + 6]) & f154563M) + (((long) iArr2[i8 + 6]) & f154563M);
        iArr3[i9 + 6] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addBothTo(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = (((long) iArr[i7]) & f154563M) + (((long) iArr2[i8]) & f154563M) + (((long) iArr3[i9]) & f154563M);
        iArr3[i9] = (int) j7;
        int i10 = i9 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154563M) + (((long) iArr2[i8 + 1]) & f154563M) + (((long) iArr3[i10]) & f154563M);
        iArr3[i10] = (int) j8;
        int i11 = i9 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154563M) + (((long) iArr2[i8 + 2]) & f154563M) + (((long) iArr3[i11]) & f154563M);
        iArr3[i11] = (int) j9;
        int i12 = i9 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154563M) + (((long) iArr2[i8 + 3]) & f154563M) + (((long) iArr3[i12]) & f154563M);
        iArr3[i12] = (int) j10;
        int i13 = i9 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i7 + 4]) & f154563M) + (((long) iArr2[i8 + 4]) & f154563M) + (((long) iArr3[i13]) & f154563M);
        iArr3[i13] = (int) j11;
        int i14 = i9 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i7 + 5]) & f154563M) + (((long) iArr2[i8 + 5]) & f154563M) + (((long) iArr3[i14]) & f154563M);
        iArr3[i14] = (int) j12;
        int i15 = i9 + 6;
        long j13 = (j12 >>> 32) + (((long) iArr[i7 + 6]) & f154563M) + (((long) iArr2[i8 + 6]) & f154563M) + (((long) iArr3[i15]) & f154563M);
        iArr3[i15] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int addTo(int[] iArr, int i7, int[] iArr2, int i8, int i9) {
        long j7 = (((long) i9) & f154563M) + (((long) iArr[i7]) & f154563M) + (((long) iArr2[i8]) & f154563M);
        iArr2[i8] = (int) j7;
        int i10 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154563M) + (((long) iArr2[i10]) & f154563M);
        iArr2[i10] = (int) j8;
        int i11 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154563M) + (((long) iArr2[i11]) & f154563M);
        iArr2[i11] = (int) j9;
        int i12 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154563M) + (((long) iArr2[i12]) & f154563M);
        iArr2[i12] = (int) j10;
        int i13 = i8 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i7 + 4]) & f154563M) + (((long) iArr2[i13]) & f154563M);
        iArr2[i13] = (int) j11;
        int i14 = i8 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i7 + 5]) & f154563M) + (((long) iArr2[i14]) & f154563M);
        iArr2[i14] = (int) j12;
        int i15 = i8 + 6;
        long j13 = (j12 >>> 32) + (((long) iArr[i7 + 6]) & f154563M) + (f154563M & ((long) iArr2[i15]));
        iArr2[i15] = (int) j13;
        return (int) (j13 >>> 32);
    }

    public static int sub(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = (((long) iArr[i7]) & f154563M) - (((long) iArr2[i8]) & f154563M);
        iArr3[i9] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[i7 + 1]) & f154563M) - (((long) iArr2[i8 + 1]) & f154563M));
        iArr3[i9 + 1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[i7 + 2]) & f154563M) - (((long) iArr2[i8 + 2]) & f154563M));
        iArr3[i9 + 2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[i7 + 3]) & f154563M) - (((long) iArr2[i8 + 3]) & f154563M));
        iArr3[i9 + 3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i7 + 4]) & f154563M) - (((long) iArr2[i8 + 4]) & f154563M));
        iArr3[i9 + 4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i7 + 5]) & f154563M) - (((long) iArr2[i8 + 5]) & f154563M));
        iArr3[i9 + 5] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i7 + 6]) & f154563M) - (((long) iArr2[i8 + 6]) & f154563M));
        iArr3[i9 + 6] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int subFrom(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr2[i8]) & f154563M) - (((long) iArr[i7]) & f154563M);
        iArr2[i8] = (int) j7;
        int i9 = i8 + 1;
        long j8 = (j7 >> 32) + ((((long) iArr2[i9]) & f154563M) - (((long) iArr[i7 + 1]) & f154563M));
        iArr2[i9] = (int) j8;
        int i10 = i8 + 2;
        long j9 = (j8 >> 32) + ((((long) iArr2[i10]) & f154563M) - (((long) iArr[i7 + 2]) & f154563M));
        iArr2[i10] = (int) j9;
        int i11 = i8 + 3;
        long j10 = (j9 >> 32) + ((((long) iArr2[i11]) & f154563M) - (((long) iArr[i7 + 3]) & f154563M));
        iArr2[i11] = (int) j10;
        int i12 = i8 + 4;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & f154563M) - (((long) iArr[i7 + 4]) & f154563M));
        iArr2[i12] = (int) j11;
        int i13 = i8 + 5;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & f154563M) - (((long) iArr[i7 + 5]) & f154563M));
        iArr2[i13] = (int) j12;
        int i14 = i8 + 6;
        long j13 = (j12 >> 32) + ((((long) iArr2[i14]) & f154563M) - (((long) iArr[i7 + 6]) & f154563M));
        iArr2[i14] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static int mulAddTo(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = ((long) iArr2[i8]) & f154563M;
        long j8 = ((long) iArr2[i8 + 1]) & f154563M;
        long j9 = ((long) iArr2[i8 + 2]) & f154563M;
        long j10 = ((long) iArr2[i8 + 3]) & f154563M;
        long j11 = ((long) iArr2[i8 + 4]) & f154563M;
        long j12 = ((long) iArr2[i8 + 5]) & f154563M;
        long j13 = ((long) iArr2[i8 + 6]) & f154563M;
        long j14 = 0;
        int i10 = 0;
        int i11 = i9;
        while (i10 < 7) {
            int i12 = i10;
            long j15 = ((long) iArr[i7 + i10]) & f154563M;
            long j16 = j7;
            long j17 = (j15 * j7) + (((long) iArr3[i11]) & f154563M);
            long j18 = j13;
            iArr3[i11] = (int) j17;
            int i13 = i11 + 1;
            long j19 = (j17 >>> 32) + (j15 * j8) + (((long) iArr3[i13]) & f154563M);
            iArr3[i13] = (int) j19;
            int i14 = i11 + 2;
            long j20 = (j19 >>> 32) + (j15 * j9) + (((long) iArr3[i14]) & f154563M);
            iArr3[i14] = (int) j20;
            int i15 = i11 + 3;
            long j21 = (j20 >>> 32) + (j15 * j10) + (((long) iArr3[i15]) & f154563M);
            iArr3[i15] = (int) j21;
            int i16 = i11 + 4;
            long j22 = (j21 >>> 32) + (j15 * j11) + (((long) iArr3[i16]) & f154563M);
            iArr3[i16] = (int) j22;
            int i17 = i11 + 5;
            long j23 = (j22 >>> 32) + (j15 * j12) + (((long) iArr3[i17]) & f154563M);
            iArr3[i17] = (int) j23;
            int i18 = i11 + 6;
            long j24 = (j23 >>> 32) + (j15 * j18) + (((long) iArr3[i18]) & f154563M);
            iArr3[i18] = (int) j24;
            int i19 = i11 + 7;
            long j25 = (j24 >>> 32) + j14 + (((long) iArr3[i19]) & f154563M);
            iArr3[i19] = (int) j25;
            j14 = j25 >>> 32;
            i10 = i12 + 1;
            i11 = i13;
            j13 = j18;
            j7 = j16;
            j9 = j9;
            j8 = j8;
        }
        return (int) j14;
    }

    public static void mul(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = ((long) iArr2[i8]) & f154563M;
        long j8 = ((long) iArr2[i8 + 1]) & f154563M;
        long j9 = ((long) iArr2[i8 + 2]) & f154563M;
        long j10 = ((long) iArr2[i8 + 3]) & f154563M;
        long j11 = ((long) iArr2[i8 + 4]) & f154563M;
        long j12 = ((long) iArr2[i8 + 5]) & f154563M;
        long j13 = ((long) iArr2[i8 + 6]) & f154563M;
        long j14 = ((long) iArr[i7]) & f154563M;
        long j15 = j14 * j7;
        iArr3[i9] = (int) j15;
        long j16 = (j15 >>> 32) + (j14 * j8);
        iArr3[i9 + 1] = (int) j16;
        long j17 = (j16 >>> 32) + (j14 * j9);
        iArr3[i9 + 2] = (int) j17;
        long j18 = (j17 >>> 32) + (j14 * j10);
        iArr3[i9 + 3] = (int) j18;
        long j19 = (j18 >>> 32) + (j14 * j11);
        iArr3[i9 + 4] = (int) j19;
        long j20 = (j19 >>> 32) + (j14 * j12);
        iArr3[i9 + 5] = (int) j20;
        long j21 = j13;
        long j22 = (j20 >>> 32) + (j14 * j21);
        iArr3[i9 + 6] = (int) j22;
        iArr3[i9 + 7] = (int) (j22 >>> 32);
        int i10 = i9;
        int i11 = 1;
        while (i11 < 7) {
            int i12 = i10 + 1;
            long j23 = ((long) iArr[i7 + i11]) & f154563M;
            long j24 = j21;
            int i13 = i11;
            long j25 = (j23 * j7) + (((long) iArr3[i12]) & f154563M);
            iArr3[i12] = (int) j25;
            int i14 = i10 + 2;
            long j26 = (j25 >>> 32) + (j23 * j8) + (((long) iArr3[i14]) & f154563M);
            iArr3[i14] = (int) j26;
            int i15 = i10 + 3;
            long j27 = j9;
            long j28 = (j26 >>> 32) + (j23 * j9) + (((long) iArr3[i15]) & f154563M);
            iArr3[i15] = (int) j28;
            int i16 = i10 + 4;
            int i17 = i10;
            long j29 = (j28 >>> 32) + (j23 * j10) + (((long) iArr3[i16]) & f154563M);
            iArr3[i16] = (int) j29;
            int i18 = i17 + 5;
            long j30 = (j29 >>> 32) + (j23 * j11) + (((long) iArr3[i18]) & f154563M);
            iArr3[i18] = (int) j30;
            int i19 = i17 + 6;
            long j31 = (j30 >>> 32) + (j23 * j12) + (((long) iArr3[i19]) & f154563M);
            iArr3[i19] = (int) j31;
            int i20 = i17 + 7;
            long j32 = (j31 >>> 32) + (j23 * j24) + (((long) iArr3[i20]) & f154563M);
            iArr3[i20] = (int) j32;
            iArr3[i17 + 8] = (int) (j32 >>> 32);
            i11 = i13 + 1;
            i10 = i12;
            j21 = j24;
            j9 = j27;
        }
    }

    public static void square(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = ((long) iArr[i7]) & f154563M;
        int i9 = 0;
        int i10 = 14;
        int i11 = 6;
        while (true) {
            int i12 = i11 - 1;
            long j8 = ((long) iArr[i7 + i11]) & f154563M;
            long j9 = j8 * j8;
            iArr2[i8 + (i10 - 1)] = (i9 << 31) | ((int) (j9 >>> 33));
            i10 -= 2;
            iArr2[i8 + i10] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i12 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154563M);
                iArr2[i8] = (int) j10;
                int i13 = ((int) (j10 >>> 32)) & 1;
                long j12 = ((long) iArr[i7 + 1]) & f154563M;
                int i14 = i8 + 2;
                long j13 = ((long) iArr2[i14]) & f154563M;
                long j14 = j11 + (j12 * j7);
                int i15 = (int) j14;
                iArr2[i8 + 1] = (i15 << 1) | i13;
                int i16 = i15 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[i7 + 2]) & f154563M;
                int i17 = i8 + 3;
                long j17 = ((long) iArr2[i17]) & f154563M;
                int i18 = i8 + 4;
                long j18 = ((long) iArr2[i18]) & f154563M;
                long j19 = j15 + (j16 * j7);
                int i19 = (int) j19;
                iArr2[i14] = (i19 << 1) | i16;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j20 & f154563M;
                long j22 = ((long) iArr[i7 + 3]) & f154563M;
                int i20 = i8 + 5;
                long j23 = ((long) iArr2[i20]) & f154563M;
                int i21 = i8 + 6;
                long j24 = ((long) iArr2[i21]) & f154563M;
                long j25 = j21 + (j22 * j7);
                int i22 = (int) j25;
                iArr2[i17] = (i22 << 1) | (i19 >>> 31);
                long j26 = j18 + (j20 >>> 32) + (j25 >>> 32) + (j22 * j12);
                long j27 = j23 + (j26 >>> 32) + (j22 * j16);
                long j28 = j26 & f154563M;
                long j29 = j24 + (j27 >>> 32);
                long j30 = j27 & f154563M;
                long j31 = ((long) iArr[i7 + 4]) & f154563M;
                int i23 = i8 + 7;
                long j32 = ((long) iArr2[i23]) & f154563M;
                int i24 = i8 + 8;
                long j33 = ((long) iArr2[i24]) & f154563M;
                long j34 = j28 + (j31 * j7);
                int i25 = (int) j34;
                iArr2[i18] = (i25 << 1) | (i22 >>> 31);
                int i26 = i25 >>> 31;
                long j35 = j30 + (j34 >>> 32) + (j31 * j12);
                long j36 = j29 + (j35 >>> 32) + (j31 * j16);
                long j37 = j35 & f154563M;
                long j38 = j32 + (j36 >>> 32) + (j31 * j22);
                long j39 = j36 & f154563M;
                long j40 = j33 + (j38 >>> 32);
                long j41 = j38 & f154563M;
                long j42 = ((long) iArr[i7 + 5]) & f154563M;
                int i27 = i8 + 9;
                long j43 = ((long) iArr2[i27]) & f154563M;
                int i28 = i8 + 10;
                long j44 = ((long) iArr2[i28]) & f154563M;
                long j45 = j37 + (j42 * j7);
                int i29 = (int) j45;
                iArr2[i20] = i26 | (i29 << 1);
                int i30 = i29 >>> 31;
                long j46 = j39 + (j45 >>> 32) + (j42 * j12);
                long j47 = j41 + (j46 >>> 32) + (j42 * j16);
                long j48 = j46 & f154563M;
                long j49 = j40 + (j47 >>> 32) + (j42 * j22);
                long j50 = j47 & f154563M;
                long j51 = j43 + (j49 >>> 32) + (j42 * j31);
                long j52 = j49 & f154563M;
                long j53 = j44 + (j51 >>> 32);
                long j54 = j51 & f154563M;
                long j55 = ((long) iArr[i7 + 6]) & f154563M;
                int i31 = i8 + 11;
                long j56 = ((long) iArr2[i31]) & f154563M;
                int i32 = i8 + 12;
                long j57 = f154563M & ((long) iArr2[i32]);
                long j58 = j48 + (j7 * j55);
                int i33 = (int) j58;
                iArr2[i21] = (i33 << 1) | i30;
                long j59 = j50 + (j58 >>> 32) + (j12 * j55);
                long j60 = j52 + (j59 >>> 32) + (j55 * j16);
                long j61 = j54 + (j60 >>> 32) + (j55 * j22);
                long j62 = j53 + (j61 >>> 32) + (j55 * j31);
                long j63 = j56 + (j62 >>> 32) + (j55 * j42);
                long j64 = j57 + (j63 >>> 32);
                int i34 = (int) j59;
                iArr2[i23] = (i33 >>> 31) | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) j60;
                iArr2[i24] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) j61;
                iArr2[i27] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = (int) j62;
                iArr2[i28] = i39 | (i40 << 1);
                int i41 = i40 >>> 31;
                int i42 = (int) j63;
                iArr2[i31] = i41 | (i42 << 1);
                int i43 = i42 >>> 31;
                int i44 = (int) j64;
                iArr2[i32] = i43 | (i44 << 1);
                int i45 = i44 >>> 31;
                int i46 = i8 + 13;
                iArr2[i46] = i45 | ((iArr2[i46] + ((int) (j64 >> 32))) << 1);
                return;
            }
            i11 = i12;
        }
    }
}
