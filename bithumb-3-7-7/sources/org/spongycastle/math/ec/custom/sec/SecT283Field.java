package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat320;

/* JADX INFO: loaded from: classes6.dex */
public class SecT283Field {
    private static final long M27 = 134217727;
    private static final long M57 = 144115188075855871L;
    private static final long[] ROOT_Z = {878416384462358536L, 3513665537849438403L, -9076969306111048948L, 585610922974906400L, 34087042};

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void addExt(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr[7] ^ jArr2[7];
        jArr3[8] = jArr2[8] ^ jArr[8];
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat320.fromBigInteger64(bigInteger);
        reduce37(jArrFromBigInteger64, 0);
        return jArrFromBigInteger64;
    }

    protected static void implCompactExt(long[] jArr) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        long j11 = jArr[4];
        long j12 = jArr[5];
        long j13 = jArr[6];
        long j14 = jArr[7];
        long j15 = jArr[8];
        long j16 = jArr[9];
        jArr[0] = j7 ^ (j8 << 57);
        jArr[1] = (j8 >>> 7) ^ (j9 << 50);
        jArr[2] = (j9 >>> 14) ^ (j10 << 43);
        jArr[3] = (j10 >>> 21) ^ (j11 << 36);
        jArr[4] = (j11 >>> 28) ^ (j12 << 29);
        jArr[5] = (j12 >>> 35) ^ (j13 << 22);
        jArr[6] = (j13 >>> 42) ^ (j14 << 15);
        jArr[7] = (j14 >>> 49) ^ (j15 << 8);
        jArr[8] = (j15 >>> 56) ^ (j16 << 1);
        jArr[9] = j16 >>> 63;
    }

    protected static void implExpand(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        long j11 = jArr[4];
        jArr2[0] = j7 & M57;
        jArr2[1] = ((j7 >>> 57) ^ (j8 << 7)) & M57;
        jArr2[2] = ((j8 >>> 50) ^ (j9 << 14)) & M57;
        jArr2[3] = ((j9 >>> 43) ^ (j10 << 21)) & M57;
        jArr2[4] = (j10 >>> 36) ^ (j11 << 28);
    }

    protected static void implMultiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[5];
        implExpand(jArr, jArr4);
        implExpand(jArr2, jArr5);
        long[] jArr6 = new long[26];
        implMulw(jArr4[0], jArr5[0], jArr6, 0);
        implMulw(jArr4[1], jArr5[1], jArr6, 2);
        implMulw(jArr4[2], jArr5[2], jArr6, 4);
        implMulw(jArr4[3], jArr5[3], jArr6, 6);
        implMulw(jArr4[4], jArr5[4], jArr6, 8);
        long j7 = jArr4[0];
        long j8 = j7 ^ jArr4[1];
        long j9 = jArr5[0];
        long j10 = j9 ^ jArr5[1];
        long j11 = jArr4[2];
        long j12 = j7 ^ j11;
        long j13 = jArr5[2];
        long j14 = j9 ^ j13;
        long j15 = jArr4[4];
        long j16 = j11 ^ j15;
        long j17 = jArr5[4];
        long j18 = j13 ^ j17;
        long j19 = jArr4[3];
        long j20 = j19 ^ j15;
        long j21 = jArr5[3];
        long j22 = j21 ^ j17;
        implMulw(j12 ^ j19, j14 ^ j21, jArr6, 18);
        implMulw(j16 ^ jArr4[1], j18 ^ jArr5[1], jArr6, 20);
        long j23 = j8 ^ j20;
        long j24 = j10 ^ j22;
        long j25 = j23 ^ jArr4[2];
        long j26 = jArr5[2] ^ j24;
        implMulw(j23, j24, jArr6, 22);
        implMulw(j25, j26, jArr6, 24);
        implMulw(j8, j10, jArr6, 10);
        implMulw(j12, j14, jArr6, 12);
        implMulw(j16, j18, jArr6, 14);
        implMulw(j20, j22, jArr6, 16);
        jArr3[0] = jArr6[0];
        jArr3[9] = jArr6[9];
        long j27 = jArr6[0];
        long j28 = jArr6[1] ^ j27;
        long j29 = jArr6[2] ^ j28;
        long j30 = jArr6[10] ^ j29;
        jArr3[1] = j30;
        long j31 = jArr6[3] ^ jArr6[4];
        long j32 = j29 ^ (j31 ^ (jArr6[11] ^ jArr6[12]));
        jArr3[2] = j32;
        long j33 = j28 ^ j31;
        long j34 = jArr6[5] ^ jArr6[6];
        long j35 = jArr6[8];
        long j36 = (j33 ^ j34) ^ j35;
        long j37 = jArr6[13] ^ jArr6[14];
        long j38 = jArr6[18];
        long j39 = jArr6[22];
        long j40 = jArr6[24];
        jArr3[3] = (j36 ^ j37) ^ ((j38 ^ j39) ^ j40);
        long j41 = jArr6[7] ^ j35;
        long j42 = jArr6[9];
        long j43 = j41 ^ j42;
        long j44 = j43 ^ jArr6[17];
        jArr3[8] = j44;
        long j45 = (j43 ^ j34) ^ (jArr6[15] ^ jArr6[16]);
        jArr3[7] = j45;
        long j46 = j45 ^ j30;
        long j47 = jArr6[19] ^ jArr6[20];
        long j48 = jArr6[25];
        long j49 = j48 ^ j40;
        long j50 = jArr6[23];
        long j51 = j47 ^ j49;
        jArr3[4] = (j51 ^ (j38 ^ j50)) ^ j46;
        long j52 = jArr6[21];
        jArr3[5] = ((j32 ^ j44) ^ j51) ^ (j52 ^ j39);
        jArr3[6] = (((((j36 ^ j27) ^ j42) ^ j37) ^ j52) ^ j50) ^ j48;
        implCompactExt(jArr3);
    }

    protected static void implMulw(long j7, long j8, long[] jArr, int i7) {
        long j9 = j8 << 1;
        long j10 = j9 ^ j8;
        long j11 = j8 << 2;
        long j12 = j10 << 1;
        long[] jArr2 = {0, j8, j9, j10, j11, j11 ^ j8, j12, j12 ^ j8};
        long j13 = jArr2[((int) j7) & 7];
        long j14 = 0;
        int i8 = 48;
        do {
            int i9 = (int) (j7 >>> i8);
            long j15 = (jArr2[(i9 >>> 6) & 7] << 6) ^ (jArr2[i9 & 7] ^ (jArr2[(i9 >>> 3) & 7] << 3));
            j13 ^= j15 << i8;
            j14 ^= j15 >>> (-i8);
            i8 -= 9;
        } while (i8 > 0);
        jArr[i7] = M57 & j13;
        jArr[i7 + 1] = (((((j7 & 72198606942111744L) & ((j8 << 7) >> 63)) >>> 8) ^ j14) << 7) ^ (j13 >>> 57);
    }

    protected static void implSquare(long[] jArr, long[] jArr2) {
        for (int i7 = 0; i7 < 4; i7++) {
            Interleave.expand64To128(jArr[i7], jArr2, i7 << 1);
        }
        jArr2[8] = Interleave.expand32to64((int) jArr[4]);
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat320.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat320.create64();
        long[] jArrCreate642 = Nat320.create64();
        square(jArr, jArrCreate64);
        multiply(jArrCreate64, jArr, jArrCreate64);
        squareN(jArrCreate64, 2, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        squareN(jArrCreate642, 4, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 8, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        square(jArrCreate642, jArrCreate642);
        multiply(jArrCreate642, jArr, jArrCreate642);
        squareN(jArrCreate642, 17, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        square(jArrCreate64, jArrCreate64);
        multiply(jArrCreate64, jArr, jArrCreate64);
        squareN(jArrCreate64, 35, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        squareN(jArrCreate642, 70, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        square(jArrCreate64, jArrCreate64);
        multiply(jArrCreate64, jArr, jArrCreate64);
        squareN(jArrCreate64, 141, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        square(jArrCreate642, jArr2);
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat320.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr3);
    }

    public static void multiplyAddToExt(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat320.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        addExt(jArr3, jArrCreateExt64, jArr3);
    }

    public static void reduce(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        long j11 = jArr[4];
        long j12 = jArr[5];
        long j13 = jArr[6];
        long j14 = jArr[7];
        long j15 = jArr[8];
        long j16 = j11 ^ ((((j15 >>> 27) ^ (j15 >>> 22)) ^ (j15 >>> 20)) ^ (j15 >>> 15));
        long j17 = j7 ^ ((((j12 << 37) ^ (j12 << 42)) ^ (j12 << 44)) ^ (j12 << 49));
        long j18 = (j8 ^ ((((j13 << 37) ^ (j13 << 42)) ^ (j13 << 44)) ^ (j13 << 49))) ^ ((((j12 >>> 27) ^ (j12 >>> 22)) ^ (j12 >>> 20)) ^ (j12 >>> 15));
        long j19 = j16 >>> 27;
        jArr2[0] = (((j17 ^ j19) ^ (j19 << 5)) ^ (j19 << 7)) ^ (j19 << 12);
        jArr2[1] = j18;
        jArr2[2] = (j9 ^ ((((j14 << 37) ^ (j14 << 42)) ^ (j14 << 44)) ^ (j14 << 49))) ^ ((((j13 >>> 27) ^ (j13 >>> 22)) ^ (j13 >>> 20)) ^ (j13 >>> 15));
        jArr2[3] = (j10 ^ ((((j15 << 37) ^ (j15 << 42)) ^ (j15 << 44)) ^ (j15 << 49))) ^ ((((j14 >>> 27) ^ (j14 >>> 22)) ^ (j14 >>> 20)) ^ (j14 >>> 15));
        jArr2[4] = M27 & j16;
    }

    public static void reduce37(long[] jArr, int i7) {
        int i8 = i7 + 4;
        long j7 = jArr[i8];
        long j8 = j7 >>> 27;
        jArr[i7] = ((j8 << 12) ^ (((j8 << 5) ^ j8) ^ (j8 << 7))) ^ jArr[i7];
        jArr[i8] = j7 & M27;
    }

    public static void sqrt(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat320.create64();
        long jUnshuffle = Interleave.unshuffle(jArr[0]);
        long jUnshuffle2 = Interleave.unshuffle(jArr[1]);
        long j7 = (jUnshuffle & 4294967295L) | (jUnshuffle2 << 32);
        jArrCreate64[0] = (jUnshuffle >>> 32) | (jUnshuffle2 & (-4294967296L));
        long jUnshuffle3 = Interleave.unshuffle(jArr[2]);
        long jUnshuffle4 = Interleave.unshuffle(jArr[3]);
        long j8 = (jUnshuffle3 & 4294967295L) | (jUnshuffle4 << 32);
        jArrCreate64[1] = (jUnshuffle3 >>> 32) | ((-4294967296L) & jUnshuffle4);
        long jUnshuffle5 = Interleave.unshuffle(jArr[4]);
        jArrCreate64[2] = jUnshuffle5 >>> 32;
        multiply(jArrCreate64, ROOT_Z, jArr2);
        jArr2[0] = jArr2[0] ^ j7;
        jArr2[1] = jArr2[1] ^ j8;
        jArr2[2] = jArr2[2] ^ (4294967295L & jUnshuffle5);
    }

    public static void square(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(9);
        implSquare(jArr, jArrCreate64);
        reduce(jArrCreate64, jArr2);
    }

    public static void squareAddToExt(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(9);
        implSquare(jArr, jArrCreate64);
        addExt(jArr2, jArrCreate64, jArr2);
    }

    public static void squareN(long[] jArr, int i7, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(9);
        implSquare(jArr, jArrCreate64);
        reduce(jArrCreate64, jArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            implSquare(jArr2, jArrCreate64);
            reduce(jArrCreate64, jArr2);
        }
    }

    public static int trace(long[] jArr) {
        return ((int) (jArr[0] ^ (jArr[4] >>> 15))) & 1;
    }
}
