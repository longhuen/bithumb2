package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat448;

/* JADX INFO: loaded from: classes6.dex */
public class SecT409Field {
    private static final long M25 = 33554431;
    private static final long M59 = 576460752303423487L;

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void addExt(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i7 = 0; i7 < 13; i7++) {
            jArr3[i7] = jArr[i7] ^ jArr2[i7];
        }
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
        jArr2[5] = jArr[5];
        jArr2[6] = jArr[6];
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat448.fromBigInteger64(bigInteger);
        reduce39(jArrFromBigInteger64, 0);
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
        long j17 = jArr[10];
        long j18 = jArr[11];
        long j19 = jArr[12];
        long j20 = jArr[13];
        jArr[0] = j7 ^ (j8 << 59);
        jArr[1] = (j8 >>> 5) ^ (j9 << 54);
        jArr[2] = (j9 >>> 10) ^ (j10 << 49);
        jArr[3] = (j10 >>> 15) ^ (j11 << 44);
        jArr[4] = (j11 >>> 20) ^ (j12 << 39);
        jArr[5] = (j12 >>> 25) ^ (j13 << 34);
        jArr[6] = (j13 >>> 30) ^ (j14 << 29);
        jArr[7] = (j14 >>> 35) ^ (j15 << 24);
        jArr[8] = (j15 >>> 40) ^ (j16 << 19);
        jArr[9] = (j16 >>> 45) ^ (j17 << 14);
        jArr[10] = (j17 >>> 50) ^ (j18 << 9);
        jArr[11] = ((j18 >>> 55) ^ (j19 << 4)) ^ (j20 << 63);
        jArr[12] = (j19 >>> 60) ^ (j20 >>> 1);
        jArr[13] = 0;
    }

    protected static void implExpand(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        long j11 = jArr[4];
        long j12 = jArr[5];
        long j13 = jArr[6];
        jArr2[0] = j7 & M59;
        jArr2[1] = ((j7 >>> 59) ^ (j8 << 5)) & M59;
        jArr2[2] = ((j8 >>> 54) ^ (j9 << 10)) & M59;
        jArr2[3] = ((j9 >>> 49) ^ (j10 << 15)) & M59;
        jArr2[4] = ((j10 >>> 44) ^ (j11 << 20)) & M59;
        jArr2[5] = ((j11 >>> 39) ^ (j12 << 25)) & M59;
        jArr2[6] = (j12 >>> 34) ^ (j13 << 30);
    }

    protected static void implMultiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[7];
        long[] jArr5 = new long[7];
        implExpand(jArr, jArr4);
        implExpand(jArr2, jArr5);
        for (int i7 = 0; i7 < 7; i7++) {
            implMulwAcc(jArr4, jArr5[i7], jArr3, i7);
        }
        implCompactExt(jArr3);
    }

    protected static void implMulwAcc(long[] jArr, long j7, long[] jArr2, int i7) {
        long j8 = j7 << 1;
        long j9 = j8 ^ j7;
        long j10 = j7 << 2;
        long j11 = j9 << 1;
        long[] jArr3 = {0, j7, j8, j9, j10, j10 ^ j7, j11, j11 ^ j7};
        for (int i8 = 0; i8 < 7; i8++) {
            long j12 = jArr[i8];
            int i9 = (int) j12;
            long j13 = jArr3[i9 & 7] ^ (jArr3[(i9 >>> 3) & 7] << 3);
            long j14 = 0;
            int i10 = 54;
            do {
                int i11 = (int) (j12 >>> i10);
                long j15 = (jArr3[(i11 >>> 3) & 7] << 3) ^ jArr3[i11 & 7];
                j13 ^= j15 << i10;
                j14 ^= j15 >>> (-i10);
                i10 -= 6;
            } while (i10 > 0);
            int i12 = i7 + i8;
            jArr2[i12] = jArr2[i12] ^ (M59 & j13);
            int i13 = i12 + 1;
            jArr2[i13] = jArr2[i13] ^ ((j13 >>> 59) ^ (j14 << 5));
        }
    }

    protected static void implSquare(long[] jArr, long[] jArr2) {
        for (int i7 = 0; i7 < 6; i7++) {
            Interleave.expand64To128(jArr[i7], jArr2, i7 << 1);
        }
        jArr2[12] = Interleave.expand32to64((int) jArr[6]);
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat448.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat448.create64();
        long[] jArrCreate642 = Nat448.create64();
        long[] jArrCreate643 = Nat448.create64();
        square(jArr, jArrCreate64);
        squareN(jArrCreate64, 1, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 1, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 3, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 6, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 12, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate643);
        squareN(jArrCreate643, 24, jArrCreate64);
        squareN(jArrCreate64, 24, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 48, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 96, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 192, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        multiply(jArrCreate64, jArrCreate643, jArr2);
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat448.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr3);
    }

    public static void multiplyAddToExt(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat448.createExt64();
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
        long j15 = jArr[12];
        long j16 = j12 ^ (j15 << 39);
        long j17 = j13 ^ ((j15 >>> 25) ^ (j15 << 62));
        long j18 = j14 ^ (j15 >>> 2);
        long j19 = jArr[11];
        long j20 = j11 ^ (j19 << 39);
        long j21 = j16 ^ ((j19 >>> 25) ^ (j19 << 62));
        long j22 = j17 ^ (j19 >>> 2);
        long j23 = jArr[10];
        long j24 = j10 ^ (j23 << 39);
        long j25 = j20 ^ ((j23 >>> 25) ^ (j23 << 62));
        long j26 = j21 ^ (j23 >>> 2);
        long j27 = jArr[9];
        long j28 = j9 ^ (j27 << 39);
        long j29 = j24 ^ ((j27 >>> 25) ^ (j27 << 62));
        long j30 = j25 ^ (j27 >>> 2);
        long j31 = jArr[8];
        long j32 = j7 ^ (j18 << 39);
        long j33 = (j8 ^ (j31 << 39)) ^ ((j18 >>> 25) ^ (j18 << 62));
        long j34 = (j28 ^ ((j31 >>> 25) ^ (j31 << 62))) ^ (j18 >>> 2);
        long j35 = j22 >>> 25;
        jArr2[0] = j32 ^ j35;
        jArr2[1] = (j35 << 23) ^ j33;
        jArr2[2] = j34;
        jArr2[3] = j29 ^ (j31 >>> 2);
        jArr2[4] = j30;
        jArr2[5] = j26;
        jArr2[6] = j22 & M25;
    }

    public static void reduce39(long[] jArr, int i7) {
        int i8 = i7 + 6;
        long j7 = jArr[i8];
        long j8 = j7 >>> 25;
        jArr[i7] = jArr[i7] ^ j8;
        int i9 = i7 + 1;
        jArr[i9] = (j8 << 23) ^ jArr[i9];
        jArr[i8] = j7 & M25;
    }

    public static void sqrt(long[] jArr, long[] jArr2) {
        long jUnshuffle = Interleave.unshuffle(jArr[0]);
        long jUnshuffle2 = Interleave.unshuffle(jArr[1]);
        long j7 = (jUnshuffle & 4294967295L) | (jUnshuffle2 << 32);
        long j8 = (jUnshuffle >>> 32) | (jUnshuffle2 & (-4294967296L));
        long jUnshuffle3 = Interleave.unshuffle(jArr[2]);
        long jUnshuffle4 = Interleave.unshuffle(jArr[3]);
        long j9 = (jUnshuffle3 & 4294967295L) | (jUnshuffle4 << 32);
        long j10 = (jUnshuffle3 >>> 32) | (jUnshuffle4 & (-4294967296L));
        long jUnshuffle5 = Interleave.unshuffle(jArr[4]);
        long jUnshuffle6 = Interleave.unshuffle(jArr[5]);
        long j11 = (jUnshuffle5 >>> 32) | (jUnshuffle6 & (-4294967296L));
        long jUnshuffle7 = Interleave.unshuffle(jArr[6]);
        long j12 = jUnshuffle7 >>> 32;
        jArr2[0] = j7 ^ (j8 << 44);
        jArr2[1] = (j9 ^ (j10 << 44)) ^ (j8 >>> 20);
        jArr2[2] = (((jUnshuffle5 & 4294967295L) | (jUnshuffle6 << 32)) ^ (j11 << 44)) ^ (j10 >>> 20);
        jArr2[3] = (((j12 << 44) ^ (jUnshuffle7 & 4294967295L)) ^ (j11 >>> 20)) ^ (j8 << 13);
        jArr2[4] = (j8 >>> 51) ^ ((jUnshuffle7 >>> 52) ^ (j10 << 13));
        jArr2[5] = (j11 << 13) ^ (j10 >>> 51);
        jArr2[6] = (j12 << 13) ^ (j11 >>> 51);
    }

    public static void square(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(13);
        implSquare(jArr, jArrCreate64);
        reduce(jArrCreate64, jArr2);
    }

    public static void squareAddToExt(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(13);
        implSquare(jArr, jArrCreate64);
        addExt(jArr2, jArrCreate64, jArr2);
    }

    public static void squareN(long[] jArr, int i7, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(13);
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
        return ((int) jArr[0]) & 1;
    }
}
