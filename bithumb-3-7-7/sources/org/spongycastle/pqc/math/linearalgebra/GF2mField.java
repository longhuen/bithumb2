package org.spongycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public class GF2mField {
    private int degree;
    private int polynomial;

    public GF2mField(int i7) {
        this.degree = 0;
        if (i7 >= 32) {
            throw new IllegalArgumentException(" Error: the degree of field is too large ");
        }
        if (i7 < 1) {
            throw new IllegalArgumentException(" Error: the degree of field is non-positive ");
        }
        this.degree = i7;
        this.polynomial = PolynomialRingGF2.getIrreduciblePolynomial(i7);
    }

    private static String polyToString(int i7) {
        if (i7 == 0) {
            return "0";
        }
        String str = ((byte) (i7 & 1)) == 1 ? "1" : "";
        int i8 = i7 >>> 1;
        int i9 = 1;
        while (i8 != 0) {
            if (((byte) (i8 & 1)) == 1) {
                str = str + "+x^" + i9;
            }
            i8 >>>= 1;
            i9++;
        }
        return str;
    }

    public int add(int i7, int i8) {
        return i7 ^ i8;
    }

    public String elementToStr(int i7) {
        String str = "";
        for (int i8 = 0; i8 < this.degree; i8++) {
            str = (((byte) i7) & 1) == 0 ? "0" + str : "1" + str;
            i7 >>>= 1;
        }
        return str;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof GF2mField)) {
            GF2mField gF2mField = (GF2mField) obj;
            if (this.degree == gF2mField.degree && this.polynomial == gF2mField.polynomial) {
                return true;
            }
        }
        return false;
    }

    public int exp(int i7, int i8) {
        if (i8 == 0) {
            return 1;
        }
        if (i7 == 0) {
            return 0;
        }
        if (i7 == 1) {
            return 1;
        }
        if (i8 < 0) {
            i7 = inverse(i7);
            i8 = -i8;
        }
        int iMult = 1;
        while (i8 != 0) {
            if ((i8 & 1) == 1) {
                iMult = mult(iMult, i7);
            }
            i7 = mult(i7, i7);
            i8 >>>= 1;
        }
        return iMult;
    }

    public int getDegree() {
        return this.degree;
    }

    public byte[] getEncoded() {
        return LittleEndianConversions.I2OSP(this.polynomial);
    }

    public int getPolynomial() {
        return this.polynomial;
    }

    public int getRandomElement(SecureRandom secureRandom) {
        return RandUtils.nextInt(secureRandom, 1 << this.degree);
    }

    public int getRandomNonZeroElement() {
        return getRandomNonZeroElement(new SecureRandom());
    }

    public int hashCode() {
        return this.polynomial;
    }

    public int inverse(int i7) {
        return exp(i7, (1 << this.degree) - 2);
    }

    public boolean isElementOfThisField(int i7) {
        int i8 = this.degree;
        return i8 == 31 ? i7 >= 0 : i7 >= 0 && i7 < (1 << i8);
    }

    public int mult(int i7, int i8) {
        return PolynomialRingGF2.modMultiply(i7, i8, this.polynomial);
    }

    public int sqRoot(int i7) {
        for (int i8 = 1; i8 < this.degree; i8++) {
            i7 = mult(i7, i7);
        }
        return i7;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.degree + ") = GF(2)[X]/<" + polyToString(this.polynomial) + "> ";
    }

    public int getRandomNonZeroElement(SecureRandom secureRandom) {
        int iNextInt = RandUtils.nextInt(secureRandom, 1 << this.degree);
        int i7 = 0;
        while (iNextInt == 0 && i7 < 1048576) {
            iNextInt = RandUtils.nextInt(secureRandom, 1 << this.degree);
            i7++;
        }
        if (i7 == 1048576) {
            return 1;
        }
        return iNextInt;
    }

    public GF2mField(int i7, int i8) {
        this.degree = 0;
        if (i7 == PolynomialRingGF2.degree(i8)) {
            if (PolynomialRingGF2.isIrreducible(i8)) {
                this.degree = i7;
                this.polynomial = i8;
                return;
            }
            throw new IllegalArgumentException(" Error: given polynomial is reducible");
        }
        throw new IllegalArgumentException(" Error: the degree is not correct");
    }

    public GF2mField(byte[] bArr) {
        this.degree = 0;
        if (bArr.length == 4) {
            int iOS2IP = LittleEndianConversions.OS2IP(bArr);
            this.polynomial = iOS2IP;
            if (PolynomialRingGF2.isIrreducible(iOS2IP)) {
                this.degree = PolynomialRingGF2.degree(this.polynomial);
                return;
            }
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        throw new IllegalArgumentException("byte array is not an encoded finite field");
    }

    public GF2mField(GF2mField gF2mField) {
        this.degree = 0;
        this.degree = gF2mField.degree;
        this.polynomial = gF2mField.polynomial;
    }
}
