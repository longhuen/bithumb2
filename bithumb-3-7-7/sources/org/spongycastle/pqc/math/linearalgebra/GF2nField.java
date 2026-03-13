package org.spongycastle.pqc.math.linearalgebra;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes6.dex */
public abstract class GF2nField {
    protected GF2Polynomial fieldPolynomial;
    protected java.util.Vector fields;
    protected int mDegree;
    protected java.util.Vector matrices;
    protected final SecureRandom random;

    protected GF2nField(SecureRandom secureRandom) {
        this.random = secureRandom;
    }

    protected abstract void computeCOBMatrix(GF2nField gF2nField);

    protected abstract void computeFieldPolynomial();

    public final GF2nElement convert(GF2nElement gF2nElement, GF2nField gF2nField) throws RuntimeException {
        if (gF2nField == this) {
            return (GF2nElement) gF2nElement.clone();
        }
        if (this.fieldPolynomial.equals(gF2nField.fieldPolynomial)) {
            return (GF2nElement) gF2nElement.clone();
        }
        if (this.mDegree != gF2nField.mDegree) {
            throw new RuntimeException("GF2nField.convert: B1 has a different degree and thus cannot be coverted to!");
        }
        int iIndexOf = this.fields.indexOf(gF2nField);
        if (iIndexOf == -1) {
            computeCOBMatrix(gF2nField);
            iIndexOf = this.fields.indexOf(gF2nField);
        }
        GF2Polynomial[] gF2PolynomialArr = (GF2Polynomial[]) this.matrices.elementAt(iIndexOf);
        GF2nElement gF2nElement2 = (GF2nElement) gF2nElement.clone();
        if (gF2nElement2 instanceof GF2nONBElement) {
            ((GF2nONBElement) gF2nElement2).reverseOrder();
        }
        GF2Polynomial gF2Polynomial = new GF2Polynomial(this.mDegree, gF2nElement2.toFlexiBigInt());
        gF2Polynomial.expandN(this.mDegree);
        GF2Polynomial gF2Polynomial2 = new GF2Polynomial(this.mDegree);
        for (int i7 = 0; i7 < this.mDegree; i7++) {
            if (gF2Polynomial.vectorMult(gF2PolynomialArr[i7])) {
                gF2Polynomial2.setBit((this.mDegree - 1) - i7);
            }
        }
        if (gF2nField instanceof GF2nPolynomialField) {
            return new GF2nPolynomialElement((GF2nPolynomialField) gF2nField, gF2Polynomial2);
        }
        if (!(gF2nField instanceof GF2nONBField)) {
            throw new RuntimeException("GF2nField.convert: B1 must be an instance of GF2nPolynomialField or GF2nONBField!");
        }
        GF2nONBElement gF2nONBElement = new GF2nONBElement((GF2nONBField) gF2nField, gF2Polynomial2.toFlexiBigInt());
        gF2nONBElement.reverseOrder();
        return gF2nONBElement;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GF2nField)) {
            return false;
        }
        GF2nField gF2nField = (GF2nField) obj;
        if (gF2nField.mDegree != this.mDegree || !this.fieldPolynomial.equals(gF2nField.fieldPolynomial)) {
            return false;
        }
        if (!(this instanceof GF2nPolynomialField) || (gF2nField instanceof GF2nPolynomialField)) {
            return !(this instanceof GF2nONBField) || (gF2nField instanceof GF2nONBField);
        }
        return false;
    }

    public final int getDegree() {
        return this.mDegree;
    }

    public final GF2Polynomial getFieldPolynomial() {
        if (this.fieldPolynomial == null) {
            computeFieldPolynomial();
        }
        return new GF2Polynomial(this.fieldPolynomial);
    }

    protected abstract GF2nElement getRandomRoot(GF2Polynomial gF2Polynomial);

    public int hashCode() {
        return this.mDegree + this.fieldPolynomial.hashCode();
    }

    protected final GF2Polynomial[] invertMatrix(GF2Polynomial[] gF2PolynomialArr) {
        GF2Polynomial[] gF2PolynomialArr2 = new GF2Polynomial[gF2PolynomialArr.length];
        GF2Polynomial[] gF2PolynomialArr3 = new GF2Polynomial[gF2PolynomialArr.length];
        int i7 = 0;
        for (int i8 = 0; i8 < this.mDegree; i8++) {
            try {
                gF2PolynomialArr2[i8] = new GF2Polynomial(gF2PolynomialArr[i8]);
                GF2Polynomial gF2Polynomial = new GF2Polynomial(this.mDegree);
                gF2PolynomialArr3[i8] = gF2Polynomial;
                gF2Polynomial.setBit((this.mDegree - 1) - i8);
            } catch (RuntimeException e7) {
                e7.printStackTrace();
            }
        }
        while (true) {
            int i9 = this.mDegree;
            if (i7 >= i9 - 1) {
                for (int i10 = i9 - 1; i10 > 0; i10--) {
                    for (int i11 = i10 - 1; i11 >= 0; i11--) {
                        if (gF2PolynomialArr2[i11].testBit((this.mDegree - 1) - i10)) {
                            gF2PolynomialArr2[i11].addToThis(gF2PolynomialArr2[i10]);
                            gF2PolynomialArr3[i11].addToThis(gF2PolynomialArr3[i10]);
                        }
                    }
                }
                return gF2PolynomialArr3;
            }
            int i12 = i7;
            while (true) {
                int i13 = this.mDegree;
                if (i12 >= i13 || gF2PolynomialArr2[i12].testBit((i13 - 1) - i7)) {
                    break;
                }
                i12++;
            }
            if (i12 >= this.mDegree) {
                throw new RuntimeException("GF2nField.invertMatrix: Matrix cannot be inverted!");
            }
            if (i7 != i12) {
                GF2Polynomial gF2Polynomial2 = gF2PolynomialArr2[i7];
                gF2PolynomialArr2[i7] = gF2PolynomialArr2[i12];
                gF2PolynomialArr2[i12] = gF2Polynomial2;
                GF2Polynomial gF2Polynomial3 = gF2PolynomialArr3[i7];
                gF2PolynomialArr3[i7] = gF2PolynomialArr3[i12];
                gF2PolynomialArr3[i12] = gF2Polynomial3;
            }
            int i14 = i7 + 1;
            int i15 = i14;
            while (true) {
                int i16 = this.mDegree;
                if (i15 < i16) {
                    if (gF2PolynomialArr2[i15].testBit((i16 - 1) - i7)) {
                        gF2PolynomialArr2[i15].addToThis(gF2PolynomialArr2[i7]);
                        gF2PolynomialArr3[i15].addToThis(gF2PolynomialArr3[i7]);
                    }
                    i15++;
                }
            }
            i7 = i14;
        }
    }
}
