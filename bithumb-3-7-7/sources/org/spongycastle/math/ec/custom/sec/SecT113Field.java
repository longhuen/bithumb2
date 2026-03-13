package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat128;

/* JADX INFO: loaded from: classes6.dex */
public class SecT113Field {
    private static final long M49 = 562949953421311L;
    private static final long M57 = 144115188075855871L;

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    public static void addExt(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat128.fromBigInteger64(bigInteger);
        reduce15(jArrFromBigInteger64, 0);
        return jArrFromBigInteger64;
    }

    protected static void implMultiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long j7 = jArr[0];
        long j8 = ((jArr[1] << 7) ^ (j7 >>> 57)) & M57;
        long j9 = j7 & M57;
        long j10 = jArr2[0];
        long j11 = ((jArr2[1] << 7) ^ (j10 >>> 57)) & M57;
        long j12 = M57 & j10;
        long[] jArr4 = new long[6];
        implMulw(j9, j12, jArr4, 0);
        implMulw(j8, j11, jArr4, 2);
        implMulw(j9 ^ j8, j12 ^ j11, jArr4, 4);
        long j13 = jArr4[1] ^ jArr4[2];
        long j14 = jArr4[0];
        long j15 = jArr4[3];
        long j16 = (jArr4[4] ^ j14) ^ j13;
        long j17 = j13 ^ (jArr4[5] ^ j15);
        jArr3[0] = j14 ^ (j16 << 57);
        jArr3[1] = (j16 >>> 7) ^ (j17 << 50);
        jArr3[2] = (j17 >>> 14) ^ (j15 << 43);
        jArr3[3] = j15 >>> 21;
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
        Interleave.expand64To128(jArr[0], jArr2, 0);
        Interleave.expand64To128(jArr[1], jArr2, 2);
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat128.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat128.create64();
        long[] jArrCreate642 = Nat128.create64();
        square(jArr, jArrCreate64);
        multiply(jArrCreate64, jArr, jArrCreate64);
        square(jArrCreate64, jArrCreate64);
        multiply(jArrCreate64, jArr, jArrCreate64);
        squareN(jArrCreate64, 3, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        square(jArrCreate642, jArrCreate642);
        multiply(jArrCreate642, jArr, jArrCreate642);
        squareN(jArrCreate642, 7, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 14, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        squareN(jArrCreate642, 28, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 56, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        square(jArrCreate642, jArr2);
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat128.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr3);
    }

    public static void multiplyAddToExt(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat128.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        addExt(jArr3, jArrCreateExt64, jArr3);
    }

    public static void reduce(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        long j11 = j9 ^ ((j10 >>> 40) ^ (j10 >>> 49));
        long j12 = j7 ^ ((j11 << 15) ^ (j11 << 24));
        long j13 = (j8 ^ ((j10 << 15) ^ (j10 << 24))) ^ ((j11 >>> 40) ^ (j11 >>> 49));
        long j14 = j13 >>> 49;
        jArr2[0] = (j12 ^ j14) ^ (j14 << 9);
        jArr2[1] = M49 & j13;
    }

    public static void reduce15(long[] jArr, int i7) {
        int i8 = i7 + 1;
        long j7 = jArr[i8];
        long j8 = j7 >>> 49;
        jArr[i7] = (j8 ^ (j8 << 9)) ^ jArr[i7];
        jArr[i8] = j7 & M49;
    }

    public static void sqrt(long[] jArr, long[] jArr2) {
        long jUnshuffle = Interleave.unshuffle(jArr[0]);
        long jUnshuffle2 = Interleave.unshuffle(jArr[1]);
        long j7 = (4294967295L & jUnshuffle) | (jUnshuffle2 << 32);
        long j8 = (jUnshuffle >>> 32) | (jUnshuffle2 & (-4294967296L));
        jArr2[0] = ((j8 << 57) ^ j7) ^ (j8 << 5);
        jArr2[1] = (j8 >>> 59) ^ (j8 >>> 7);
    }

    public static void square(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat128.createExt64();
        implSquare(jArr, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr2);
    }

    public static void squareAddToExt(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat128.createExt64();
        implSquare(jArr, jArrCreateExt64);
        addExt(jArr2, jArrCreateExt64, jArr2);
    }

    public static void squareN(long[] jArr, int i7, long[] jArr2) {
        long[] jArrCreateExt64 = Nat128.createExt64();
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
