package org.spongycastle.pqc.math.linearalgebra;

/* JADX INFO: loaded from: classes6.dex */
public final class PolynomialRingGF2 {
    private PolynomialRingGF2() {
    }

    public static int add(int i7, int i8) {
        return i7 ^ i8;
    }

    public static int degree(int i7) {
        int i8 = -1;
        while (i7 != 0) {
            i8++;
            i7 >>>= 1;
        }
        return i8;
    }

    public static int gcd(int i7, int i8) {
        while (true) {
            int i9 = i8;
            int i10 = i7;
            i7 = i9;
            if (i7 == 0) {
                return i10;
            }
            i8 = remainder(i10, i7);
        }
    }

    public static int getIrreduciblePolynomial(int i7) {
        if (i7 < 0) {
            System.err.println("The Degree is negative");
            return 0;
        }
        if (i7 > 31) {
            System.err.println("The Degree is more then 31");
            return 0;
        }
        if (i7 == 0) {
            return 1;
        }
        int i8 = 1 << (i7 + 1);
        for (int i9 = (1 << i7) + 1; i9 < i8; i9 += 2) {
            if (isIrreducible(i9)) {
                return i9;
            }
        }
        return 0;
    }

    public static boolean isIrreducible(int i7) {
        if (i7 == 0) {
            return false;
        }
        int iDegree = degree(i7) >>> 1;
        int iModMultiply = 2;
        for (int i8 = 0; i8 < iDegree; i8++) {
            iModMultiply = modMultiply(iModMultiply, iModMultiply, i7);
            if (gcd(iModMultiply ^ 2, i7) != 1) {
                return false;
            }
        }
        return true;
    }

    public static int modMultiply(int i7, int i8, int i9) {
        int iRemainder = remainder(i7, i9);
        int iRemainder2 = remainder(i8, i9);
        int i10 = 0;
        if (iRemainder2 != 0) {
            int iDegree = 1 << degree(i9);
            while (iRemainder != 0) {
                if (((byte) (iRemainder & 1)) == 1) {
                    i10 ^= iRemainder2;
                }
                iRemainder >>>= 1;
                iRemainder2 <<= 1;
                if (iRemainder2 >= iDegree) {
                    iRemainder2 ^= i9;
                }
            }
        }
        return i10;
    }

    public static long multiply(int i7, int i8) {
        long j7 = 0;
        if (i8 != 0) {
            long j8 = ((long) i8) & 4294967295L;
            while (i7 != 0) {
                if (((byte) (i7 & 1)) == 1) {
                    j7 ^= j8;
                }
                i7 >>>= 1;
                j8 <<= 1;
            }
        }
        return j7;
    }

    public static int remainder(int i7, int i8) {
        if (i8 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        while (degree(i7) >= degree(i8)) {
            i7 ^= i8 << (degree(i7) - degree(i8));
        }
        return i7;
    }

    public static int rest(long j7, int i7) {
        if (i7 == 0) {
            System.err.println("Error: to be divided by 0");
            return 0;
        }
        long j8 = ((long) i7) & 4294967295L;
        while ((j7 >>> 32) != 0) {
            j7 ^= j8 << (degree(j7) - degree(j8));
        }
        int iDegree = (int) j7;
        while (degree(iDegree) >= degree(i7)) {
            iDegree ^= i7 << (degree(iDegree) - degree(i7));
        }
        return iDegree;
    }

    public static int degree(long j7) {
        int i7 = 0;
        while (j7 != 0) {
            i7++;
            j7 >>>= 1;
        }
        return i7 - 1;
    }
}
