package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat192;

/* JADX INFO: loaded from: classes6.dex */
public class SecT163Field {
    private static final long M35 = 34359738367L;
    private static final long M55 = 36028797018963967L;
    private static final long[] ROOT_Z = {-5270498306774157648L, 5270498306774195053L, 19634136210L};

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr2[2] ^ jArr[2];
    }

    public static void addExt(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr2[5] ^ jArr[5];
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat192.fromBigInteger64(bigInteger);
        reduce29(jArrFromBigInteger64, 0);
        return jArrFromBigInteger64;
    }

    protected static void implCompactExt(long[] jArr) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        long j11 = jArr[4];
        long j12 = jArr[5];
        jArr[0] = j7 ^ (j8 << 55);
        jArr[1] = (j8 >>> 9) ^ (j9 << 46);
        jArr[2] = (j9 >>> 18) ^ (j10 << 37);
        jArr[3] = (j10 >>> 27) ^ (j11 << 28);
        jArr[4] = (j11 >>> 36) ^ (j12 << 19);
        jArr[5] = j12 >>> 45;
    }

    protected static void implMultiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = (jArr[2] << 18) ^ (j8 >>> 46);
        long j10 = ((j8 << 9) ^ (j7 >>> 55)) & M55;
        long j11 = j7 & M55;
        long j12 = jArr2[0];
        long j13 = jArr2[1];
        long j14 = (j13 >>> 46) ^ (jArr2[2] << 18);
        long j15 = ((j12 >>> 55) ^ (j13 << 9)) & M55;
        long j16 = j12 & M55;
        long[] jArr4 = new long[10];
        implMulw(j11, j16, jArr4, 0);
        implMulw(j9, j14, jArr4, 2);
        long j17 = (j11 ^ j10) ^ j9;
        long j18 = (j16 ^ j15) ^ j14;
        implMulw(j17, j18, jArr4, 4);
        long j19 = (j10 << 1) ^ (j9 << 2);
        long j20 = (j15 << 1) ^ (j14 << 2);
        implMulw(j11 ^ j19, j16 ^ j20, jArr4, 6);
        implMulw(j17 ^ j19, j18 ^ j20, jArr4, 8);
        long j21 = jArr4[6];
        long j22 = jArr4[8] ^ j21;
        long j23 = jArr4[7];
        long j24 = jArr4[9] ^ j23;
        long j25 = (j22 << 1) ^ j21;
        long j26 = jArr4[0];
        long j27 = jArr4[1];
        long j28 = (j27 ^ j26) ^ jArr4[4];
        long j29 = j27 ^ jArr4[5];
        long j30 = jArr4[2];
        long j31 = ((j25 ^ j26) ^ (j30 << 4)) ^ (j30 << 1);
        long j32 = jArr4[3];
        long j33 = (((j28 ^ ((j22 ^ (j24 << 1)) ^ j23)) ^ (j32 << 4)) ^ (j32 << 1)) ^ (j31 >>> 55);
        long j34 = j31 & M55;
        long j35 = (j29 ^ j24) ^ (j33 >>> 55);
        long j36 = (j34 >>> 1) ^ ((j33 & 1) << 54);
        long j37 = ((j33 & M55) >>> 1) ^ ((j35 & 1) << 54);
        long j38 = j36 ^ (j36 << 1);
        long j39 = j38 ^ (j38 << 2);
        long j40 = j39 ^ (j39 << 4);
        long j41 = j40 ^ (j40 << 8);
        long j42 = j41 ^ (j41 << 16);
        long j43 = (j42 ^ (j42 << 32)) & M55;
        long j44 = j37 ^ (j43 >>> 54);
        long j45 = j44 ^ (j44 << 1);
        long j46 = j45 ^ (j45 << 2);
        long j47 = j46 ^ (j46 << 4);
        long j48 = j47 ^ (j47 << 8);
        long j49 = j48 ^ (j48 << 16);
        long j50 = (j49 ^ (j49 << 32)) & M55;
        long j51 = (j35 >>> 1) ^ (j50 >>> 54);
        long j52 = j51 ^ (j51 << 1);
        long j53 = j52 ^ (j52 << 2);
        long j54 = j53 ^ (j53 << 4);
        long j55 = j54 ^ (j54 << 8);
        long j56 = j55 ^ (j55 << 16);
        long j57 = j56 ^ (j56 << 32);
        jArr3[0] = j26;
        jArr3[1] = (j28 ^ j43) ^ j30;
        jArr3[2] = ((j29 ^ j50) ^ j43) ^ j32;
        jArr3[3] = j57 ^ j50;
        jArr3[4] = jArr4[2] ^ j57;
        jArr3[5] = jArr4[3];
        implCompactExt(jArr3);
    }

    protected static void implMulw(long j7, long j8, long[] jArr, int i7) {
        long j9 = j8 << 1;
        long j10 = j9 ^ j8;
        long j11 = j8 << 2;
        long j12 = j10 << 1;
        long[] jArr2 = {0, j8, j9, j10, j11, j11 ^ j8, j12, j12 ^ j8};
        long j13 = jArr2[((int) j7) & 3];
        long j14 = 0;
        int i8 = 47;
        do {
            int i9 = (int) (j7 >>> i8);
            long j15 = (jArr2[(i9 >>> 6) & 7] << 6) ^ (jArr2[i9 & 7] ^ (jArr2[(i9 >>> 3) & 7] << 3));
            j13 ^= j15 << i8;
            j14 ^= j15 >>> (-i8);
            i8 -= 9;
        } while (i8 > 0);
        jArr[i7] = M55 & j13;
        jArr[i7 + 1] = (j13 >>> 55) ^ (j14 << 9);
    }

    protected static void implSquare(long[] jArr, long[] jArr2) {
        Interleave.expand64To128(jArr[0], jArr2, 0);
        Interleave.expand64To128(jArr[1], jArr2, 2);
        long j7 = jArr[2];
        jArr2[4] = Interleave.expand32to64((int) j7);
        jArr2[5] = ((long) Interleave.expand8to16((int) (j7 >>> 32))) & 4294967295L;
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat192.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat192.create64();
        long[] jArrCreate642 = Nat192.create64();
        square(jArr, jArrCreate64);
        squareN(jArrCreate64, 1, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 1, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 3, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 3, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 9, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 9, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 27, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 27, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 81, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArr2);
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat192.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr3);
    }

    public static void multiplyAddToExt(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat192.createExt64();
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
        long j13 = j10 ^ ((((j12 >>> 35) ^ (j12 >>> 32)) ^ (j12 >>> 29)) ^ (j12 >>> 28));
        long j14 = (j9 ^ ((((j12 << 29) ^ (j12 << 32)) ^ (j12 << 35)) ^ (j12 << 36))) ^ ((j11 >>> 28) ^ (((j11 >>> 35) ^ (j11 >>> 32)) ^ (j11 >>> 29)));
        long j15 = j7 ^ ((((j13 << 29) ^ (j13 << 32)) ^ (j13 << 35)) ^ (j13 << 36));
        long j16 = (j8 ^ ((((j11 << 29) ^ (j11 << 32)) ^ (j11 << 35)) ^ (j11 << 36))) ^ ((j13 >>> 28) ^ (((j13 >>> 35) ^ (j13 >>> 32)) ^ (j13 >>> 29)));
        long j17 = j14 >>> 35;
        jArr2[0] = (((j15 ^ j17) ^ (j17 << 3)) ^ (j17 << 6)) ^ (j17 << 7);
        jArr2[1] = j16;
        jArr2[2] = M35 & j14;
    }

    public static void reduce29(long[] jArr, int i7) {
        int i8 = i7 + 2;
        long j7 = jArr[i8];
        long j8 = j7 >>> 35;
        jArr[i7] = ((j8 << 7) ^ (((j8 << 3) ^ j8) ^ (j8 << 6))) ^ jArr[i7];
        jArr[i8] = j7 & M35;
    }

    public static void sqrt(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat192.create64();
        long jUnshuffle = Interleave.unshuffle(jArr[0]);
        long jUnshuffle2 = Interleave.unshuffle(jArr[1]);
        long j7 = (jUnshuffle & 4294967295L) | (jUnshuffle2 << 32);
        jArrCreate64[0] = (jUnshuffle >>> 32) | (jUnshuffle2 & (-4294967296L));
        long jUnshuffle3 = Interleave.unshuffle(jArr[2]);
        jArrCreate64[1] = jUnshuffle3 >>> 32;
        multiply(jArrCreate64, ROOT_Z, jArr2);
        jArr2[0] = jArr2[0] ^ j7;
        jArr2[1] = jArr2[1] ^ (jUnshuffle3 & 4294967295L);
    }

    public static void square(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat192.createExt64();
        implSquare(jArr, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr2);
    }

    public static void squareAddToExt(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat192.createExt64();
        implSquare(jArr, jArrCreateExt64);
        addExt(jArr2, jArrCreateExt64, jArr2);
    }

    public static void squareN(long[] jArr, int i7, long[] jArr2) {
        long[] jArrCreateExt64 = Nat192.createExt64();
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
        return ((int) (jArr[0] ^ (jArr[2] >>> 29))) & 1;
    }
}
