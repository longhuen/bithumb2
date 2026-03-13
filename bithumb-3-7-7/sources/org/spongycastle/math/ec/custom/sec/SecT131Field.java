package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat192;

/* JADX INFO: loaded from: classes6.dex */
public class SecT131Field {
    private static final long M03 = 7;
    private static final long M44 = 17592186044415L;
    private static final long[] ROOT_Z = {2791191049453778211L, 2791191049453778402L, 6};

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
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat192.fromBigInteger64(bigInteger);
        reduce61(jArrFromBigInteger64, 0);
        return jArrFromBigInteger64;
    }

    protected static void implCompactExt(long[] jArr) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        long j11 = jArr[4];
        long j12 = jArr[5];
        jArr[0] = j7 ^ (j8 << 44);
        jArr[1] = (j8 >>> 20) ^ (j9 << 24);
        jArr[2] = ((j9 >>> 40) ^ (j10 << 4)) ^ (j11 << 48);
        jArr[3] = ((j10 >>> 60) ^ (j12 << 28)) ^ (j11 >>> 16);
        jArr[4] = j12 >>> 36;
        jArr[5] = 0;
    }

    protected static void implMultiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = ((jArr[2] << 40) ^ (j8 >>> 24)) & M44;
        long j10 = ((j8 << 20) ^ (j7 >>> 44)) & M44;
        long j11 = j7 & M44;
        long j12 = jArr2[0];
        long j13 = jArr2[1];
        long j14 = ((j13 >>> 24) ^ (jArr2[2] << 40)) & M44;
        long j15 = ((j12 >>> 44) ^ (j13 << 20)) & M44;
        long j16 = j12 & M44;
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
        long j26 = (j22 ^ (j24 << 1)) ^ j23;
        long j27 = jArr4[0];
        long j28 = jArr4[1];
        long j29 = (j28 ^ j27) ^ jArr4[4];
        long j30 = j28 ^ jArr4[5];
        long j31 = jArr4[2];
        long j32 = ((j25 ^ j27) ^ (j31 << 4)) ^ (j31 << 1);
        long j33 = jArr4[3];
        long j34 = (((j29 ^ j26) ^ (j33 << 4)) ^ (j33 << 1)) ^ (j32 >>> 44);
        long j35 = j32 & M44;
        long j36 = (j30 ^ j24) ^ (j34 >>> 44);
        long j37 = (j35 >>> 1) ^ ((j34 & 1) << 43);
        long j38 = ((j34 & M44) >>> 1) ^ ((j36 & 1) << 43);
        long j39 = j37 ^ (j37 << 1);
        long j40 = j39 ^ (j39 << 2);
        long j41 = j40 ^ (j40 << 4);
        long j42 = j41 ^ (j41 << 8);
        long j43 = j42 ^ (j42 << 16);
        long j44 = (j43 ^ (j43 << 32)) & M44;
        long j45 = j38 ^ (j44 >>> 43);
        long j46 = j45 ^ (j45 << 1);
        long j47 = j46 ^ (j46 << 2);
        long j48 = j47 ^ (j47 << 4);
        long j49 = j48 ^ (j48 << 8);
        long j50 = j49 ^ (j49 << 16);
        long j51 = (j50 ^ (j50 << 32)) & M44;
        long j52 = (j51 >>> 43) ^ (j36 >>> 1);
        long j53 = j52 ^ (j52 << 1);
        long j54 = j53 ^ (j53 << 2);
        long j55 = j54 ^ (j54 << 4);
        long j56 = j55 ^ (j55 << 8);
        long j57 = j56 ^ (j56 << 16);
        long j58 = j57 ^ (j57 << 32);
        jArr3[0] = j27;
        jArr3[1] = (j29 ^ j44) ^ j31;
        jArr3[2] = ((j30 ^ j51) ^ j44) ^ j33;
        jArr3[3] = j58 ^ j51;
        jArr3[4] = jArr4[2] ^ j58;
        jArr3[5] = jArr4[3];
        implCompactExt(jArr3);
    }

    protected static void implMulw(long j7, long j8, long[] jArr, int i7) {
        long j9 = j8 << 1;
        long j10 = j9 ^ j8;
        long j11 = j8 << 2;
        long j12 = j10 << 1;
        long[] jArr2 = {0, j8, j9, j10, j11, j11 ^ j8, j12, j12 ^ j8};
        int i8 = (int) j7;
        long j13 = (jArr2[(i8 >>> 6) & 7] << 6) ^ (jArr2[i8 & 7] ^ (jArr2[(i8 >>> 3) & 7] << 3));
        long j14 = 0;
        int i9 = 33;
        do {
            int i10 = (int) (j7 >>> i9);
            long j15 = (jArr2[(i10 >>> 9) & 7] << 9) ^ ((jArr2[i10 & 7] ^ (jArr2[(i10 >>> 3) & 7] << 3)) ^ (jArr2[(i10 >>> 6) & 7] << 6));
            j13 ^= j15 << i9;
            j14 ^= j15 >>> (-i9);
            i9 -= 12;
        } while (i9 > 0);
        jArr[i7] = M44 & j13;
        jArr[i7 + 1] = (j13 >>> 44) ^ (j14 << 20);
    }

    protected static void implSquare(long[] jArr, long[] jArr2) {
        Interleave.expand64To128(jArr[0], jArr2, 0);
        Interleave.expand64To128(jArr[1], jArr2, 2);
        jArr2[4] = ((long) Interleave.expand8to16((int) jArr[2])) & 4294967295L;
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat192.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat192.create64();
        long[] jArrCreate642 = Nat192.create64();
        square(jArr, jArrCreate64);
        multiply(jArrCreate64, jArr, jArrCreate64);
        squareN(jArrCreate64, 2, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        squareN(jArrCreate642, 4, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 8, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        squareN(jArrCreate642, 16, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 32, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        square(jArrCreate642, jArrCreate642);
        multiply(jArrCreate642, jArr, jArrCreate642);
        squareN(jArrCreate642, 65, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        square(jArrCreate64, jArr2);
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
        long j12 = j10 ^ (j11 >>> 59);
        long j13 = j7 ^ ((j12 << 61) ^ (j12 << 63));
        long j14 = (j8 ^ ((j11 << 61) ^ (j11 << 63))) ^ ((((j12 >>> 3) ^ (j12 >>> 1)) ^ j12) ^ (j12 << 5));
        long j15 = (j9 ^ ((((j11 >>> 3) ^ (j11 >>> 1)) ^ j11) ^ (j11 << 5))) ^ (j12 >>> 59);
        long j16 = j15 >>> 3;
        jArr2[0] = (((j13 ^ j16) ^ (j16 << 2)) ^ (j16 << 3)) ^ (j16 << 8);
        jArr2[1] = (j15 >>> 59) ^ j14;
        jArr2[2] = M03 & j15;
    }

    public static void reduce61(long[] jArr, int i7) {
        int i8 = i7 + 2;
        long j7 = jArr[i8];
        long j8 = j7 >>> 3;
        jArr[i7] = ((j8 << 8) ^ (((j8 << 2) ^ j8) ^ (j8 << 3))) ^ jArr[i7];
        int i9 = i7 + 1;
        jArr[i9] = jArr[i9] ^ (j7 >>> 59);
        jArr[i8] = j7 & M03;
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
        long[] jArrCreate64 = Nat.create64(5);
        implSquare(jArr, jArrCreate64);
        reduce(jArrCreate64, jArr2);
    }

    public static void squareAddToExt(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(5);
        implSquare(jArr, jArrCreate64);
        addExt(jArr2, jArrCreate64, jArr2);
    }

    public static void squareN(long[] jArr, int i7, long[] jArr2) {
        long[] jArrCreate64 = Nat.create64(5);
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
        return ((int) ((jArr[0] ^ (jArr[1] >>> 59)) ^ (jArr[2] >>> 1))) & 1;
    }
}
