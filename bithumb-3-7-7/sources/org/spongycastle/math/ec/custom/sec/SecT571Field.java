package org.spongycastle.math.ec.custom.sec;

import java.math.BigInteger;
import org.spongycastle.math.raw.Interleave;
import org.spongycastle.math.raw.Nat;
import org.spongycastle.math.raw.Nat576;

/* JADX INFO: loaded from: classes6.dex */
public class SecT571Field {
    private static final long M59 = 576460752303423487L;
    private static final long RM = -1190112520884487202L;
    private static final long[] ROOT_Z = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    public static void add(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i7 = 0; i7 < 9; i7++) {
            jArr3[i7] = jArr[i7] ^ jArr2[i7];
        }
    }

    private static void addBothTo(long[] jArr, int i7, long[] jArr2, int i8, long[] jArr3, int i9) {
        for (int i10 = 0; i10 < 9; i10++) {
            int i11 = i9 + i10;
            jArr3[i11] = jArr3[i11] ^ (jArr[i7 + i10] ^ jArr2[i8 + i10]);
        }
    }

    public static void addExt(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i7 = 0; i7 < 18; i7++) {
            jArr3[i7] = jArr[i7] ^ jArr2[i7];
        }
    }

    public static void addOne(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0] ^ 1;
        for (int i7 = 1; i7 < 9; i7++) {
            jArr2[i7] = jArr[i7];
        }
    }

    public static long[] fromBigInteger(BigInteger bigInteger) {
        long[] jArrFromBigInteger64 = Nat576.fromBigInteger64(bigInteger);
        reduce5(jArrFromBigInteger64, 0);
        return jArrFromBigInteger64;
    }

    protected static void implMultiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[144];
        System.arraycopy(jArr2, 0, jArr4, 9, 9);
        int i7 = 7;
        int i8 = 0;
        while (i7 > 0) {
            int i9 = i8 + 18;
            Nat.shiftUpBit64(9, jArr4, i9 >>> 1, 0L, jArr4, i9);
            reduce5(jArr4, i9);
            add(jArr4, 9, jArr4, i9, jArr4, i8 + 27);
            i7--;
            i8 = i9;
        }
        long[] jArr5 = new long[144];
        Nat.shiftUpBits64(144, jArr4, 0, 4, 0L, jArr5, 0);
        for (int i10 = 56; i10 >= 0; i10 -= 8) {
            for (int i11 = 1; i11 < 9; i11 += 2) {
                int i12 = (int) (jArr[i11] >>> i10);
                addBothTo(jArr4, (i12 & 15) * 9, jArr5, ((i12 >>> 4) & 15) * 9, jArr3, i11 - 1);
            }
            Nat.shiftUpBits64(16, jArr3, 0, 8, 0L);
        }
        for (int i13 = 56; i13 >= 0; i13 -= 8) {
            for (int i14 = 0; i14 < 9; i14 += 2) {
                int i15 = (int) (jArr[i14] >>> i13);
                addBothTo(jArr4, (i15 & 15) * 9, jArr5, ((i15 >>> 4) & 15) * 9, jArr3, i14);
            }
            if (i13 > 0) {
                Nat.shiftUpBits64(18, jArr3, 0, 8, 0L);
            }
        }
    }

    protected static void implMulwAcc(long[] jArr, long j7, long[] jArr2, int i7) {
        long[] jArr3 = new long[32];
        jArr3[1] = j7;
        for (int i8 = 2; i8 < 32; i8 += 2) {
            long j8 = jArr3[i8 >>> 1] << 1;
            jArr3[i8] = j8;
            jArr3[i8 + 1] = j8 ^ j7;
        }
        long j9 = 0;
        int i9 = 0;
        while (i9 < 9) {
            long j10 = jArr[i9];
            long j11 = j9 ^ jArr3[((int) j10) & 31];
            int i10 = 60;
            long j12 = 0;
            do {
                long j13 = jArr3[((int) (j10 >>> i10)) & 31];
                j11 ^= j13 << i10;
                j12 ^= j13 >>> (-i10);
                i10 -= 5;
            } while (i10 > 0);
            for (int i11 = 0; i11 < 4; i11++) {
                j10 = (j10 & RM) >>> 1;
                j12 ^= ((j7 << i11) >> 63) & j10;
            }
            int i12 = i7 + i9;
            jArr2[i12] = j11 ^ jArr2[i12];
            i9++;
            j9 = j12;
        }
        int i13 = i7 + 9;
        jArr2[i13] = jArr2[i13] ^ j9;
    }

    protected static void implSquare(long[] jArr, long[] jArr2) {
        for (int i7 = 0; i7 < 9; i7++) {
            Interleave.expand64To128(jArr[i7], jArr2, i7 << 1);
        }
    }

    public static void invert(long[] jArr, long[] jArr2) {
        if (Nat576.isZero64(jArr)) {
            throw new IllegalStateException();
        }
        long[] jArrCreate64 = Nat576.create64();
        long[] jArrCreate642 = Nat576.create64();
        long[] jArrCreate643 = Nat576.create64();
        square(jArr, jArrCreate643);
        square(jArrCreate643, jArrCreate64);
        square(jArrCreate64, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 2, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        multiply(jArrCreate64, jArrCreate643, jArrCreate64);
        squareN(jArrCreate64, 5, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 5, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 15, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate643);
        squareN(jArrCreate643, 30, jArrCreate64);
        squareN(jArrCreate64, 30, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 60, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 60, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate64, 180, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        squareN(jArrCreate642, 180, jArrCreate642);
        multiply(jArrCreate64, jArrCreate642, jArrCreate64);
        multiply(jArrCreate64, jArrCreate643, jArr2);
    }

    public static void multiply(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat576.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr3);
    }

    public static void multiplyAddToExt(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArrCreateExt64 = Nat576.createExt64();
        implMultiply(jArr, jArr2, jArrCreateExt64);
        addExt(jArr3, jArrCreateExt64, jArr3);
    }

    public static void reduce(long[] jArr, long[] jArr2) {
        long j7 = jArr[9];
        long j8 = jArr[17];
        long j9 = (((j7 ^ (j8 >>> 59)) ^ (j8 >>> 57)) ^ (j8 >>> 54)) ^ (j8 >>> 49);
        long j10 = (j8 << 15) ^ (((jArr[8] ^ (j8 << 5)) ^ (j8 << 7)) ^ (j8 << 10));
        for (int i7 = 16; i7 >= 10; i7--) {
            long j11 = jArr[i7];
            jArr2[i7 - 8] = (((j10 ^ (j11 >>> 59)) ^ (j11 >>> 57)) ^ (j11 >>> 54)) ^ (j11 >>> 49);
            j10 = (((jArr[i7 - 9] ^ (j11 << 5)) ^ (j11 << 7)) ^ (j11 << 10)) ^ (j11 << 15);
        }
        jArr2[1] = (((j10 ^ (j9 >>> 59)) ^ (j9 >>> 57)) ^ (j9 >>> 54)) ^ (j9 >>> 49);
        long j12 = (j9 << 15) ^ (((jArr[0] ^ (j9 << 5)) ^ (j9 << 7)) ^ (j9 << 10));
        long j13 = jArr2[8];
        long j14 = j13 >>> 59;
        jArr2[0] = (((j12 ^ j14) ^ (j14 << 2)) ^ (j14 << 5)) ^ (j14 << 10);
        jArr2[8] = M59 & j13;
    }

    public static void reduce5(long[] jArr, int i7) {
        int i8 = i7 + 8;
        long j7 = jArr[i8];
        long j8 = j7 >>> 59;
        jArr[i7] = ((j8 << 10) ^ (((j8 << 2) ^ j8) ^ (j8 << 5))) ^ jArr[i7];
        jArr[i8] = j7 & M59;
    }

    public static void sqrt(long[] jArr, long[] jArr2) {
        long[] jArrCreate64 = Nat576.create64();
        long[] jArrCreate642 = Nat576.create64();
        int i7 = 0;
        for (int i8 = 0; i8 < 4; i8++) {
            int i9 = i7 + 1;
            long jUnshuffle = Interleave.unshuffle(jArr[i7]);
            i7 += 2;
            long jUnshuffle2 = Interleave.unshuffle(jArr[i9]);
            jArrCreate64[i8] = (4294967295L & jUnshuffle) | (jUnshuffle2 << 32);
            jArrCreate642[i8] = (jUnshuffle >>> 32) | ((-4294967296L) & jUnshuffle2);
        }
        long jUnshuffle3 = Interleave.unshuffle(jArr[i7]);
        jArrCreate64[4] = 4294967295L & jUnshuffle3;
        jArrCreate642[4] = jUnshuffle3 >>> 32;
        multiply(jArrCreate642, ROOT_Z, jArr2);
        add(jArr2, jArrCreate64, jArr2);
    }

    public static void square(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat576.createExt64();
        implSquare(jArr, jArrCreateExt64);
        reduce(jArrCreateExt64, jArr2);
    }

    public static void squareAddToExt(long[] jArr, long[] jArr2) {
        long[] jArrCreateExt64 = Nat576.createExt64();
        implSquare(jArr, jArrCreateExt64);
        addExt(jArr2, jArrCreateExt64, jArr2);
    }

    public static void squareN(long[] jArr, int i7, long[] jArr2) {
        long[] jArrCreateExt64 = Nat576.createExt64();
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
        long j7 = jArr[0];
        long j8 = jArr[8];
        return ((int) ((j7 ^ (j8 >>> 49)) ^ (j8 >>> 57))) & 1;
    }

    private static void add(long[] jArr, int i7, long[] jArr2, int i8, long[] jArr3, int i9) {
        for (int i10 = 0; i10 < 9; i10++) {
            jArr3[i9 + i10] = jArr[i7 + i10] ^ jArr2[i8 + i10];
        }
    }
}
