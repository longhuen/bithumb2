package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat256;

/* JADX INFO: loaded from: classes6.dex */
public class SecT193Field {
    private static final long M01 = 1;
    private static final long M49 = 562949953421311L;

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void addExt(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr2[6] ^ jArr[6];
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ M01;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat256.fromBigInteger64(bigInteger);
        reduce63(jArrFromBigInteger64, 0);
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
        jArr[0] = j7 ^ (j8 << 49);
        jArr[1] = (j8 >>> 15) ^ (j9 << 34);
        jArr[2] = (j9 >>> 30) ^ (j10 << 19);
        jArr[3] = ((j10 >>> 45) ^ (j11 << 4)) ^ (j12 << 53);
        jArr[4] = ((j11 >>> 60) ^ (j13 << 38)) ^ (j12 >>> 11);
        jArr[5] = (j13 >>> 26) ^ (j14 << 23);
        jArr[6] = j14 >>> 41;
        jArr[7] = 0;
    }

    protected static void implExpand(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        jArr2[0] = j7 & M49;
        jArr2[1] = ((j7 >>> 49) ^ (j8 << 15)) & M49;
        jArr2[2] = ((j8 >>> 34) ^ (j9 << 30)) & M49;
        jArr2[3] = (j9 >>> 19) ^ (j10 << 45);
    }

