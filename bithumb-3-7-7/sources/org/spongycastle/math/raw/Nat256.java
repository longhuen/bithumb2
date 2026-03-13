package org.spongycastle.math.raw;

import java.math.BigInteger;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Nat256 {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154564M = 4294967295L;

    public static int add(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154564M) + (((long) iArr2[0]) & f154564M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154564M) + (((long) iArr2[1]) & f154564M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154564M) + (((long) iArr2[2]) & f154564M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154564M) + (((long) iArr2[3]) & f154564M);
        iArr3[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154564M) + (((long) iArr2[4]) & f154564M);
        iArr3[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154564M) + (((long) iArr2[5]) & f154564M);
        iArr3[5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[6]) & f154564M) + (((long) iArr2[6]) & f154564M);
        iArr3[6] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[7]) & f154564M) + (((long) iArr2[7]) & f154564M);
        iArr3[7] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addBothTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154564M) + (((long) iArr2[0]) & f154564M) + (((long) iArr3[0]) & f154564M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154564M) + (((long) iArr2[1]) & f154564M) + (((long) iArr3[1]) & f154564M);
        iArr3[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154564M) + (((long) iArr2[2]) & f154564M) + (((long) iArr3[2]) & f154564M);
        iArr3[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154564M) + (((long) iArr2[3]) & f154564M) + (((long) iArr3[3]) & f154564M);
        iArr3[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154564M) + (((long) iArr2[4]) & f154564M) + (((long) iArr3[4]) & f154564M);
        iArr3[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154564M) + (((long) iArr2[5]) & f154564M) + (((long) iArr3[5]) & f154564M);
        iArr3[5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[6]) & f154564M) + (((long) iArr2[6]) & f154564M) + (((long) iArr3[6]) & f154564M);
        iArr3[6] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[7]) & f154564M) + (((long) iArr2[7]) & f154564M) + (((long) iArr3[7]) & f154564M);
        iArr3[7] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addTo(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr[0]) & f154564M) + (((long) iArr2[0]) & f154564M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[1]) & f154564M) + (((long) iArr2[1]) & f154564M);
        iArr2[1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[2]) & f154564M) + (((long) iArr2[2]) & f154564M);
        iArr2[2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[3]) & f154564M) + (((long) iArr2[3]) & f154564M);
        iArr2[3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[4]) & f154564M) + (((long) iArr2[4]) & f154564M);
        iArr2[4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[5]) & f154564M) + (((long) iArr2[5]) & f154564M);
        iArr2[5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[6]) & f154564M) + (((long) iArr2[6]) & f154564M);
        iArr2[6] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[7]) & f154564M) + (f154564M & ((long) iArr2[7]));
        iArr2[7] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addToEachOther(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr[i7]) & f154564M) + (((long) iArr2[i8]) & f154564M);
        int i9 = (int) j7;
        iArr[i7] = i9;
        iArr2[i8] = i9;
        int i10 = i7 + 1;
        int i11 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i10]) & f154564M) + (((long) iArr2[i11]) & f154564M);
        int i12 = (int) j8;
        iArr[i10] = i12;
        iArr2[i11] = i12;
        int i13 = i7 + 2;
        int i14 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i13]) & f154564M) + (((long) iArr2[i14]) & f154564M);
        int i15 = (int) j9;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i7 + 3;
        int i17 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i16]) & f154564M) + (((long) iArr2[i17]) & f154564M);
        int i18 = (int) j10;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i7 + 4;
        int i20 = i8 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i19]) & f154564M) + (((long) iArr2[i20]) & f154564M);
        int i21 = (int) j11;
        iArr[i19] = i21;
        iArr2[i20] = i21;
        int i22 = i7 + 5;
        int i23 = i8 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i22]) & f154564M) + (((long) iArr2[i23]) & f154564M);
        int i24 = (int) j12;
        iArr[i22] = i24;
        iArr2[i23] = i24;
        int i25 = i7 + 6;
        int i26 = i8 + 6;
        long j13 = (j12 >>> 32) + (((long) iArr[i25]) & f154564M) + (((long) iArr2[i26]) & f154564M);
        int i27 = (int) j13;
        iArr[i25] = i27;
        iArr2[i26] = i27;
        int i28 = i7 + 7;
        int i29 = i8 + 7;
        long j14 = (j13 >>> 32) + (((long) iArr[i28]) & f154564M) + (f154564M & ((long) iArr2[i29]));
        int i30 = (int) j14;
        iArr[i28] = i30;
        iArr2[i29] = i30;
        return (int) (j14 >>> 32);
    }

    public static void copy(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
        iArr2[7] = iArr[7];
    }

    public static void copy64(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static int[] create() {
        return new int[8];
    }

    public static long[] create64() {
        return new long[4];
    }

    public static int[] createExt() {
        return new int[16];
    }

    public static long[] createExt64() {
        return new long[8];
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
        for (int i7 = 7; i7 >= 0; i7--) {
            if (iArr[i7] != iArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static boolean eq64(long[] jArr, long[] jArr2) {
        for (int i7 = 3; i7 >= 0; i7--) {
            if (jArr[i7] != jArr2[i7]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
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
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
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
            if ((i7 & 255) != i7) {
                return 0;
            }
            i8 = iArr[i7 >>> 5] >>> (i7 & 31);
        }
        return i8 & 1;
    }

    public static boolean gte(int[] iArr, int[] iArr2) {
        for (int i7 = 7; i7 >= 0; i7--) {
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
        for (int i7 = 1; i7 < 8; i7++) {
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
        for (int i7 = 1; i7 < 4; i7++) {
            if (jArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int[] iArr) {
        for (int i7 = 0; i7 < 8; i7++) {
            if (iArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero64(long[] jArr) {
        for (int i7 = 0; i7 < 4; i7++) {
            if (jArr[i7] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((long) iArr2[0]) & f154564M;
        long j8 = ((long) iArr2[1]) & f154564M;
        long j9 = ((long) iArr2[2]) & f154564M;
        long j10 = ((long) iArr2[3]) & f154564M;
        long j11 = ((long) iArr2[4]) & f154564M;
        long j12 = ((long) iArr2[5]) & f154564M;
        long j13 = ((long) iArr2[6]) & f154564M;
        long j14 = ((long) iArr2[7]) & f154564M;
        long j15 = ((long) iArr[0]) & f154564M;
        long j16 = j15 * j7;
        iArr3[0] = (int) j16;
        char c7 = ' ';
        long j17 = (j16 >>> 32) + (j15 * j8);
        iArr3[1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j9);
        iArr3[2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j10);
        iArr3[3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j11);
        iArr3[4] = (int) j20;
        long j21 = (j20 >>> 32) + (j15 * j12);
        iArr3[5] = (int) j21;
        long j22 = (j21 >>> 32) + (j15 * j13);
        iArr3[6] = (int) j22;
        long j23 = (j22 >>> 32) + (j15 * j14);
        iArr3[7] = (int) j23;
        int i7 = (int) (j23 >>> 32);
        iArr3[8] = i7;
        int i8 = 1;
        for (int i9 = 8; i8 < i9; i9 = 8) {
            long j24 = ((long) iArr[i8]) & f154564M;
            long j25 = (j24 * j7) + (((long) iArr3[i8]) & f154564M);
            long j26 = j7;
            iArr3[i8] = (int) j25;
            int i10 = i8 + 1;
            long j27 = j8;
            long j28 = (j25 >>> c7) + (j24 * j8) + (((long) iArr3[i10]) & f154564M);
            iArr3[i10] = (int) j28;
            int i11 = i8 + 2;
            long j29 = (j28 >>> 32) + (j24 * j9) + (((long) iArr3[i11]) & f154564M);
            iArr3[i11] = (int) j29;
            int i12 = i8 + 3;
            long j30 = (j29 >>> 32) + (j24 * j10) + (((long) iArr3[i12]) & f154564M);
            iArr3[i12] = (int) j30;
            int i13 = i8 + 4;
            long j31 = (j30 >>> 32) + (j24 * j11) + (((long) iArr3[i13]) & f154564M);
            iArr3[i13] = (int) j31;
            int i14 = i8 + 5;
            long j32 = (j31 >>> 32) + (j24 * j12) + (((long) iArr3[i14]) & f154564M);
            iArr3[i14] = (int) j32;
            int i15 = i8 + 6;
            long j33 = (j32 >>> 32) + (j24 * j13) + (((long) iArr3[i15]) & f154564M);
            iArr3[i15] = (int) j33;
            c7 = ' ';
            int i16 = i8 + 7;
            long j34 = (j33 >>> 32) + (j24 * j14) + (((long) iArr3[i16]) & f154564M);
            iArr3[i16] = (int) j34;
            iArr3[i8 + 8] = (int) (j34 >>> 32);
            j7 = j26;
            i8 = i10;
            j8 = j27;
        }
    }

    public static long mul33Add(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j7 = ((long) i7) & f154564M;
        long j8 = ((long) iArr[i8]) & f154564M;
        long j9 = (j7 * j8) + (((long) iArr2[i9]) & f154564M);
        iArr3[i10] = (int) j9;
        long j10 = ((long) iArr[i8 + 1]) & f154564M;
        long j11 = (j9 >>> 32) + (j7 * j10) + j8 + (((long) iArr2[i9 + 1]) & f154564M);
        iArr3[i10 + 1] = (int) j11;
        long j12 = j11 >>> 32;
        long j13 = ((long) iArr[i8 + 2]) & f154564M;
        long j14 = j12 + (j7 * j13) + j10 + (((long) iArr2[i9 + 2]) & f154564M);
        iArr3[i10 + 2] = (int) j14;
        long j15 = ((long) iArr[i8 + 3]) & f154564M;
        long j16 = (j14 >>> 32) + (j7 * j15) + j13 + (((long) iArr2[i9 + 3]) & f154564M);
        iArr3[i10 + 3] = (int) j16;
        long j17 = ((long) iArr[i8 + 4]) & f154564M;
        long j18 = (j16 >>> 32) + (j7 * j17) + j15 + (((long) iArr2[i9 + 4]) & f154564M);
        iArr3[i10 + 4] = (int) j18;
        long j19 = ((long) iArr[i8 + 5]) & f154564M;
        long j20 = (j18 >>> 32) + (j7 * j19) + j17 + (((long) iArr2[i9 + 5]) & f154564M);
        iArr3[i10 + 5] = (int) j20;
        long j21 = ((long) iArr[i8 + 6]) & f154564M;
        long j22 = (j20 >>> 32) + (j7 * j21) + j19 + (((long) iArr2[i9 + 6]) & f154564M);
        iArr3[i10 + 6] = (int) j22;
        long j23 = ((long) iArr[i8 + 7]) & f154564M;
        long j24 = (j22 >>> 32) + (j7 * j23) + j21 + (f154564M & ((long) iArr2[i9 + 7]));
        iArr3[i10 + 7] = (int) j24;
        return (j24 >>> 32) + j23;
    }

    public static int mul33DWordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154564M;
        long j9 = j7 & f154564M;
        long j10 = (j8 * j9) + (((long) iArr[i8]) & f154564M);
        iArr[i8] = (int) j10;
        long j11 = j7 >>> 32;
        long j12 = (j8 * j11) + j9;
        int i9 = i8 + 1;
        long j13 = (j10 >>> 32) + j12 + (((long) iArr[i9]) & f154564M);
        iArr[i9] = (int) j13;
        int i10 = i8 + 2;
        long j14 = (j13 >>> 32) + j11 + (((long) iArr[i10]) & f154564M);
        iArr[i10] = (int) j14;
        long j15 = j14 >>> 32;
        int i11 = i8 + 3;
        long j16 = j15 + (((long) iArr[i11]) & f154564M);
        iArr[i11] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i8, 4);
    }

    public static int mul33WordAdd(int i7, int i8, int[] iArr, int i9) {
        long j7 = ((long) i7) & f154564M;
        long j8 = ((long) i8) & f154564M;
        long j9 = (j7 * j8) + (((long) iArr[i9]) & f154564M);
        iArr[i9] = (int) j9;
        int i10 = i9 + 1;
        long j10 = (j9 >>> 32) + j8 + (((long) iArr[i10]) & f154564M);
        iArr[i10] = (int) j10;
        long j11 = j10 >>> 32;
        int i11 = i9 + 2;
        long j12 = j11 + (((long) iArr[i11]) & f154564M);
        iArr[i11] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i9, 3);
    }

    public static int mulAddTo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = iArr2[0];
        long j8 = f154564M;
        long j9 = j7 & f154564M;
        long j10 = ((long) iArr2[1]) & f154564M;
        long j11 = ((long) iArr2[2]) & f154564M;
        long j12 = ((long) iArr2[3]) & f154564M;
        long j13 = ((long) iArr2[4]) & f154564M;
        long j14 = ((long) iArr2[5]) & f154564M;
        long j15 = ((long) iArr2[6]) & f154564M;
        long j16 = ((long) iArr2[7]) & f154564M;
        long j17 = 0;
        int i7 = 0;
        while (i7 < 8) {
            long j18 = j16;
            long j19 = ((long) iArr[i7]) & j8;
            long j20 = j14;
            long j21 = (((long) iArr3[i7]) & j8) + (j19 * j9);
            iArr3[i7] = (int) j21;
            int i8 = i7 + 1;
            long j22 = j10;
            long j23 = (j21 >>> 32) + (j19 * j10) + (((long) iArr3[i8]) & j8);
            iArr3[i8] = (int) j23;
            int i9 = i7 + 2;
            long j24 = (j23 >>> 32) + (j19 * j11) + (((long) iArr3[i9]) & j8);
            iArr3[i9] = (int) j24;
            int i10 = i7 + 3;
            long j25 = (j24 >>> 32) + (j19 * j12) + (((long) iArr3[i10]) & j8);
            iArr3[i10] = (int) j25;
            int i11 = i7 + 4;
            long j26 = (j25 >>> 32) + (j19 * j13) + (((long) iArr3[i11]) & j8);
            iArr3[i11] = (int) j26;
            int i12 = i7 + 5;
            long j27 = (j26 >>> 32) + (j19 * j20) + (((long) iArr3[i12]) & j8);
            iArr3[i12] = (int) j27;
            int i13 = i7 + 6;
            long j28 = (j27 >>> 32) + (j19 * j15) + (((long) iArr3[i13]) & j8);
            iArr3[i13] = (int) j28;
            int i14 = i7 + 7;
            long j29 = (j28 >>> 32) + (j19 * j18) + (((long) iArr3[i14]) & j8);
            iArr3[i14] = (int) j29;
            int i15 = i7 + 8;
            long j30 = (j29 >>> 32) + j17 + (((long) iArr3[i15]) & j8);
            iArr3[i15] = (int) j30;
            j17 = j30 >>> 32;
            i7 = i8;
            j16 = j18;
            j14 = j20;
            j10 = j22;
            j8 = f154564M;
        }
        return (int) j17;
    }

    public static int mulByWord(int i7, int[] iArr) {
        long j7 = ((long) i7) & f154564M;
        long j8 = (((long) iArr[0]) & f154564M) * j7;
        iArr[0] = (int) j8;
        long j9 = (j8 >>> 32) + ((((long) iArr[1]) & f154564M) * j7);
        iArr[1] = (int) j9;
        long j10 = (j9 >>> 32) + ((((long) iArr[2]) & f154564M) * j7);
        iArr[2] = (int) j10;
        long j11 = (j10 >>> 32) + ((((long) iArr[3]) & f154564M) * j7);
        iArr[3] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr[4]) & f154564M) * j7);
        iArr[4] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr[5]) & f154564M) * j7);
        iArr[5] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr[6]) & f154564M) * j7);
        iArr[6] = (int) j14;
        long j15 = (j14 >>> 32) + (j7 * (f154564M & ((long) iArr[7])));
        iArr[7] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int mulByWordAddTo(int i7, int[] iArr, int[] iArr2) {
        long j7 = ((long) i7) & f154564M;
        long j8 = ((((long) iArr2[0]) & f154564M) * j7) + (((long) iArr[0]) & f154564M);
        iArr2[0] = (int) j8;
        long j9 = (j8 >>> 32) + ((((long) iArr2[1]) & f154564M) * j7) + (((long) iArr[1]) & f154564M);
        iArr2[1] = (int) j9;
        long j10 = (j9 >>> 32) + ((((long) iArr2[2]) & f154564M) * j7) + (((long) iArr[2]) & f154564M);
        iArr2[2] = (int) j10;
        long j11 = (j10 >>> 32) + ((((long) iArr2[3]) & f154564M) * j7) + (((long) iArr[3]) & f154564M);
        iArr2[3] = (int) j11;
        long j12 = (j11 >>> 32) + ((((long) iArr2[4]) & f154564M) * j7) + (((long) iArr[4]) & f154564M);
        iArr2[4] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr2[5]) & f154564M) * j7) + (((long) iArr[5]) & f154564M);
        iArr2[5] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr2[6]) & f154564M) * j7) + (((long) iArr[6]) & f154564M);
        iArr2[6] = (int) j14;
        long j15 = (j14 >>> 32) + (j7 * (((long) iArr2[7]) & f154564M)) + (f154564M & ((long) iArr[7]));
        iArr2[7] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int mulWord(int i7, int[] iArr, int[] iArr2, int i8) {
        long j7 = ((long) i7) & f154564M;
        long j8 = 0;
        int i9 = 0;
        do {
            long j9 = j8 + ((((long) iArr[i9]) & f154564M) * j7);
            iArr2[i8 + i9] = (int) j9;
            j8 = j9 >>> 32;
            i9++;
        } while (i9 < 8);
        return (int) j8;
    }

    public static int mulWordAddTo(int i7, int[] iArr, int i8, int[] iArr2, int i9) {
        long j7 = ((long) i7) & f154564M;
        long j8 = ((((long) iArr[i8]) & f154564M) * j7) + (((long) iArr2[i9]) & f154564M);
        iArr2[i9] = (int) j8;
        int i10 = i9 + 1;
        long j9 = (j8 >>> 32) + ((((long) iArr[i8 + 1]) & f154564M) * j7) + (((long) iArr2[i10]) & f154564M);
        iArr2[i10] = (int) j9;
        int i11 = i9 + 2;
        long j10 = (j9 >>> 32) + ((((long) iArr[i8 + 2]) & f154564M) * j7) + (((long) iArr2[i11]) & f154564M);
        iArr2[i11] = (int) j10;
        int i12 = i9 + 3;
        long j11 = (j10 >>> 32) + ((((long) iArr[i8 + 3]) & f154564M) * j7) + (((long) iArr2[i12]) & f154564M);
        iArr2[i12] = (int) j11;
        int i13 = i9 + 4;
        long j12 = (j11 >>> 32) + ((((long) iArr[i8 + 4]) & f154564M) * j7) + (((long) iArr2[i13]) & f154564M);
        iArr2[i13] = (int) j12;
        int i14 = i9 + 5;
        long j13 = (j12 >>> 32) + ((((long) iArr[i8 + 5]) & f154564M) * j7) + (((long) iArr2[i14]) & f154564M);
        iArr2[i14] = (int) j13;
        int i15 = i9 + 6;
        long j14 = (j13 >>> 32) + ((((long) iArr[i8 + 6]) & f154564M) * j7) + (((long) iArr2[i15]) & f154564M);
        iArr2[i15] = (int) j14;
        int i16 = i9 + 7;
        long j15 = (j14 >>> 32) + (j7 * (((long) iArr[i8 + 7]) & f154564M)) + (((long) iArr2[i16]) & f154564M);
        iArr2[i16] = (int) j15;
        return (int) (j15 >>> 32);
    }

    public static int mulWordDwordAdd(int i7, long j7, int[] iArr, int i8) {
        long j8 = ((long) i7) & f154564M;
        long j9 = ((j7 & f154564M) * j8) + (((long) iArr[i8]) & f154564M);
        iArr[i8] = (int) j9;
        long j10 = j8 * (j7 >>> 32);
        int i9 = i8 + 1;
        long j11 = (j9 >>> 32) + j10 + (((long) iArr[i9]) & f154564M);
        iArr[i9] = (int) j11;
        int i10 = i8 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i10]) & f154564M);
        iArr[i10] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return Nat.incAt(8, iArr, i8, 3);
    }

    public static void square(int[] iArr, int[] iArr2) {
        long j7 = ((long) iArr[0]) & f154564M;
        int i7 = 16;
        int i8 = 7;
        int i9 = 0;
        while (true) {
            int i10 = i8 - 1;
            long j8 = ((long) iArr[i8]) & f154564M;
            long j9 = j8 * j8;
            iArr2[i7 - 1] = (i9 << 31) | ((int) (j9 >>> 33));
            i7 -= 2;
            iArr2[i7] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i10 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154564M);
                iArr2[0] = (int) j10;
                long j12 = ((long) iArr[1]) & f154564M;
                long j13 = ((long) iArr2[2]) & f154564M;
                long j14 = j11 + (j12 * j7);
                int i11 = (int) j14;
                iArr2[1] = (i11 << 1) | (((int) (j10 >>> 32)) & 1);
                int i12 = i11 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[2]) & f154564M;
                long j17 = ((long) iArr2[3]) & f154564M;
                long j18 = ((long) iArr2[4]) & f154564M;
                long j19 = j15 + (j16 * j7);
                int i13 = (int) j19;
                iArr2[2] = (i13 << 1) | i12;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j18 + (j20 >>> 32);
                long j22 = j20 & f154564M;
                long j23 = ((long) iArr[3]) & f154564M;
                long j24 = ((long) iArr2[5]) & f154564M;
                long j25 = ((long) iArr2[6]) & f154564M;
                long j26 = j22 + (j23 * j7);
                int i14 = (int) j26;
                iArr2[3] = (i14 << 1) | (i13 >>> 31);
                int i15 = i14 >>> 31;
                long j27 = j21 + (j26 >>> 32) + (j23 * j12);
                long j28 = j24 + (j27 >>> 32) + (j23 * j16);
                long j29 = j27 & f154564M;
                long j30 = j25 + (j28 >>> 32);
                long j31 = j28 & f154564M;
                long j32 = ((long) iArr[4]) & f154564M;
                long j33 = ((long) iArr2[7]) & f154564M;
                long j34 = ((long) iArr2[8]) & f154564M;
                long j35 = j29 + (j32 * j7);
                int i16 = (int) j35;
                iArr2[4] = (i16 << 1) | i15;
                int i17 = i16 >>> 31;
                long j36 = j31 + (j35 >>> 32) + (j32 * j12);
                long j37 = j30 + (j36 >>> 32) + (j32 * j16);
                long j38 = j36 & f154564M;
                long j39 = j33 + (j37 >>> 32) + (j32 * j23);
                long j40 = j37 & f154564M;
                long j41 = j34 + (j39 >>> 32);
                long j42 = j39 & f154564M;
                long j43 = ((long) iArr[5]) & f154564M;
                long j44 = ((long) iArr2[9]) & f154564M;
                long j45 = ((long) iArr2[10]) & f154564M;
                long j46 = j38 + (j43 * j7);
                int i18 = (int) j46;
                iArr2[5] = (i18 << 1) | i17;
                int i19 = i18 >>> 31;
                long j47 = j40 + (j46 >>> 32) + (j43 * j12);
                long j48 = j42 + (j47 >>> 32) + (j43 * j16);
                long j49 = j47 & f154564M;
                long j50 = j41 + (j48 >>> 32) + (j43 * j23);
                long j51 = j48 & f154564M;
                long j52 = j44 + (j50 >>> 32) + (j43 * j32);
                long j53 = j50 & f154564M;
                long j54 = j45 + (j52 >>> 32);
                long j55 = j52 & f154564M;
                long j56 = ((long) iArr[6]) & f154564M;
                long j57 = ((long) iArr2[11]) & f154564M;
                long j58 = ((long) iArr2[12]) & f154564M;
                long j59 = j49 + (j56 * j7);
                int i20 = (int) j59;
                iArr2[6] = (i20 << 1) | i19;
                int i21 = i20 >>> 31;
                long j60 = j51 + (j59 >>> 32) + (j56 * j12);
                long j61 = j53 + (j60 >>> 32) + (j56 * j16);
                long j62 = j60 & f154564M;
                long j63 = j55 + (j61 >>> 32) + (j56 * j23);
                long j64 = j61 & f154564M;
                long j65 = j54 + (j63 >>> 32) + (j56 * j32);
                long j66 = j63 & f154564M;
                long j67 = j57 + (j65 >>> 32) + (j56 * j43);
                long j68 = j65 & f154564M;
                long j69 = j58 + (j67 >>> 32);
                long j70 = j67 & f154564M;
                long j71 = ((long) iArr[7]) & f154564M;
                long j72 = ((long) iArr2[13]) & f154564M;
                long j73 = f154564M & ((long) iArr2[14]);
                long j74 = j62 + (j71 * j7);
                int i22 = (int) j74;
                iArr2[7] = (i22 << 1) | i21;
                long j75 = j64 + (j74 >>> 32) + (j71 * j12);
                long j76 = j66 + (j75 >>> 32) + (j16 * j71);
                long j77 = j68 + (j76 >>> 32) + (j71 * j23);
                long j78 = j70 + (j77 >>> 32) + (j71 * j32);
                long j79 = j69 + (j78 >>> 32) + (j71 * j43);
                long j80 = j72 + (j79 >>> 32) + (j71 * j56);
                long j81 = j73 + (j80 >>> 32);
                int i23 = (int) j75;
                iArr2[8] = (i23 << 1) | (i22 >>> 31);
                int i24 = (int) j76;
                iArr2[9] = (i24 << 1) | (i23 >>> 31);
                int i25 = i24 >>> 31;
                int i26 = (int) j77;
                iArr2[10] = i25 | (i26 << 1);
                int i27 = i26 >>> 31;
                int i28 = (int) j78;
                iArr2[11] = i27 | (i28 << 1);
                int i29 = i28 >>> 31;
                int i30 = (int) j79;
                iArr2[12] = i29 | (i30 << 1);
                int i31 = i30 >>> 31;
                int i32 = (int) j80;
                iArr2[13] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) j81;
                iArr2[14] = i33 | (i34 << 1);
                iArr2[15] = (i34 >>> 31) | ((iArr2[15] + ((int) (j81 >> 32))) << 1);
                return;
            }
            i8 = i10;
        }
    }

    public static int sub(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = (((long) iArr[0]) & f154564M) - (((long) iArr2[0]) & f154564M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[1]) & f154564M) - (((long) iArr2[1]) & f154564M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[2]) & f154564M) - (((long) iArr2[2]) & f154564M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[3]) & f154564M) - (((long) iArr2[3]) & f154564M));
        iArr3[3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[4]) & f154564M) - (((long) iArr2[4]) & f154564M));
        iArr3[4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[5]) & f154564M) - (((long) iArr2[5]) & f154564M));
        iArr3[5] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[6]) & f154564M) - (((long) iArr2[6]) & f154564M));
        iArr3[6] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[7]) & f154564M) - (((long) iArr2[7]) & f154564M));
        iArr3[7] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int subBothFrom(int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = ((((long) iArr3[0]) & f154564M) - (((long) iArr[0]) & f154564M)) - (((long) iArr2[0]) & f154564M);
        iArr3[0] = (int) j7;
        long j8 = (j7 >> 32) + (((((long) iArr3[1]) & f154564M) - (((long) iArr[1]) & f154564M)) - (((long) iArr2[1]) & f154564M));
        iArr3[1] = (int) j8;
        long j9 = (j8 >> 32) + (((((long) iArr3[2]) & f154564M) - (((long) iArr[2]) & f154564M)) - (((long) iArr2[2]) & f154564M));
        iArr3[2] = (int) j9;
        long j10 = (j9 >> 32) + (((((long) iArr3[3]) & f154564M) - (((long) iArr[3]) & f154564M)) - (((long) iArr2[3]) & f154564M));
        iArr3[3] = (int) j10;
        long j11 = (j10 >> 32) + (((((long) iArr3[4]) & f154564M) - (((long) iArr[4]) & f154564M)) - (((long) iArr2[4]) & f154564M));
        iArr3[4] = (int) j11;
        long j12 = (j11 >> 32) + (((((long) iArr3[5]) & f154564M) - (((long) iArr[5]) & f154564M)) - (((long) iArr2[5]) & f154564M));
        iArr3[5] = (int) j12;
        long j13 = (j12 >> 32) + (((((long) iArr3[6]) & f154564M) - (((long) iArr[6]) & f154564M)) - (((long) iArr2[6]) & f154564M));
        iArr3[6] = (int) j13;
        long j14 = (j13 >> 32) + (((((long) iArr3[7]) & f154564M) - (((long) iArr[7]) & f154564M)) - (((long) iArr2[7]) & f154564M));
        iArr3[7] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int subFrom(int[] iArr, int[] iArr2) {
        long j7 = (((long) iArr2[0]) & f154564M) - (((long) iArr[0]) & f154564M);
        iArr2[0] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr2[1]) & f154564M) - (((long) iArr[1]) & f154564M));
        iArr2[1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr2[2]) & f154564M) - (((long) iArr[2]) & f154564M));
        iArr2[2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr2[3]) & f154564M) - (((long) iArr[3]) & f154564M));
        iArr2[3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr2[4]) & f154564M) - (((long) iArr[4]) & f154564M));
        iArr2[4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[5]) & f154564M) - (((long) iArr[5]) & f154564M));
        iArr2[5] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[6]) & f154564M) - (((long) iArr[6]) & f154564M));
        iArr2[6] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[7]) & f154564M) - (f154564M & ((long) iArr[7])));
        iArr2[7] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static BigInteger toBigInteger(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i7 = 0; i7 < 8; i7++) {
            int i8 = iArr[i7];
            if (i8 != 0) {
                Pack.intToBigEndian(i8, bArr, (7 - i7) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger toBigInteger64(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i7 = 0; i7 < 4; i7++) {
            long j7 = jArr[i7];
            if (j7 != 0) {
                Pack.longToBigEndian(j7, bArr, (3 - i7) << 3);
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
        iArr[7] = 0;
    }

    public static boolean gte(int[] iArr, int i7, int[] iArr2, int i8) {
        for (int i9 = 7; i9 >= 0; i9--) {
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
        long j7 = (((long) iArr[i7]) & f154564M) + (((long) iArr2[i8]) & f154564M);
        iArr3[i9] = (int) j7;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154564M) + (((long) iArr2[i8 + 1]) & f154564M);
        iArr3[i9 + 1] = (int) j8;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154564M) + (((long) iArr2[i8 + 2]) & f154564M);
        iArr3[i9 + 2] = (int) j9;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154564M) + (((long) iArr2[i8 + 3]) & f154564M);
        iArr3[i9 + 3] = (int) j10;
        long j11 = (j10 >>> 32) + (((long) iArr[i7 + 4]) & f154564M) + (((long) iArr2[i8 + 4]) & f154564M);
        iArr3[i9 + 4] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[i7 + 5]) & f154564M) + (((long) iArr2[i8 + 5]) & f154564M);
        iArr3[i9 + 5] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[i7 + 6]) & f154564M) + (((long) iArr2[i8 + 6]) & f154564M);
        iArr3[i9 + 6] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[i7 + 7]) & f154564M) + (((long) iArr2[i8 + 7]) & f154564M);
        iArr3[i9 + 7] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addBothTo(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = (((long) iArr[i7]) & f154564M) + (((long) iArr2[i8]) & f154564M) + (((long) iArr3[i9]) & f154564M);
        iArr3[i9] = (int) j7;
        int i10 = i9 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154564M) + (((long) iArr2[i8 + 1]) & f154564M) + (((long) iArr3[i10]) & f154564M);
        iArr3[i10] = (int) j8;
        int i11 = i9 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154564M) + (((long) iArr2[i8 + 2]) & f154564M) + (((long) iArr3[i11]) & f154564M);
        iArr3[i11] = (int) j9;
        int i12 = i9 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154564M) + (((long) iArr2[i8 + 3]) & f154564M) + (((long) iArr3[i12]) & f154564M);
        iArr3[i12] = (int) j10;
        int i13 = i9 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i7 + 4]) & f154564M) + (((long) iArr2[i8 + 4]) & f154564M) + (((long) iArr3[i13]) & f154564M);
        iArr3[i13] = (int) j11;
        int i14 = i9 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i7 + 5]) & f154564M) + (((long) iArr2[i8 + 5]) & f154564M) + (((long) iArr3[i14]) & f154564M);
        iArr3[i14] = (int) j12;
        int i15 = i9 + 6;
        long j13 = (j12 >>> 32) + (((long) iArr[i7 + 6]) & f154564M) + (((long) iArr2[i8 + 6]) & f154564M) + (((long) iArr3[i15]) & f154564M);
        iArr3[i15] = (int) j13;
        int i16 = i9 + 7;
        long j14 = (j13 >>> 32) + (((long) iArr[i7 + 7]) & f154564M) + (((long) iArr2[i8 + 7]) & f154564M) + (((long) iArr3[i16]) & f154564M);
        iArr3[i16] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int addTo(int[] iArr, int i7, int[] iArr2, int i8, int i9) {
        long j7 = (((long) i9) & f154564M) + (((long) iArr[i7]) & f154564M) + (((long) iArr2[i8]) & f154564M);
        iArr2[i8] = (int) j7;
        int i10 = i8 + 1;
        long j8 = (j7 >>> 32) + (((long) iArr[i7 + 1]) & f154564M) + (((long) iArr2[i10]) & f154564M);
        iArr2[i10] = (int) j8;
        int i11 = i8 + 2;
        long j9 = (j8 >>> 32) + (((long) iArr[i7 + 2]) & f154564M) + (((long) iArr2[i11]) & f154564M);
        iArr2[i11] = (int) j9;
        int i12 = i8 + 3;
        long j10 = (j9 >>> 32) + (((long) iArr[i7 + 3]) & f154564M) + (((long) iArr2[i12]) & f154564M);
        iArr2[i12] = (int) j10;
        int i13 = i8 + 4;
        long j11 = (j10 >>> 32) + (((long) iArr[i7 + 4]) & f154564M) + (((long) iArr2[i13]) & f154564M);
        iArr2[i13] = (int) j11;
        int i14 = i8 + 5;
        long j12 = (j11 >>> 32) + (((long) iArr[i7 + 5]) & f154564M) + (((long) iArr2[i14]) & f154564M);
        iArr2[i14] = (int) j12;
        int i15 = i8 + 6;
        long j13 = (j12 >>> 32) + (((long) iArr[i7 + 6]) & f154564M) + (((long) iArr2[i15]) & f154564M);
        iArr2[i15] = (int) j13;
        int i16 = i8 + 7;
        long j14 = (j13 >>> 32) + (((long) iArr[i7 + 7]) & f154564M) + (f154564M & ((long) iArr2[i16]));
        iArr2[i16] = (int) j14;
        return (int) (j14 >>> 32);
    }

    public static int sub(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = (((long) iArr[i7]) & f154564M) - (((long) iArr2[i8]) & f154564M);
        iArr3[i9] = (int) j7;
        long j8 = (j7 >> 32) + ((((long) iArr[i7 + 1]) & f154564M) - (((long) iArr2[i8 + 1]) & f154564M));
        iArr3[i9 + 1] = (int) j8;
        long j9 = (j8 >> 32) + ((((long) iArr[i7 + 2]) & f154564M) - (((long) iArr2[i8 + 2]) & f154564M));
        iArr3[i9 + 2] = (int) j9;
        long j10 = (j9 >> 32) + ((((long) iArr[i7 + 3]) & f154564M) - (((long) iArr2[i8 + 3]) & f154564M));
        iArr3[i9 + 3] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[i7 + 4]) & f154564M) - (((long) iArr2[i8 + 4]) & f154564M));
        iArr3[i9 + 4] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i7 + 5]) & f154564M) - (((long) iArr2[i8 + 5]) & f154564M));
        iArr3[i9 + 5] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i7 + 6]) & f154564M) - (((long) iArr2[i8 + 6]) & f154564M));
        iArr3[i9 + 6] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[i7 + 7]) & f154564M) - (((long) iArr2[i8 + 7]) & f154564M));
        iArr3[i9 + 7] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int subFrom(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = (((long) iArr2[i8]) & f154564M) - (((long) iArr[i7]) & f154564M);
        iArr2[i8] = (int) j7;
        int i9 = i8 + 1;
        long j8 = (j7 >> 32) + ((((long) iArr2[i9]) & f154564M) - (((long) iArr[i7 + 1]) & f154564M));
        iArr2[i9] = (int) j8;
        int i10 = i8 + 2;
        long j9 = (j8 >> 32) + ((((long) iArr2[i10]) & f154564M) - (((long) iArr[i7 + 2]) & f154564M));
        iArr2[i10] = (int) j9;
        int i11 = i8 + 3;
        long j10 = (j9 >> 32) + ((((long) iArr2[i11]) & f154564M) - (((long) iArr[i7 + 3]) & f154564M));
        iArr2[i11] = (int) j10;
        int i12 = i8 + 4;
        long j11 = (j10 >> 32) + ((((long) iArr2[i12]) & f154564M) - (((long) iArr[i7 + 4]) & f154564M));
        iArr2[i12] = (int) j11;
        int i13 = i8 + 5;
        long j12 = (j11 >> 32) + ((((long) iArr2[i13]) & f154564M) - (((long) iArr[i7 + 5]) & f154564M));
        iArr2[i13] = (int) j12;
        int i14 = i8 + 6;
        long j13 = (j12 >> 32) + ((((long) iArr2[i14]) & f154564M) - (((long) iArr[i7 + 6]) & f154564M));
        iArr2[i14] = (int) j13;
        int i15 = i8 + 7;
        long j14 = (j13 >> 32) + ((((long) iArr2[i15]) & f154564M) - (((long) iArr[i7 + 7]) & f154564M));
        iArr2[i15] = (int) j14;
        return (int) (j14 >> 32);
    }

    public static int mulAddTo(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = ((long) iArr2[i8]) & f154564M;
        long j8 = ((long) iArr2[i8 + 1]) & f154564M;
        long j9 = ((long) iArr2[i8 + 2]) & f154564M;
        long j10 = ((long) iArr2[i8 + 3]) & f154564M;
        long j11 = ((long) iArr2[i8 + 4]) & f154564M;
        long j12 = ((long) iArr2[i8 + 5]) & f154564M;
        long j13 = ((long) iArr2[i8 + 6]) & f154564M;
        long j14 = ((long) iArr2[i8 + 7]) & f154564M;
        int i10 = i9;
        long j15 = 0;
        int i11 = 0;
        while (i11 < 8) {
            int i12 = i11;
            long j16 = ((long) iArr[i7 + i11]) & f154564M;
            long j17 = j7;
            long j18 = (j16 * j7) + (((long) iArr3[i10]) & f154564M);
            long j19 = j14;
            iArr3[i10] = (int) j18;
            int i13 = i10 + 1;
            long j20 = (j18 >>> 32) + (j16 * j8) + (((long) iArr3[i13]) & f154564M);
            iArr3[i13] = (int) j20;
            int i14 = i10 + 2;
            long j21 = (j20 >>> 32) + (j16 * j9) + (((long) iArr3[i14]) & f154564M);
            iArr3[i14] = (int) j21;
            int i15 = i10 + 3;
            long j22 = (j21 >>> 32) + (j16 * j10) + (((long) iArr3[i15]) & f154564M);
            iArr3[i15] = (int) j22;
            int i16 = i10 + 4;
            long j23 = (j22 >>> 32) + (j16 * j11) + (((long) iArr3[i16]) & f154564M);
            iArr3[i16] = (int) j23;
            int i17 = i10 + 5;
            long j24 = (j23 >>> 32) + (j16 * j12) + (((long) iArr3[i17]) & f154564M);
            iArr3[i17] = (int) j24;
            int i18 = i10 + 6;
            long j25 = (j24 >>> 32) + (j16 * j13) + (((long) iArr3[i18]) & f154564M);
            iArr3[i18] = (int) j25;
            int i19 = i10 + 7;
            long j26 = (j25 >>> 32) + (j16 * j19) + (((long) iArr3[i19]) & f154564M);
            iArr3[i19] = (int) j26;
            int i20 = i10 + 8;
            long j27 = (j26 >>> 32) + j15 + (((long) iArr3[i20]) & f154564M);
            iArr3[i20] = (int) j27;
            j15 = j27 >>> 32;
            i11 = i12 + 1;
            i10 = i13;
            j14 = j19;
            j7 = j17;
            j9 = j9;
            j8 = j8;
        }
        return (int) j15;
    }

    public static void mul(int[] iArr, int i7, int[] iArr2, int i8, int[] iArr3, int i9) {
        long j7 = ((long) iArr2[i8]) & f154564M;
        long j8 = ((long) iArr2[i8 + 1]) & f154564M;
        long j9 = ((long) iArr2[i8 + 2]) & f154564M;
        long j10 = ((long) iArr2[i8 + 3]) & f154564M;
        long j11 = ((long) iArr2[i8 + 4]) & f154564M;
        long j12 = ((long) iArr2[i8 + 5]) & f154564M;
        long j13 = ((long) iArr2[i8 + 6]) & f154564M;
        long j14 = ((long) iArr2[i8 + 7]) & f154564M;
        long j15 = ((long) iArr[i7]) & f154564M;
        long j16 = j15 * j7;
        iArr3[i9] = (int) j16;
        long j17 = (j16 >>> 32) + (j15 * j8);
        iArr3[i9 + 1] = (int) j17;
        long j18 = (j17 >>> 32) + (j15 * j9);
        iArr3[i9 + 2] = (int) j18;
        long j19 = (j18 >>> 32) + (j15 * j10);
        iArr3[i9 + 3] = (int) j19;
        long j20 = (j19 >>> 32) + (j15 * j11);
        iArr3[i9 + 4] = (int) j20;
        long j21 = (j20 >>> 32) + (j15 * j12);
        iArr3[i9 + 5] = (int) j21;
        long j22 = (j21 >>> 32) + (j15 * j13);
        iArr3[i9 + 6] = (int) j22;
        long j23 = j14;
        long j24 = (j22 >>> 32) + (j15 * j23);
        iArr3[i9 + 7] = (int) j24;
        iArr3[i9 + 8] = (int) (j24 >>> 32);
        int i10 = i9;
        int i11 = 1;
        while (i11 < 8) {
            int i12 = i10 + 1;
            long j25 = ((long) iArr[i7 + i11]) & f154564M;
            long j26 = j23;
            int i13 = i11;
            long j27 = (j25 * j7) + (((long) iArr3[i12]) & f154564M);
            iArr3[i12] = (int) j27;
            int i14 = i10 + 2;
            long j28 = (j27 >>> 32) + (j25 * j8) + (((long) iArr3[i14]) & f154564M);
            iArr3[i14] = (int) j28;
            int i15 = i10 + 3;
            long j29 = j9;
            long j30 = (j28 >>> 32) + (j25 * j9) + (((long) iArr3[i15]) & f154564M);
            iArr3[i15] = (int) j30;
            int i16 = i10 + 4;
            int i17 = i10;
            long j31 = (j30 >>> 32) + (j25 * j10) + (((long) iArr3[i16]) & f154564M);
            iArr3[i16] = (int) j31;
            int i18 = i17 + 5;
            long j32 = (j31 >>> 32) + (j25 * j11) + (((long) iArr3[i18]) & f154564M);
            iArr3[i18] = (int) j32;
            int i19 = i17 + 6;
            long j33 = (j32 >>> 32) + (j25 * j12) + (((long) iArr3[i19]) & f154564M);
            iArr3[i19] = (int) j33;
            int i20 = i17 + 7;
            long j34 = (j33 >>> 32) + (j25 * j13) + (((long) iArr3[i20]) & f154564M);
            iArr3[i20] = (int) j34;
            int i21 = i17 + 8;
            long j35 = (j34 >>> 32) + (j25 * j26) + (((long) iArr3[i21]) & f154564M);
            iArr3[i21] = (int) j35;
            iArr3[i17 + 9] = (int) (j35 >>> 32);
            i11 = i13 + 1;
            i10 = i12;
            j9 = j29;
            j23 = j26;
        }
    }

    public static void square(int[] iArr, int i7, int[] iArr2, int i8) {
        long j7 = ((long) iArr[i7]) & f154564M;
        int i9 = 0;
        int i10 = 16;
        int i11 = 7;
        while (true) {
            int i12 = i11 - 1;
            long j8 = ((long) iArr[i7 + i11]) & f154564M;
            long j9 = j8 * j8;
            iArr2[i8 + (i10 - 1)] = (i9 << 31) | ((int) (j9 >>> 33));
            i10 -= 2;
            iArr2[i8 + i10] = (int) (j9 >>> 1);
            i9 = (int) j9;
            if (i12 <= 0) {
                long j10 = j7 * j7;
                long j11 = (j10 >>> 33) | (((long) (i9 << 31)) & f154564M);
                iArr2[i8] = (int) j10;
                int i13 = ((int) (j10 >>> 32)) & 1;
                long j12 = ((long) iArr[i7 + 1]) & f154564M;
                int i14 = i8 + 2;
                long j13 = ((long) iArr2[i14]) & f154564M;
                long j14 = j11 + (j12 * j7);
                int i15 = (int) j14;
                iArr2[i8 + 1] = (i15 << 1) | i13;
                int i16 = i15 >>> 31;
                long j15 = j13 + (j14 >>> 32);
                long j16 = ((long) iArr[i7 + 2]) & f154564M;
                int i17 = i8 + 3;
                long j17 = ((long) iArr2[i17]) & f154564M;
                int i18 = i8 + 4;
                long j18 = ((long) iArr2[i18]) & f154564M;
                long j19 = j15 + (j16 * j7);
                int i19 = (int) j19;
                iArr2[i14] = (i19 << 1) | i16;
                long j20 = j17 + (j19 >>> 32) + (j16 * j12);
                long j21 = j20 & f154564M;
                long j22 = ((long) iArr[i7 + 3]) & f154564M;
                int i20 = i8 + 5;
                long j23 = ((long) iArr2[i20]) & f154564M;
                int i21 = i8 + 6;
                long j24 = ((long) iArr2[i21]) & f154564M;
                long j25 = j21 + (j22 * j7);
                int i22 = (int) j25;
                iArr2[i17] = (i22 << 1) | (i19 >>> 31);
                long j26 = j18 + (j20 >>> 32) + (j25 >>> 32) + (j22 * j12);
                long j27 = j23 + (j26 >>> 32) + (j22 * j16);
                long j28 = j26 & f154564M;
                long j29 = j24 + (j27 >>> 32);
                long j30 = j27 & f154564M;
                long j31 = ((long) iArr[i7 + 4]) & f154564M;
                int i23 = i8 + 7;
                long j32 = ((long) iArr2[i23]) & f154564M;
                int i24 = i8 + 8;
                long j33 = ((long) iArr2[i24]) & f154564M;
                long j34 = j28 + (j31 * j7);
                int i25 = (int) j34;
                iArr2[i18] = (i25 << 1) | (i22 >>> 31);
                int i26 = i25 >>> 31;
                long j35 = j30 + (j34 >>> 32) + (j31 * j12);
                long j36 = j29 + (j35 >>> 32) + (j31 * j16);
                long j37 = j35 & f154564M;
                long j38 = j32 + (j36 >>> 32) + (j31 * j22);
                long j39 = j36 & f154564M;
                long j40 = j33 + (j38 >>> 32);
                long j41 = j38 & f154564M;
                long j42 = ((long) iArr[i7 + 5]) & f154564M;
                int i27 = i8 + 9;
                long j43 = ((long) iArr2[i27]) & f154564M;
                int i28 = i8 + 10;
                long j44 = ((long) iArr2[i28]) & f154564M;
                long j45 = j37 + (j42 * j7);
                int i29 = (int) j45;
                iArr2[i20] = i26 | (i29 << 1);
                int i30 = i29 >>> 31;
                long j46 = j39 + (j45 >>> 32) + (j42 * j12);
                long j47 = j41 + (j46 >>> 32) + (j42 * j16);
                long j48 = j46 & f154564M;
                long j49 = j40 + (j47 >>> 32) + (j42 * j22);
                long j50 = j47 & f154564M;
                long j51 = j43 + (j49 >>> 32) + (j42 * j31);
                long j52 = j49 & f154564M;
                long j53 = j44 + (j51 >>> 32);
                long j54 = j51 & f154564M;
                long j55 = ((long) iArr[i7 + 6]) & f154564M;
                int i31 = i8 + 11;
                long j56 = ((long) iArr2[i31]) & f154564M;
                int i32 = i8 + 12;
                long j57 = ((long) iArr2[i32]) & f154564M;
                long j58 = j48 + (j55 * j7);
                int i33 = (int) j58;
                iArr2[i21] = i30 | (i33 << 1);
                int i34 = i33 >>> 31;
                long j59 = j50 + (j58 >>> 32) + (j55 * j12);
                long j60 = j52 + (j59 >>> 32) + (j55 * j16);
                long j61 = j59 & f154564M;
                long j62 = j54 + (j60 >>> 32) + (j55 * j22);
                long j63 = j60 & f154564M;
                long j64 = j53 + (j62 >>> 32) + (j55 * j31);
                long j65 = j62 & f154564M;
                long j66 = j56 + (j64 >>> 32) + (j55 * j42);
                long j67 = j64 & f154564M;
                long j68 = j57 + (j66 >>> 32);
                long j69 = j66 & f154564M;
                long j70 = ((long) iArr[i7 + 7]) & f154564M;
                int i35 = i8 + 13;
                long j71 = ((long) iArr2[i35]) & f154564M;
                int i36 = i8 + 14;
                long j72 = f154564M & ((long) iArr2[i36]);
                long j73 = j61 + (j7 * j70);
                int i37 = (int) j73;
                iArr2[i23] = (i37 << 1) | i34;
                long j74 = j63 + (j73 >>> 32) + (j12 * j70);
                long j75 = j65 + (j74 >>> 32) + (j70 * j16);
                long j76 = j67 + (j75 >>> 32) + (j70 * j22);
                long j77 = j69 + (j76 >>> 32) + (j70 * j31);
                long j78 = j68 + (j77 >>> 32) + (j70 * j42);
                long j79 = j71 + (j78 >>> 32) + (j70 * j55);
                long j80 = j72 + (j79 >>> 32);
                int i38 = (int) j74;
                iArr2[i24] = (i37 >>> 31) | (i38 << 1);
                int i39 = i38 >>> 31;
                int i40 = (int) j75;
                iArr2[i27] = i39 | (i40 << 1);
                int i41 = i40 >>> 31;
                int i42 = (int) j76;
                iArr2[i28] = i41 | (i42 << 1);
                int i43 = i42 >>> 31;
                int i44 = (int) j77;
                iArr2[i31] = i43 | (i44 << 1);
                int i45 = i44 >>> 31;
                int i46 = (int) j78;
                iArr2[i32] = i45 | (i46 << 1);
                int i47 = i46 >>> 31;
                int i48 = (int) j79;
                iArr2[i35] = i47 | (i48 << 1);
                int i49 = i48 >>> 31;
                int i50 = (int) j80;
                iArr2[i36] = i49 | (i50 << 1);
                int i51 = i50 >>> 31;
                int i52 = i8 + 15;
                iArr2[i52] = i51 | ((iArr2[i52] + ((int) (j80 >> 32))) << 1);
                return;
            }
            i11 = i12;
        }
    }
}
