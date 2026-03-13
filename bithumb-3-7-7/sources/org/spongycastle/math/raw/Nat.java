package org.spongycastle.math.raw;

import java.math.BigInteger;
import org.spongycastle.util.Pack;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Nat {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private static final long f154559M = 4294967295L;

    public static int add(int i7, int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            long j8 = j7 + (((long) iArr[i8]) & f154559M) + (f154559M & ((long) iArr2[i8]));
            iArr3[i8] = (int) j8;
            j7 = j8 >>> 32;
        }
        return (int) j7;
    }

    public static int add33At(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) iArr[i9]) & f154559M) + (((long) i8) & f154559M);
        iArr[i9] = (int) j7;
        int i10 = i9 + 1;
        long j8 = (j7 >>> 32) + (f154559M & ((long) iArr[i10])) + 1;
        iArr[i10] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i9 + 2);
    }

    public static int add33To(int i7, int i8, int[] iArr) {
        long j7 = (((long) iArr[0]) & f154559M) + (((long) i8) & f154559M);
        iArr[0] = (int) j7;
        long j8 = (j7 >>> 32) + (f154559M & ((long) iArr[1])) + 1;
        iArr[1] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, 2);
    }

    public static int addBothTo(int i7, int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            long j8 = j7 + (((long) iArr[i8]) & f154559M) + (((long) iArr2[i8]) & f154559M) + (f154559M & ((long) iArr3[i8]));
            iArr3[i8] = (int) j8;
            j7 = j8 >>> 32;
        }
        return (int) j7;
    }

    public static int addDWordAt(int i7, long j7, int[] iArr, int i8) {
        long j8 = (((long) iArr[i8]) & f154559M) + (j7 & f154559M);
        iArr[i8] = (int) j8;
        int i9 = i8 + 1;
        long j9 = (j8 >>> 32) + (f154559M & ((long) iArr[i9])) + (j7 >>> 32);
        iArr[i9] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i8 + 2);
    }

    public static int addDWordTo(int i7, long j7, int[] iArr) {
        long j8 = (((long) iArr[0]) & f154559M) + (j7 & f154559M);
        iArr[0] = (int) j8;
        long j9 = (j8 >>> 32) + (f154559M & ((long) iArr[1])) + (j7 >>> 32);
        iArr[1] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, 2);
    }

    public static int addTo(int i7, int[] iArr, int[] iArr2) {
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            long j8 = j7 + (((long) iArr[i8]) & f154559M) + (f154559M & ((long) iArr2[i8]));
            iArr2[i8] = (int) j8;
            j7 = j8 >>> 32;
        }
        return (int) j7;
    }

    public static int addWordAt(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) i8) & f154559M) + (f154559M & ((long) iArr[i9]));
        iArr[i9] = (int) j7;
        if ((j7 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i9 + 1);
    }

    public static int addWordTo(int i7, int i8, int[] iArr) {
        long j7 = (((long) i8) & f154559M) + (f154559M & ((long) iArr[0]));
        iArr[0] = (int) j7;
        if ((j7 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, 1);
    }

    public static int[] copy(int i7, int[] iArr) {
        int[] iArr2 = new int[i7];
        System.arraycopy(iArr, 0, iArr2, 0, i7);
        return iArr2;
    }

    public static int[] create(int i7) {
        return new int[i7];
    }

    public static long[] create64(int i7) {
        return new long[i7];
    }

    public static int dec(int i7, int[] iArr) {
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = iArr[i8] - 1;
            iArr[i8] = i9;
            if (i9 != -1) {
                return 0;
            }
        }
        return -1;
    }

    public static int decAt(int i7, int[] iArr, int i8) {
        while (i8 < i7) {
            int i9 = iArr[i8] - 1;
            iArr[i8] = i9;
            if (i9 != -1) {
                return 0;
            }
            i8++;
        }
        return -1;
    }

    public static boolean eq(int i7, int[] iArr, int[] iArr2) {
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            if (iArr[i8] != iArr2[i8]) {
                return false;
            }
        }
        return true;
    }

    public static int[] fromBigInteger(int i7, BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > i7) {
            throw new IllegalArgumentException();
        }
        int[] iArrCreate = create((i7 + 31) >> 5);
        int i8 = 0;
        while (bigInteger.signum() != 0) {
            iArrCreate[i8] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i8++;
        }
        return iArrCreate;
    }

    public static int getBit(int[] iArr, int i7) {
        int i8;
        if (i7 == 0) {
            i8 = iArr[0];
        } else {
            int i9 = i7 >> 5;
            if (i9 < 0 || i9 >= iArr.length) {
                return 0;
            }
            i8 = iArr[i9] >>> (i7 & 31);
        }
        return i8 & 1;
    }

    public static boolean gte(int i7, int[] iArr, int[] iArr2) {
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            int i9 = iArr[i8] ^ Integer.MIN_VALUE;
            int i10 = Integer.MIN_VALUE ^ iArr2[i8];
            if (i9 < i10) {
                return false;
            }
            if (i9 > i10) {
                return true;
            }
        }
        return true;
    }

    public static int inc(int i7, int[] iArr) {
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = iArr[i8] + 1;
            iArr[i8] = i9;
            if (i9 != 0) {
                return 0;
            }
        }
        return 1;
    }

    public static int incAt(int i7, int[] iArr, int i8) {
        while (i8 < i7) {
            int i9 = iArr[i8] + 1;
            iArr[i8] = i9;
            if (i9 != 0) {
                return 0;
            }
            i8++;
        }
        return 1;
    }

    public static boolean isOne(int i7, int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i8 = 1; i8 < i7; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isZero(int i7, int[] iArr) {
        for (int i8 = 0; i8 < i7; i8++) {
            if (iArr[i8] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void mul(int i7, int[] iArr, int[] iArr2, int[] iArr3) {
        iArr3[i7] = mulWord(i7, iArr[0], iArr2, iArr3);
        for (int i8 = 1; i8 < i7; i8++) {
            iArr3[i8 + i7] = mulWordAddTo(i7, iArr[i8], iArr2, 0, iArr3, i8);
        }
    }

    public static int mul31BothAdd(int i7, int i8, int[] iArr, int i9, int[] iArr2, int[] iArr3, int i10) {
        long j7 = ((long) i8) & f154559M;
        long j8 = ((long) i9) & f154559M;
        long j9 = 0;
        int i11 = 0;
        do {
            int i12 = i10 + i11;
            long j10 = j9 + ((((long) iArr[i11]) & f154559M) * j7) + ((((long) iArr2[i11]) & f154559M) * j8) + (((long) iArr3[i12]) & f154559M);
            iArr3[i12] = (int) j10;
            j9 = j10 >>> 32;
            i11++;
        } while (i11 < i7);
        return (int) j9;
    }

    public static int mulAddTo(int i7, int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = i8 + i7;
            long jMulWordAddTo = (((long) mulWordAddTo(i7, iArr[i8], iArr2, 0, iArr3, i8)) & f154559M) + j7 + (f154559M & ((long) iArr3[i9]));
            iArr3[i9] = (int) jMulWordAddTo;
            j7 = jMulWordAddTo >>> 32;
        }
        return (int) j7;
    }

    public static int mulWord(int i7, int i8, int[] iArr, int[] iArr2) {
        long j7 = ((long) i8) & f154559M;
        long j8 = 0;
        int i9 = 0;
        do {
            long j9 = j8 + ((((long) iArr[i9]) & f154559M) * j7);
            iArr2[i9] = (int) j9;
            j8 = j9 >>> 32;
            i9++;
        } while (i9 < i7);
        return (int) j8;
    }

    public static int mulWordAddTo(int i7, int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        long j7 = ((long) i8) & f154559M;
        long j8 = 0;
        int i11 = 0;
        do {
            int i12 = i10 + i11;
            long j9 = j8 + ((((long) iArr[i9 + i11]) & f154559M) * j7) + (((long) iArr2[i12]) & f154559M);
            iArr2[i12] = (int) j9;
            j8 = j9 >>> 32;
            i11++;
        } while (i11 < i7);
        return (int) j8;
    }

    public static int mulWordDwordAddAt(int i7, int i8, long j7, int[] iArr, int i9) {
        long j8 = ((long) i8) & f154559M;
        long j9 = ((j7 & f154559M) * j8) + (((long) iArr[i9]) & f154559M);
        iArr[i9] = (int) j9;
        long j10 = j8 * (j7 >>> 32);
        int i10 = i9 + 1;
        long j11 = (j9 >>> 32) + j10 + (((long) iArr[i10]) & f154559M);
        iArr[i10] = (int) j11;
        int i11 = i9 + 2;
        long j12 = (j11 >>> 32) + (((long) iArr[i11]) & f154559M);
        iArr[i11] = (int) j12;
        if ((j12 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i9 + 3);
    }

    public static int shiftDownBit(int i7, int[] iArr, int i8) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i8 << 31;
            }
            int i9 = iArr[i7];
            iArr[i7] = (i8 << 31) | (i9 >>> 1);
            i8 = i9;
        }
    }

    public static int shiftDownBits(int i7, int[] iArr, int i8, int i9) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i9 << (-i8);
            }
            int i10 = iArr[i7];
            iArr[i7] = (i9 << (-i8)) | (i10 >>> i8);
            i9 = i10;
        }
    }

    public static int shiftDownWord(int i7, int[] iArr, int i8) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i8;
            }
            int i9 = iArr[i7];
            iArr[i7] = i8;
            i8 = i9;
        }
    }

    public static int shiftUpBit(int i7, int[] iArr, int i8) {
        int i9 = 0;
        while (i9 < i7) {
            int i10 = iArr[i9];
            iArr[i9] = (i8 >>> 31) | (i10 << 1);
            i9++;
            i8 = i10;
        }
        return i8 >>> 31;
    }

    public static long shiftUpBit64(int i7, long[] jArr, int i8, long j7, long[] jArr2, int i9) {
        int i10 = 0;
        while (i10 < i7) {
            long j8 = jArr[i8 + i10];
            jArr2[i9 + i10] = (j7 >>> 63) | (j8 << 1);
            i10++;
            j7 = j8;
        }
        return j7 >>> 63;
    }

    public static int shiftUpBits(int i7, int[] iArr, int i8, int i9) {
        int i10 = 0;
        while (i10 < i7) {
            int i11 = iArr[i10];
            iArr[i10] = (i9 >>> (-i8)) | (i11 << i8);
            i10++;
            i9 = i11;
        }
        return i9 >>> (-i8);
    }

    public static long shiftUpBits64(int i7, long[] jArr, int i8, int i9, long j7) {
        int i10 = 0;
        while (i10 < i7) {
            int i11 = i8 + i10;
            long j8 = jArr[i11];
            jArr[i11] = (j7 >>> (-i9)) | (j8 << i9);
            i10++;
            j7 = j8;
        }
        return j7 >>> (-i9);
    }

    public static void square(int i7, int[] iArr, int[] iArr2) {
        int i8;
        int i9 = i7 << 1;
        int i10 = 0;
        int i11 = i7;
        int i12 = i9;
        while (true) {
            i11--;
            long j7 = ((long) iArr[i11]) & f154559M;
            long j8 = j7 * j7;
            iArr2[i12 - 1] = (i10 << 31) | ((int) (j8 >>> 33));
            i12 -= 2;
            iArr2[i12] = (int) (j8 >>> 1);
            int i13 = (int) j8;
            if (i11 <= 0) {
                break;
            } else {
                i10 = i13;
            }
        }
        for (i8 = 1; i8 < i7; i8++) {
            addWordAt(i9, squareWordAdd(iArr, i8, iArr2), iArr2, i8 << 1);
        }
        shiftUpBit(i9, iArr2, iArr[0] << 31);
    }

    public static int squareWordAdd(int[] iArr, int i7, int[] iArr2) {
        long j7 = ((long) iArr[i7]) & f154559M;
        long j8 = 0;
        int i8 = 0;
        do {
            int i9 = i7 + i8;
            long j9 = j8 + ((((long) iArr[i8]) & f154559M) * j7) + (((long) iArr2[i9]) & f154559M);
            iArr2[i9] = (int) j9;
            j8 = j9 >>> 32;
            i8++;
        } while (i8 < i7);
        return (int) j8;
    }

    public static int sub(int i7, int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            long j8 = j7 + ((((long) iArr[i8]) & f154559M) - (f154559M & ((long) iArr2[i8])));
            iArr3[i8] = (int) j8;
            j7 = j8 >> 32;
        }
        return (int) j7;
    }

    public static int sub33At(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) iArr[i9]) & f154559M) - (((long) i8) & f154559M);
        iArr[i9] = (int) j7;
        int i10 = i9 + 1;
        long j8 = (j7 >> 32) + ((f154559M & ((long) iArr[i10])) - 1);
        iArr[i10] = (int) j8;
        if ((j8 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i9 + 2);
    }

    public static int sub33From(int i7, int i8, int[] iArr) {
        long j7 = (((long) iArr[0]) & f154559M) - (((long) i8) & f154559M);
        iArr[0] = (int) j7;
        long j8 = (j7 >> 32) + ((f154559M & ((long) iArr[1])) - 1);
        iArr[1] = (int) j8;
        if ((j8 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, 2);
    }

    public static int subBothFrom(int i7, int[] iArr, int[] iArr2, int[] iArr3) {
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            long j8 = j7 + (((((long) iArr3[i8]) & f154559M) - (((long) iArr[i8]) & f154559M)) - (f154559M & ((long) iArr2[i8])));
            iArr3[i8] = (int) j8;
            j7 = j8 >> 32;
        }
        return (int) j7;
    }

    public static int subDWordAt(int i7, long j7, int[] iArr, int i8) {
        long j8 = (((long) iArr[i8]) & f154559M) - (j7 & f154559M);
        iArr[i8] = (int) j8;
        int i9 = i8 + 1;
        long j9 = (j8 >> 32) + ((f154559M & ((long) iArr[i9])) - (j7 >>> 32));
        iArr[i9] = (int) j9;
        if ((j9 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i8 + 2);
    }

    public static int subDWordFrom(int i7, long j7, int[] iArr) {
        long j8 = (((long) iArr[0]) & f154559M) - (j7 & f154559M);
        iArr[0] = (int) j8;
        long j9 = (j8 >> 32) + ((f154559M & ((long) iArr[1])) - (j7 >>> 32));
        iArr[1] = (int) j9;
        if ((j9 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, 2);
    }

    public static int subFrom(int i7, int[] iArr, int[] iArr2) {
        long j7 = 0;
        for (int i8 = 0; i8 < i7; i8++) {
            long j8 = j7 + ((((long) iArr2[i8]) & f154559M) - (f154559M & ((long) iArr[i8])));
            iArr2[i8] = (int) j8;
            j7 = j8 >> 32;
        }
        return (int) j7;
    }

    public static int subWordAt(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) iArr[i9]) & f154559M) - (f154559M & ((long) i8));
        iArr[i9] = (int) j7;
        if ((j7 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i9 + 1);
    }

    public static int subWordFrom(int i7, int i8, int[] iArr) {
        long j7 = (((long) iArr[0]) & f154559M) - (f154559M & ((long) i8));
        iArr[0] = (int) j7;
        if ((j7 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, 1);
    }

    public static BigInteger toBigInteger(int i7, int[] iArr) {
        byte[] bArr = new byte[i7 << 2];
        for (int i8 = 0; i8 < i7; i8++) {
            int i9 = iArr[i8];
            if (i9 != 0) {
                Pack.intToBigEndian(i9, bArr, ((i7 - 1) - i8) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void zero(int i7, int[] iArr) {
        for (int i8 = 0; i8 < i7; i8++) {
            iArr[i8] = 0;
        }
    }

    public static int dec(int i7, int[] iArr, int[] iArr2) {
        int i8 = 0;
        while (i8 < i7) {
            int i9 = iArr[i8] - 1;
            iArr2[i8] = i9;
            i8++;
            if (i9 != -1) {
                while (i8 < i7) {
                    iArr2[i8] = iArr[i8];
                    i8++;
                }
                return 0;
            }
        }
        return -1;
    }

    public static int decAt(int i7, int[] iArr, int i8, int i9) {
        while (i9 < i7) {
            int i10 = i8 + i9;
            int i11 = iArr[i10] - 1;
            iArr[i10] = i11;
            if (i11 != -1) {
                return 0;
            }
            i9++;
        }
        return -1;
    }

    public static int inc(int i7, int[] iArr, int[] iArr2) {
        int i8 = 0;
        while (i8 < i7) {
            int i9 = iArr[i8] + 1;
            iArr2[i8] = i9;
            i8++;
            if (i9 != 0) {
                while (i8 < i7) {
                    iArr2[i8] = iArr[i8];
                    i8++;
                }
                return 0;
            }
        }
        return 1;
    }

    public static int incAt(int i7, int[] iArr, int i8, int i9) {
        while (i9 < i7) {
            int i10 = i8 + i9;
            int i11 = iArr[i10] + 1;
            iArr[i10] = i11;
            if (i11 != 0) {
                return 0;
            }
            i9++;
        }
        return 1;
    }

    public static int addBothTo(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j7 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = i10 + i11;
            long j8 = j7 + (((long) iArr[i8 + i11]) & f154559M) + (((long) iArr2[i9 + i11]) & f154559M) + (f154559M & ((long) iArr3[i12]));
            iArr3[i12] = (int) j8;
            j7 = j8 >>> 32;
        }
        return (int) j7;
    }

    public static int addTo(int i7, int[] iArr, int i8, int[] iArr2, int i9) {
        long j7 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = i9 + i10;
            long j8 = j7 + (((long) iArr[i8 + i10]) & f154559M) + (f154559M & ((long) iArr2[i11]));
            iArr2[i11] = (int) j8;
            j7 = j8 >>> 32;
        }
        return (int) j7;
    }

    public static void copy(int i7, int[] iArr, int[] iArr2) {
        System.arraycopy(iArr, 0, iArr2, 0, i7);
    }

    public static void mul(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        iArr3[i10 + i7] = mulWord(i7, iArr[i8], iArr2, i9, iArr3, i10);
        for (int i11 = 1; i11 < i7; i11++) {
            int i12 = i10 + i11;
            iArr3[i12 + i7] = mulWordAddTo(i7, iArr[i8 + i11], iArr2, i9, iArr3, i12);
        }
    }

    public static int mulWord(int i7, int i8, int[] iArr, int i9, int[] iArr2, int i10) {
        long j7 = ((long) i8) & f154559M;
        long j8 = 0;
        int i11 = 0;
        do {
            long j9 = j8 + ((((long) iArr[i9 + i11]) & f154559M) * j7);
            iArr2[i10 + i11] = (int) j9;
            j8 = j9 >>> 32;
            i11++;
        } while (i11 < i7);
        return (int) j8;
    }

    public static int shiftDownBit(int i7, int[] iArr, int i8, int i9) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i9 << 31;
            }
            int i10 = i8 + i7;
            int i11 = iArr[i10];
            iArr[i10] = (i9 << 31) | (i11 >>> 1);
            i9 = i11;
        }
    }

    public static int shiftDownBits(int i7, int[] iArr, int i8, int i9, int i10) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i10 << (-i9);
            }
            int i11 = i8 + i7;
            int i12 = iArr[i11];
            iArr[i11] = (i10 << (-i9)) | (i12 >>> i9);
            i10 = i12;
        }
    }

    public static int shiftUpBit(int i7, int[] iArr, int i8, int i9) {
        int i10 = 0;
        while (i10 < i7) {
            int i11 = i8 + i10;
            int i12 = iArr[i11];
            iArr[i11] = (i9 >>> 31) | (i12 << 1);
            i10++;
            i9 = i12;
        }
        return i9 >>> 31;
    }

    public static int shiftUpBits(int i7, int[] iArr, int i8, int i9, int i10) {
        int i11 = 0;
        while (i11 < i7) {
            int i12 = i8 + i11;
            int i13 = iArr[i12];
            iArr[i12] = (i10 >>> (-i9)) | (i13 << i9);
            i11++;
            i10 = i13;
        }
        return i10 >>> (-i9);
    }

    public static long shiftUpBits64(int i7, long[] jArr, int i8, int i9, long j7, long[] jArr2, int i10) {
        int i11 = 0;
        while (i11 < i7) {
            long j8 = jArr[i8 + i11];
            jArr2[i10 + i11] = (j7 >>> (-i9)) | (j8 << i9);
            i11++;
            j7 = j8;
        }
        return j7 >>> (-i9);
    }

    public static int sub(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j7 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            long j8 = j7 + ((((long) iArr[i8 + i11]) & f154559M) - (f154559M & ((long) iArr2[i9 + i11])));
            iArr3[i10 + i11] = (int) j8;
            j7 = j8 >> 32;
        }
        return (int) j7;
    }

    public static int subBothFrom(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        long j7 = 0;
        for (int i11 = 0; i11 < i7; i11++) {
            int i12 = i10 + i11;
            long j8 = j7 + (((((long) iArr3[i12]) & f154559M) - (((long) iArr[i8 + i11]) & f154559M)) - (f154559M & ((long) iArr2[i9 + i11])));
            iArr3[i12] = (int) j8;
            j7 = j8 >> 32;
        }
        return (int) j7;
    }

    public static int subFrom(int i7, int[] iArr, int i8, int[] iArr2, int i9) {
        long j7 = 0;
        for (int i10 = 0; i10 < i7; i10++) {
            int i11 = i9 + i10;
            long j8 = j7 + ((((long) iArr2[i11]) & f154559M) - (f154559M & ((long) iArr[i8 + i10])));
            iArr2[i11] = (int) j8;
            j7 = j8 >> 32;
        }
        return (int) j7;
    }

    public static int addWordAt(int i7, int i8, int[] iArr, int i9, int i10) {
        long j7 = ((long) i8) & f154559M;
        int i11 = i9 + i10;
        long j8 = j7 + (f154559M & ((long) iArr[i11]));
        iArr[i11] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i9, i10 + 1);
    }

    public static int addWordTo(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) i8) & f154559M) + (f154559M & ((long) iArr[i9]));
        iArr[i9] = (int) j7;
        if ((j7 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i9, 1);
    }

    public static int mulAddTo(int i7, int[] iArr, int i8, int[] iArr2, int i9, int[] iArr3, int i10) {
        int i11 = i10;
        long j7 = 0;
        for (int i12 = 0; i12 < i7; i12++) {
            int i13 = i11 + i7;
            long jMulWordAddTo = (((long) mulWordAddTo(i7, iArr[i8 + i12], iArr2, i9, iArr3, i11)) & f154559M) + j7 + (f154559M & ((long) iArr3[i13]));
            iArr3[i13] = (int) jMulWordAddTo;
            j7 = jMulWordAddTo >>> 32;
            i11++;
        }
        return (int) j7;
    }

    public static int squareWordAdd(int[] iArr, int i7, int i8, int[] iArr2, int i9) {
        long j7 = ((long) iArr[i7 + i8]) & f154559M;
        long j8 = 0;
        int i10 = 0;
        int i11 = i9;
        do {
            int i12 = i8 + i11;
            long j9 = j8 + ((((long) iArr[i7 + i10]) & f154559M) * j7) + (((long) iArr2[i12]) & f154559M);
            iArr2[i12] = (int) j9;
            j8 = j9 >>> 32;
            i11++;
            i10++;
        } while (i10 < i8);
        return (int) j8;
    }

    public static int subWordAt(int i7, int i8, int[] iArr, int i9, int i10) {
        int i11 = i9 + i10;
        long j7 = (((long) iArr[i11]) & f154559M) - (f154559M & ((long) i8));
        iArr[i11] = (int) j7;
        if ((j7 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i9, i10 + 1);
    }

    public static int subWordFrom(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) iArr[i9]) & f154559M) - (f154559M & ((long) i8));
        iArr[i9] = (int) j7;
        if ((j7 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i9, 1);
    }

    public static int shiftDownBit(int i7, int[] iArr, int i8, int[] iArr2) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i8 << 31;
            }
            int i9 = iArr[i7];
            iArr2[i7] = (i8 << 31) | (i9 >>> 1);
            i8 = i9;
        }
    }

    public static int shiftDownBits(int i7, int[] iArr, int i8, int i9, int[] iArr2) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i9 << (-i8);
            }
            int i10 = iArr[i7];
            iArr2[i7] = (i9 << (-i8)) | (i10 >>> i8);
            i9 = i10;
        }
    }

    public static int shiftUpBit(int i7, int[] iArr, int i8, int[] iArr2) {
        int i9 = 0;
        while (i9 < i7) {
            int i10 = iArr[i9];
            iArr2[i9] = (i8 >>> 31) | (i10 << 1);
            i9++;
            i8 = i10;
        }
        return i8 >>> 31;
    }

    public static int shiftUpBits(int i7, int[] iArr, int i8, int i9, int[] iArr2) {
        int i10 = 0;
        while (i10 < i7) {
            int i11 = iArr[i10];
            iArr2[i10] = (i9 >>> (-i8)) | (i11 << i8);
            i10++;
            i9 = i11;
        }
        return i9 >>> (-i8);
    }

    public static int add33At(int i7, int i8, int[] iArr, int i9, int i10) {
        int i11 = i9 + i10;
        long j7 = (((long) iArr[i11]) & f154559M) + (((long) i8) & f154559M);
        iArr[i11] = (int) j7;
        int i12 = i11 + 1;
        long j8 = (j7 >>> 32) + (f154559M & ((long) iArr[i12])) + 1;
        iArr[i12] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i9, i10 + 2);
    }

    public static int add33To(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) iArr[i9]) & f154559M) + (((long) i8) & f154559M);
        iArr[i9] = (int) j7;
        int i10 = i9 + 1;
        long j8 = (j7 >>> 32) + (f154559M & ((long) iArr[i10])) + 1;
        iArr[i10] = (int) j8;
        if ((j8 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i9, 2);
    }

    public static int addDWordAt(int i7, long j7, int[] iArr, int i8, int i9) {
        int i10 = i8 + i9;
        long j8 = (((long) iArr[i10]) & f154559M) + (j7 & f154559M);
        iArr[i10] = (int) j8;
        int i11 = i10 + 1;
        long j9 = (j8 >>> 32) + (f154559M & ((long) iArr[i11])) + (j7 >>> 32);
        iArr[i11] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i8, i9 + 2);
    }

    public static int addDWordTo(int i7, long j7, int[] iArr, int i8) {
        long j8 = (((long) iArr[i8]) & f154559M) + (j7 & f154559M);
        iArr[i8] = (int) j8;
        int i9 = i8 + 1;
        long j9 = (j8 >>> 32) + (f154559M & ((long) iArr[i9])) + (j7 >>> 32);
        iArr[i9] = (int) j9;
        if ((j9 >>> 32) == 0) {
            return 0;
        }
        return incAt(i7, iArr, i8, 2);
    }

    public static int sub33At(int i7, int i8, int[] iArr, int i9, int i10) {
        int i11 = i9 + i10;
        long j7 = (((long) iArr[i11]) & f154559M) - (((long) i8) & f154559M);
        iArr[i11] = (int) j7;
        int i12 = i11 + 1;
        long j8 = (j7 >> 32) + ((f154559M & ((long) iArr[i12])) - 1);
        iArr[i12] = (int) j8;
        if ((j8 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i9, i10 + 2);
    }

    public static int sub33From(int i7, int i8, int[] iArr, int i9) {
        long j7 = (((long) iArr[i9]) & f154559M) - (((long) i8) & f154559M);
        iArr[i9] = (int) j7;
        int i10 = i9 + 1;
        long j8 = (j7 >> 32) + ((f154559M & ((long) iArr[i10])) - 1);
        iArr[i10] = (int) j8;
        if ((j8 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i9, 2);
    }

    public static int subDWordAt(int i7, long j7, int[] iArr, int i8, int i9) {
        int i10 = i8 + i9;
        long j8 = (((long) iArr[i10]) & f154559M) - (j7 & f154559M);
        iArr[i10] = (int) j8;
        int i11 = i10 + 1;
        long j9 = (j8 >> 32) + ((f154559M & ((long) iArr[i11])) - (j7 >>> 32));
        iArr[i11] = (int) j9;
        if ((j9 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i8, i9 + 2);
    }

    public static int subDWordFrom(int i7, long j7, int[] iArr, int i8) {
        long j8 = (((long) iArr[i8]) & f154559M) - (j7 & f154559M);
        iArr[i8] = (int) j8;
        int i9 = i8 + 1;
        long j9 = (j8 >> 32) + ((f154559M & ((long) iArr[i9])) - (j7 >>> 32));
        iArr[i9] = (int) j9;
        if ((j9 >> 32) == 0) {
            return 0;
        }
        return decAt(i7, iArr, i8, 2);
    }

    public static int shiftDownBit(int i7, int[] iArr, int i8, int i9, int[] iArr2, int i10) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i9 << 31;
            }
            int i11 = iArr[i8 + i7];
            iArr2[i10 + i7] = (i9 << 31) | (i11 >>> 1);
            i9 = i11;
        }
    }

    public static int shiftDownBits(int i7, int[] iArr, int i8, int i9, int i10, int[] iArr2, int i11) {
        while (true) {
            i7--;
            if (i7 < 0) {
                return i10 << (-i9);
            }
            int i12 = iArr[i8 + i7];
            iArr2[i11 + i7] = (i10 << (-i9)) | (i12 >>> i9);
            i10 = i12;
        }
    }

    public static int shiftUpBit(int i7, int[] iArr, int i8, int i9, int[] iArr2, int i10) {
        int i11 = 0;
        while (i11 < i7) {
            int i12 = iArr[i8 + i11];
            iArr2[i10 + i11] = (i9 >>> 31) | (i12 << 1);
            i11++;
            i9 = i12;
        }
        return i9 >>> 31;
    }

    public static int shiftUpBits(int i7, int[] iArr, int i8, int i9, int i10, int[] iArr2, int i11) {
        int i12 = 0;
        while (i12 < i7) {
            int i13 = iArr[i8 + i12];
            iArr2[i11 + i12] = (i10 >>> (-i9)) | (i13 << i9);
            i12++;
            i10 = i13;
        }
        return i10 >>> (-i9);
    }

    public static void square(int i7, int[] iArr, int i8, int[] iArr2, int i9) {
        int i10;
        int i11 = i7 << 1;
        int i12 = 0;
        int i13 = i7;
        int i14 = i11;
        do {
            i13--;
            long j7 = ((long) iArr[i8 + i13]) & f154559M;
            long j8 = j7 * j7;
            iArr2[(i14 - 1) + i9] = (i12 << 31) | ((int) (j8 >>> 33));
            i14 -= 2;
            iArr2[i9 + i14] = (int) (j8 >>> 1);
            i12 = (int) j8;
        } while (i13 > 0);
        for (i10 = 1; i10 < i7; i10++) {
            addWordAt(i11, squareWordAdd(iArr, i8, i10, iArr2, i9), iArr2, i9, i10 << 1);
        }
        shiftUpBit(i11, iArr2, i9, iArr[i8] << 31);
    }
}