    protected static void implMultiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        implExpand(jArr, jArr4);
        implExpand(jArr2, jArr5);
        implMulwAcc(jArr4[0], jArr5[0], jArr3, 0);
        implMulwAcc(jArr4[1], jArr5[1], jArr3, 1);
        implMulwAcc(jArr4[2], jArr5[2], jArr3, 2);
        implMulwAcc(jArr4[3], jArr5[3], jArr3, 3);
        for (int i7 = 5; i7 > 0; i7--) {
            jArr3[i7] = jArr3[i7] ^ jArr3[i7 - 1];
        }
        implMulwAcc(jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr3, 1);
        implMulwAcc(jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr3, 3);
        for (int i8 = 7; i8 > 1; i8--) {
            jArr3[i8] = jArr3[i8] ^ jArr3[i8 - 2];
        }
        long j7 = jArr4[0] ^ jArr4[2];
        long j8 = jArr4[1] ^ jArr4[3];
        long j9 = jArr5[0] ^ jArr5[2];
        long j10 = jArr5[1] ^ jArr5[3];
        implMulwAcc(j7 ^ j8, j9 ^ j10, jArr3, 3);
        long[] jArr6 = new long[3];
        implMulwAcc(j7, j9, jArr6, 0);
        implMulwAcc(j8, j10, jArr6, 1);
        long j11 = jArr6[0];
        long j12 = jArr6[1];
        long j13 = jArr6[2];
        jArr3[2] = jArr3[2] ^ j11;
        jArr3[3] = (j11 ^ j12) ^ jArr3[3];
        jArr3[4] = jArr3[4] ^ (j13 ^ j12);
        jArr3[5] = jArr3[5] ^ j13;
        implCompactExt(jArr3);
    }

    protected static void implMulwAcc(long j7, long j8, long[] jArr, int i7) {
        long j9 = j8 << M01;
        long j10 = j9 ^ j8;
        long j11 = j8 << 2;
        long j12 = j10 << M01;
        long[] jArr2 = {0, j8, j9, j10, j11, j11 ^ j8, j12, j12 ^ j8};
        int i8 = (int) j7;
        long j13 = (jArr2[(i8 >>> 3) & 7] << 3) ^ jArr2[i8 & 7];
        long j14 = 0;
        int i9 = 36;
        do {
            int i10 = (int) (j7 >>> i9);
            long j15 = (jArr2[(i10 >>> 12) & 7] << 12) ^ (((jArr2[i10 & 7] ^ (jArr2[(i10 >>> 3) & 7] << 3)) ^ (jArr2[(i10 >>> 6) & 7] << 6)) ^ (jArr2[(i10 >>> 9) & 7] << 9));
            j13 ^= j15 << i9;
            j14 ^= j15 >>> (-i9);
            i9 -= 15;
        } while (i9 > 0);
        jArr[i7] = jArr[i7] ^ (M49 & j13);
        int i11 = i7 + 1;
        jArr[i11] = jArr[i11] ^ ((j13 >>> 49) ^ (j14 << 15));
    }

    protected static void implSquare(long[] jArr, long[] jArr2) {
        Interleave.expand64To128(jArr[0], jArr2, 0);
        Interleave.expand64To128(jArr[1], jArr2, 2);
        Interleave.expand64To128(jArr[2], jArr2, 4);
        jArr2[6] = jArr[3] & M01;
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat256.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat256.create64();
        long[] jArrCreate642 = Nat256.create64();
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
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 24, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 48, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 96, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArr2);
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat256.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr3);
    }

    public static void multiplyAddToExt(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat256.createExt64();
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
        long j14 = j10 ^ ((j13 >>> M01) ^ (j13 << 14));
        long j15 = j11 ^ (j13 >>> 50);
        long j16 = (j9 ^ (j13 << 63)) ^ ((j12 >>> M01) ^ (j12 << 14));
        long j17 = j14 ^ (j12 >>> 50);
        long j18 = j7 ^ (j15 << 63);
        long j19 = (j8 ^ (j12 << 63)) ^ ((j15 >>> M01) ^ (j15 << 14));
        long j20 = j16 ^ (j15 >>> 50);
        long j21 = j17 >>> M01;
        jArr2[0] = (j18 ^ j21) ^ (j21 << 15);
        jArr2[1] = (j17 >>> 50) ^ j19;
        jArr2[2] = j20;
        jArr2[3] = M01 & j17;
    }

    public static void reduce63(long[] jArr, int i7) {
        int i8 = i7 + 3;
        long j7 = jArr[i8];
        long j8 = j7 >>> M01;
        jArr[i7] = (j8 ^ (j8 << 15)) ^ jArr[i7];
        int i9 = i7 + 1;
        jArr[i9] = jArr[i9] ^ (j7 >>> 50);
        jArr[i8] = j7 & M01;
    }

    public static void sqrt(long[] jArr, long[] jArr2) {
        long jUnshuffle = Interleave.unshuffle(jArr[0]);
        long jUnshuffle2 = Interleave.unshuffle(jArr[1]);
        long j7 = (jUnshuffle & 4294967295L) | (jUnshuffle2 << 32);
        long j8 = (jUnshuffle >>> 32) | (jUnshuffle2 & (-4294967296L));
        long jUnshuffle3 = Interleave.unshuffle(jArr[2]);
        long j9 = (jUnshuffle3 & 4294967295L) ^ (jArr[3] << 32);
        long j10 = jUnshuffle3 >>> 32;
        jArr2[0] = j7 ^ (j8 << 8);
        jArr2[1] = ((j9 ^ (j10 << 8)) ^ (j8 >>> 56)) ^ (j8 << 33);
        jArr2[2] = (j8 >>> 31) ^ ((jUnshuffle3 >>> 88) ^ (j10 << 33));
        jArr2[3] = jUnshuffle3 >>> 63;
    }

    public static void square(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat256.createExt64();
        implSquare(jArr, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr2);
    }

    public static void squareAddToExt(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat256.createExt64();
        implSquare(jArr, jArrCreateExt64);
        addExt(jArr2, jArrCreateExt64, jArr2);
    }

    public static void squareN(long[] jArr, int i7, long[] jArr2) {
        long[] jArrCreateExt64 = Nat256.createExt64();
        implSquare(jArr, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr2);
        while (true) {
            i7--;
            if (i7 <= 0) {
                return;
            }
            implSquare(jArr2, jArrCreateExt64);
            reduce(jArrCreateExt64, jArr2);
        }
    }

    public static int trace(long[] jArr) {
        return ((int) jArr[0]) & 1;
    }
}
