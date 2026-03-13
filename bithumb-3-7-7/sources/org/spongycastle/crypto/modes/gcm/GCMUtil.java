package org.spongycastle.crypto.modes.gcm;

import kotlin.jvm.internal.C7394o;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public abstract class GCMUtil {

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    private static final int f154336E1 = -520093696;
    private static final long E1L = -2233785415175766016L;
    private static final int[] LOOKUP = generateLookup();

    public static byte[] asBytes(int[] iArr) {
        byte[] bArr = new byte[16];
        Pack.intToBigEndian(iArr, bArr, 0);
        return bArr;
    }

    public static int[] asInts(byte[] bArr) {
        int[] iArr = new int[4];
        Pack.bigEndianToInt(bArr, 0, iArr);
        return iArr;
    }

    public static long[] asLongs(byte[] bArr) {
        long[] jArr = new long[2];
        Pack.bigEndianToLong(bArr, 0, jArr);
        return jArr;
    }

    private static int[] generateLookup() {
        int[] iArr = new int[256];
        for (int i7 = 0; i7 < 256; i7++) {
            int i8 = 0;
            for (int i9 = 7; i9 >= 0; i9--) {
                if (((1 << i9) & i7) != 0) {
                    i8 ^= f154336E1 >>> (7 - i9);
                }
            }
            iArr[i7] = i8;
        }
        return iArr;
    }

    public static void multiply(byte[] bArr, byte[] bArr2) {
        int[] iArrAsInts = asInts(bArr);
        multiply(iArrAsInts, asInts(bArr2));
        asBytes(iArrAsInts, bArr);
    }

    public static void multiplyP(int[] iArr) {
        int iShiftRight = shiftRight(iArr) >> 8;
        iArr[0] = (iShiftRight & f154336E1) ^ iArr[0];
    }

    public static void multiplyP8(int[] iArr) {
        int iShiftRightN = shiftRightN(iArr, 8);
        iArr[0] = LOOKUP[iShiftRightN >>> 24] ^ iArr[0];
    }

    public static byte[] oneAsBytes() {
        byte[] bArr = new byte[16];
        bArr[0] = C7394o.f140444b;
        return bArr;
    }

    public static int[] oneAsInts() {
        int[] iArr = new int[4];
        iArr[0] = Integer.MIN_VALUE;
        return iArr;
    }

    public static long[] oneAsLongs() {
        return new long[]{Long.MIN_VALUE, 0};
    }

    static int shiftRight(int[] iArr) {
        int i7 = iArr[0];
        iArr[0] = i7 >>> 1;
        int i8 = iArr[1];
        iArr[1] = (i7 << 31) | (i8 >>> 1);
        int i9 = i8 << 31;
        int i10 = iArr[2];
        iArr[2] = i9 | (i10 >>> 1);
        int i11 = i10 << 31;
        int i12 = iArr[3];
        iArr[3] = i11 | (i12 >>> 1);
        return i12 << 31;
    }

    static int shiftRightN(int[] iArr, int i7) {
        int i8 = iArr[0];
        int i9 = 32 - i7;
        iArr[0] = i8 >>> i7;
        int i10 = iArr[1];
        iArr[1] = (i8 << i9) | (i10 >>> i7);
        int i11 = i10 << i9;
        int i12 = iArr[2];
        iArr[2] = i11 | (i12 >>> i7);
        int i13 = i12 << i9;
        int i14 = iArr[3];
        iArr[3] = (i14 >>> i7) | i13;
        return i14 << i9;
    }

    public static void xor(byte[] bArr, byte[] bArr2) {
        int i7 = 0;
        do {
            bArr[i7] = (byte) (bArr[i7] ^ bArr2[i7]);
            int i8 = i7 + 1;
            bArr[i8] = (byte) (bArr[i8] ^ bArr2[i8]);
            int i9 = i7 + 2;
            bArr[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
            int i10 = i7 + 3;
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
            i7 += 4;
        } while (i7 < 16);
    }

    public static void asBytes(int[] iArr, byte[] bArr) {
        Pack.intToBigEndian(iArr, bArr, 0);
    }

    public static void asInts(byte[] bArr, int[] iArr) {
        Pack.bigEndianToInt(bArr, 0, iArr);
    }

    public static void asLongs(byte[] bArr, long[] jArr) {
        Pack.bigEndianToLong(bArr, 0, jArr);
    }

    public static void multiplyP(int[] iArr, int[] iArr2) {
        int iShiftRight = shiftRight(iArr, iArr2) >> 8;
        iArr2[0] = (iShiftRight & f154336E1) ^ iArr2[0];
    }

    public static void multiplyP8(int[] iArr, int[] iArr2) {
        int iShiftRightN = shiftRightN(iArr, 8, iArr2);
        iArr2[0] = LOOKUP[iShiftRightN >>> 24] ^ iArr2[0];
    }

    public static byte[] asBytes(long[] jArr) {
        byte[] bArr = new byte[16];
        Pack.longToBigEndian(jArr, bArr, 0);
        return bArr;
    }

    public static void multiply(int[] iArr, int[] iArr2) {
        int i7 = iArr[0];
        int i8 = iArr[1];
        int i9 = iArr[2];
        int i10 = iArr[3];
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < 4; i15++) {
            int i16 = iArr2[i15];
            for (int i17 = 0; i17 < 32; i17++) {
                int i18 = i16 >> 31;
                i16 <<= 1;
                i11 ^= i7 & i18;
                i12 ^= i8 & i18;
                i13 ^= i9 & i18;
                i14 ^= i18 & i10;
                int i19 = (i10 << 31) >> 8;
                i10 = (i10 >>> 1) | (i9 << 31);
                i9 = (i9 >>> 1) | (i8 << 31);
                i8 = (i8 >>> 1) | (i7 << 31);
                i7 = (i7 >>> 1) ^ (i19 & f154336E1);
            }
        }
        iArr[0] = i11;
        iArr[1] = i12;
        iArr[2] = i13;
        iArr[3] = i14;
    }

    public static void xor(byte[] bArr, byte[] bArr2, int i7, int i8) {
        while (true) {
            i8--;
            if (i8 < 0) {
                return;
            } else {
                bArr[i8] = (byte) (bArr[i8] ^ bArr2[i7 + i8]);
            }
        }
    }

    public static void asBytes(long[] jArr, byte[] bArr) {
        Pack.longToBigEndian(jArr, bArr, 0);
    }

    public static void xor(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int i7 = 0;
        do {
            bArr3[i7] = (byte) (bArr[i7] ^ bArr2[i7]);
            int i8 = i7 + 1;
            bArr3[i8] = (byte) (bArr[i8] ^ bArr2[i8]);
            int i9 = i7 + 2;
            bArr3[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
            int i10 = i7 + 3;
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
            i7 += 4;
        } while (i7 < 16);
    }

    static int shiftRight(int[] iArr, int[] iArr2) {
        int i7 = iArr[0];
        iArr2[0] = i7 >>> 1;
        int i8 = iArr[1];
        iArr2[1] = (i7 << 31) | (i8 >>> 1);
        int i9 = i8 << 31;
        int i10 = iArr[2];
        iArr2[2] = i9 | (i10 >>> 1);
        int i11 = iArr[3];
        iArr2[3] = (i10 << 31) | (i11 >>> 1);
        return i11 << 31;
    }

    static int shiftRightN(int[] iArr, int i7, int[] iArr2) {
        int i8 = iArr[0];
        int i9 = 32 - i7;
        iArr2[0] = i8 >>> i7;
        int i10 = iArr[1];
        iArr2[1] = (i8 << i9) | (i10 >>> i7);
        int i11 = i10 << i9;
        int i12 = iArr[2];
        iArr2[2] = i11 | (i12 >>> i7);
        int i13 = iArr[3];
        iArr2[3] = (i13 >>> i7) | (i12 << i9);
        return i13 << i9;
    }

    public static void xor(int[] iArr, int[] iArr2) {
        iArr[0] = iArr[0] ^ iArr2[0];
        iArr[1] = iArr[1] ^ iArr2[1];
        iArr[2] = iArr[2] ^ iArr2[2];
        iArr[3] = iArr2[3] ^ iArr[3];
    }

    public static void multiply(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        long j8 = jArr[1];
        long j9 = 0;
        long j10 = 0;
        for (int i7 = 0; i7 < 2; i7++) {
            long j11 = jArr2[i7];
            for (int i8 = 0; i8 < 64; i8++) {
                long j12 = j11 >> 63;
                j11 <<= 1;
                j9 ^= j7 & j12;
                j10 ^= j12 & j8;
                long j13 = (j8 << 63) >> 8;
                j8 = (j8 >>> 1) | (j7 << 63);
                j7 = (j7 >>> 1) ^ (j13 & E1L);
            }
        }
        jArr[0] = j9;
        jArr[1] = j10;
    }

    public static void xor(int[] iArr, int[] iArr2, int[] iArr3) {
        iArr3[0] = iArr[0] ^ iArr2[0];
        iArr3[1] = iArr[1] ^ iArr2[1];
        iArr3[2] = iArr[2] ^ iArr2[2];
        iArr3[3] = iArr[3] ^ iArr2[3];
    }

    static long shiftRight(long[] jArr) {
        long j7 = jArr[0];
        jArr[0] = j7 >>> 1;
        long j8 = jArr[1];
        jArr[1] = (j7 << 63) | (j8 >>> 1);
        return j8 << 63;
    }

    public static void xor(long[] jArr, long[] jArr2) {
        jArr[0] = jArr[0] ^ jArr2[0];
        jArr[1] = jArr[1] ^ jArr2[1];
    }

    public static void xor(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr2[1] ^ jArr[1];
    }

    static long shiftRight(long[] jArr, long[] jArr2) {
        long j7 = jArr[0];
        jArr2[0] = j7 >>> 1;
        long j8 = jArr[1];
        jArr2[1] = (j7 << 63) | (j8 >>> 1);
        return j8 << 63;
    }
}
