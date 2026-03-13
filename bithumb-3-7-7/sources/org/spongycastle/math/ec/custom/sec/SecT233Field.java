package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.crypto.tls.CipherSuite;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat256;

/* JADX INFO: loaded from: classes6.dex */
public class SecT233Field {
    private static final long M41 = 2199023255551L;
    private static final long M59 = 576460752303423487L;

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
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat256.fromBigInteger64(bigInteger);
        reduce23(jArrFromBigInteger64, 0);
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
        jArr[0] = j7 ^ (j8 << 59);
        jArr[1] = (j8 >>> 5) ^ (j9 << 54);
        jArr[2] = (j9 >>> 10) ^ (j10 << 49);
        jArr[3] = (j10 >>> 15) ^ (j11 << 44);
        jArr[4] = (j11 >>> 20) ^ (j12 << 39);
        jArr[5] = (j12 >>> 25) ^ (j13 << 34);
        jArr[6] = (j13 >>> 30) ^ (j14 << 29);
        jArr[7] = j14 >>> 35;
    }

    protected static void implExpand(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = jArr[2];
        long j10 = jArr[3];
        jArr2[0] = j7 & M59;
        jArr2[1] = ((j7 >>> 59) ^ (j8 << 5)) & M59;
        jArr2[2] = ((j8 >>> 54) ^ (j9 << 10)) & M59;
        jArr2[3] = (j9 >>> 49) ^ (j10 << 15);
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
        long j9 = j8 << 1;
        long j10 = j9 ^ j8;
        long j11 = j8 << 2;
        long j12 = j10 << 1;
        long[] jArr2 = {0, j8, j9, j10, j11, j11 ^ j8, j12, j12 ^ j8};
        int i8 = (int) j7;
        long j13 = (jArr2[(i8 >>> 3) & 7] << 3) ^ jArr2[i8 & 7];
        long j14 = 0;
        int i9 = 54;
        do {
            int i10 = (int) (j7 >>> i9);
            long j15 = (jArr2[(i10 >>> 3) & 7] << 3) ^ jArr2[i10 & 7];
            j13 ^= j15 << i9;
            j14 ^= j15 >>> (-i9);
            i9 -= 6;
        } while (i9 > 0);
        jArr[i7] = jArr[i7] ^ (M59 & j13);
        int i11 = i7 + 1;
        jArr[i11] = jArr[i11] ^ ((j13 >>> 59) ^ (j14 << 5));
    }

    protected static void implSquare(long[] jArr, long[] jArr2) {
        Interleave.expand64To128(jArr[0], jArr2, 0);
        Interleave.expand64To128(jArr[1], jArr2, 2);
        Interleave.expand64To128(jArr[2], jArr2, 4);
        long j7 = jArr[3];
        jArr2[6] = Interleave.expand32to64((int) j7);
        jArr2[7] = ((long) Interleave.expand16to32((int) (j7 >>> 32))) & 4294967295L;
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat256.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat256.create64();
        long[] jArrCreate642 = Nat256.create64();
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
        square(jArrCreate642, jArrCreate642);
        multiply(jArrCreate642, jArr, jArrCreate642);
        squareN(jArrCreate642, 29, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 58, jArrCreate642);
        multiply(jArrCreate642, jArrCreate64, jArrCreate642);
        squareN(jArrCreate642, 116, jArrCreate64);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        square(jArrCreate64, jArr2);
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
        long j14 = jArr[7];
        long j15 = j12 ^ (j14 >>> 31);
        long j16 = (j11 ^ ((j14 >>> 41) ^ (j14 << 33))) ^ (j13 >>> 31);
        long j17 = ((j10 ^ (j14 << 23)) ^ ((j13 >>> 41) ^ (j13 << 33))) ^ (j15 >>> 31);
        long j18 = j7 ^ (j16 << 23);
        long j19 = (j8 ^ (j15 << 23)) ^ ((j16 >>> 41) ^ (j16 << 33));
        long j20 = ((j9 ^ (j13 << 23)) ^ ((j15 >>> 41) ^ (j15 << 33))) ^ (j16 >>> 31);
        long j21 = j17 >>> 41;
        jArr2[0] = j18 ^ j21;
        jArr2[1] = (j21 << 10) ^ j19;
        jArr2[2] = j20;
        jArr2[3] = M41 & j17;
    }

    public static void reduce23(long[] jArr, int i7) {
        int i8 = i7 + 3;
        long j7 = jArr[i8];
        long j8 = j7 >>> 41;
        jArr[i7] = jArr[i7] ^ j8;
        int i9 = i7 + 1;
        jArr[i9] = (j8 << 10) ^ jArr[i9];
        jArr[i8] = j7 & M41;
    }

    public static void sqrt(long[] jArr, long[] jArr2) {
        long jUnshuffle = Interleave.unshuffle(jArr[0]);
        long jUnshuffle2 = Interleave.unshuffle(jArr[1]);
        long j7 = (jUnshuffle & 4294967295L) | (jUnshuffle2 << 32);
        long j8 = (jUnshuffle >>> 32) | (jUnshuffle2 & (-4294967296L));
        long jUnshuffle3 = Interleave.unshuffle(jArr[2]);
        long jUnshuffle4 = Interleave.unshuffle(jArr[3]);
        long j9 = (4294967295L & jUnshuffle3) | (jUnshuffle4 << 32);
        long j10 = (jUnshuffle3 >>> 32) | ((-4294967296L) & jUnshuffle4);
        long j11 = j10 >>> 27;
        long j12 = j10 ^ ((j8 >>> 27) | (j10 << 37));
        long j13 = j8 ^ (j8 << 37);
        long[] jArrCreateExt64 = Nat256.createExt64();
        int[] iArr = {32, 117, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_128_CBC_SHA256};
        for (int i7 = 0; i7 < 3; i7++) {
            int i8 = iArr[i7];
            int i9 = i8 >>> 6;
            int i10 = i8 & 63;
            jArrCreateExt64[i9] = jArrCreateExt64[i9] ^ (j13 << i10);
            int i11 = i9 + 1;
            int i12 = -i10;
            jArrCreateExt64[i11] = jArrCreateExt64[i11] ^ ((j12 << i10) | (j13 >>> i12));
            int i13 = i9 + 2;
            jArrCreateExt64[i13] = jArrCreateExt64[i13] ^ ((j11 << i10) | (j12 >>> i12));
            int i14 = i9 + 3;
            jArrCreateExt64[i14] = jArrCreateExt64[i14] ^ (j11 >>> i12);
        }
        reduce(jArrCreateExt64, jArr2);
        jArr2[0] = jArr2[0] ^ j7;
        jArr2[1] = jArr2[1] ^ j9;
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
        return ((int) (jArr[0] ^ (jArr[2] >>> 31))) & 1;
    }
}
