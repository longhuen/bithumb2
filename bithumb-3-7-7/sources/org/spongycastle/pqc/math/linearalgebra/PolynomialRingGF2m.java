package org.spongycastle.pqc.math.linearalgebra;

/* JADX INFO: loaded from: classes6.dex */
public class PolynomialRingGF2m {
    private GF2mField field;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private PolynomialGF2mSmallM f154706p;
    protected PolynomialGF2mSmallM[] sqMatrix;
    protected PolynomialGF2mSmallM[] sqRootMatrix;

    public PolynomialRingGF2m(GF2mField gF2mField, PolynomialGF2mSmallM polynomialGF2mSmallM) {
        this.field = gF2mField;
        this.f154706p = polynomialGF2mSmallM;
        computeSquaringMatrix();
        computeSquareRootMatrix();
    }

    private void computeSquareRootMatrix() {
        int coefficient;
        int degree = this.f154706p.getDegree();
        PolynomialGF2mSmallM[] polynomialGF2mSmallMArr = new PolynomialGF2mSmallM[degree];
        int i7 = degree - 1;
        for (int i8 = i7; i8 >= 0; i8--) {
            polynomialGF2mSmallMArr[i8] = new PolynomialGF2mSmallM(this.sqMatrix[i8]);
        }
        this.sqRootMatrix = new PolynomialGF2mSmallM[degree];
        while (i7 >= 0) {
            this.sqRootMatrix[i7] = new PolynomialGF2mSmallM(this.field, i7);
            i7--;
        }
        for (int i9 = 0; i9 < degree; i9++) {
            if (polynomialGF2mSmallMArr[i9].getCoefficient(i9) == 0) {
                int i10 = i9 + 1;
                boolean z7 = false;
                while (i10 < degree) {
                    if (polynomialGF2mSmallMArr[i10].getCoefficient(i9) != 0) {
                        swapColumns(polynomialGF2mSmallMArr, i9, i10);
                        swapColumns(this.sqRootMatrix, i9, i10);
                        i10 = degree;
                        z7 = true;
                    }
                    i10++;
                }
                if (!z7) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iInverse = this.field.inverse(polynomialGF2mSmallMArr[i9].getCoefficient(i9));
            polynomialGF2mSmallMArr[i9].multThisWithElement(iInverse);
            this.sqRootMatrix[i9].multThisWithElement(iInverse);
            for (int i11 = 0; i11 < degree; i11++) {
                if (i11 != i9 && (coefficient = polynomialGF2mSmallMArr[i11].getCoefficient(i9)) != 0) {
                    PolynomialGF2mSmallM polynomialGF2mSmallMMultWithElement = polynomialGF2mSmallMArr[i9].multWithElement(coefficient);
                    PolynomialGF2mSmallM polynomialGF2mSmallMMultWithElement2 = this.sqRootMatrix[i9].multWithElement(coefficient);
                    polynomialGF2mSmallMArr[i11].addToThis(polynomialGF2mSmallMMultWithElement);
                    this.sqRootMatrix[i11].addToThis(polynomialGF2mSmallMMultWithElement2);
                }
            }
        }
    }

    private void computeSquaringMatrix() {
        int i7;
        int degree = this.f154706p.getDegree();
        this.sqMatrix = new PolynomialGF2mSmallM[degree];
        int i8 = 0;
        while (true) {
            i7 = degree >> 1;
            if (i8 >= i7) {
                break;
            }
            int i9 = i8 << 1;
            int[] iArr = new int[i9 + 1];
            iArr[i9] = 1;
            this.sqMatrix[i8] = new PolynomialGF2mSmallM(this.field, iArr);
            i8++;
        }
        while (i7 < degree) {
            int i10 = i7 << 1;
            int[] iArr2 = new int[i10 + 1];
            iArr2[i10] = 1;
            this.sqMatrix[i7] = new PolynomialGF2mSmallM(this.field, iArr2).mod(this.f154706p);
            i7++;
        }
    }

    private static void swapColumns(PolynomialGF2mSmallM[] polynomialGF2mSmallMArr, int i7, int i8) {
        PolynomialGF2mSmallM polynomialGF2mSmallM = polynomialGF2mSmallMArr[i7];
        polynomialGF2mSmallMArr[i7] = polynomialGF2mSmallMArr[i8];
        polynomialGF2mSmallMArr[i8] = polynomialGF2mSmallM;
    }

    public PolynomialGF2mSmallM[] getSquareRootMatrix() {
        return this.sqRootMatrix;
    }

    public PolynomialGF2mSmallM[] getSquaringMatrix() {
        return this.sqMatrix;
    }
}
