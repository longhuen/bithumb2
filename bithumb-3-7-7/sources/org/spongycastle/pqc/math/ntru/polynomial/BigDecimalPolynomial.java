package org.spongycastle.pqc.math.ntru.polynomial;

import java.math.BigDecimal;

/* JADX INFO: loaded from: classes6.dex */
public class BigDecimalPolynomial {
    BigDecimal[] coeffs;
    private static final BigDecimal ZERO = new BigDecimal("0");
    private static final BigDecimal ONE_HALF = new BigDecimal("0.5");

    BigDecimalPolynomial(int i7) {
        this.coeffs = new BigDecimal[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            this.coeffs[i8] = ZERO;
        }
    }

    private BigDecimal[] copyOf(BigDecimal[] bigDecimalArr, int i7) {
        BigDecimal[] bigDecimalArr2 = new BigDecimal[i7];
        if (bigDecimalArr.length < i7) {
            i7 = bigDecimalArr.length;
        }
        System.arraycopy(bigDecimalArr, 0, bigDecimalArr2, 0, i7);
        return bigDecimalArr2;
    }

    private BigDecimal[] copyOfRange(BigDecimal[] bigDecimalArr, int i7, int i8) {
        int length = i8 - i7;
        BigDecimal[] bigDecimalArr2 = new BigDecimal[length];
        if (bigDecimalArr.length - i7 < length) {
            length = bigDecimalArr.length - i7;
        }
        System.arraycopy(bigDecimalArr, i7, bigDecimalArr2, 0, length);
        return bigDecimalArr2;
    }

    private BigDecimalPolynomial multRecursive(BigDecimalPolynomial bigDecimalPolynomial) {
        BigDecimal[] bigDecimalArr = this.coeffs;
        BigDecimal[] bigDecimalArr2 = bigDecimalPolynomial.coeffs;
        int length = bigDecimalArr2.length;
        int i7 = 0;
        if (length <= 1) {
            BigDecimal[] bigDecimalArr3 = (BigDecimal[]) bigDecimalArr.clone();
            for (int i8 = 0; i8 < this.coeffs.length; i8++) {
                bigDecimalArr3[i8] = bigDecimalArr3[i8].multiply(bigDecimalPolynomial.coeffs[0]);
            }
            return new BigDecimalPolynomial(bigDecimalArr3);
        }
        int i9 = length / 2;
        BigDecimalPolynomial bigDecimalPolynomial2 = new BigDecimalPolynomial(copyOf(bigDecimalArr, i9));
        BigDecimalPolynomial bigDecimalPolynomial3 = new BigDecimalPolynomial(copyOfRange(bigDecimalArr, i9, length));
        BigDecimalPolynomial bigDecimalPolynomial4 = new BigDecimalPolynomial(copyOf(bigDecimalArr2, i9));
        BigDecimalPolynomial bigDecimalPolynomial5 = new BigDecimalPolynomial(copyOfRange(bigDecimalArr2, i9, length));
        BigDecimalPolynomial bigDecimalPolynomial6 = (BigDecimalPolynomial) bigDecimalPolynomial2.clone();
        bigDecimalPolynomial6.add(bigDecimalPolynomial3);
        BigDecimalPolynomial bigDecimalPolynomial7 = (BigDecimalPolynomial) bigDecimalPolynomial4.clone();
        bigDecimalPolynomial7.add(bigDecimalPolynomial5);
        BigDecimalPolynomial bigDecimalPolynomialMultRecursive = bigDecimalPolynomial2.multRecursive(bigDecimalPolynomial4);
        BigDecimalPolynomial bigDecimalPolynomialMultRecursive2 = bigDecimalPolynomial3.multRecursive(bigDecimalPolynomial5);
        BigDecimalPolynomial bigDecimalPolynomialMultRecursive3 = bigDecimalPolynomial6.multRecursive(bigDecimalPolynomial7);
        bigDecimalPolynomialMultRecursive3.sub(bigDecimalPolynomialMultRecursive);
        bigDecimalPolynomialMultRecursive3.sub(bigDecimalPolynomialMultRecursive2);
        BigDecimalPolynomial bigDecimalPolynomial8 = new BigDecimalPolynomial((length * 2) - 1);
        int i10 = 0;
        while (true) {
            BigDecimal[] bigDecimalArr4 = bigDecimalPolynomialMultRecursive.coeffs;
            if (i10 >= bigDecimalArr4.length) {
                break;
            }
            bigDecimalPolynomial8.coeffs[i10] = bigDecimalArr4[i10];
            i10++;
        }
        int i11 = 0;
        while (true) {
            BigDecimal[] bigDecimalArr5 = bigDecimalPolynomialMultRecursive3.coeffs;
            if (i11 >= bigDecimalArr5.length) {
                break;
            }
            BigDecimal[] bigDecimalArr6 = bigDecimalPolynomial8.coeffs;
            int i12 = i9 + i11;
            bigDecimalArr6[i12] = bigDecimalArr6[i12].add(bigDecimalArr5[i11]);
            i11++;
        }
        while (true) {
            BigDecimal[] bigDecimalArr7 = bigDecimalPolynomialMultRecursive2.coeffs;
            if (i7 >= bigDecimalArr7.length) {
                return bigDecimalPolynomial8;
            }
            BigDecimal[] bigDecimalArr8 = bigDecimalPolynomial8.coeffs;
            int i13 = (i9 * 2) + i7;
            bigDecimalArr8[i13] = bigDecimalArr8[i13].add(bigDecimalArr7[i7]);
            i7++;
        }
    }

    public void add(BigDecimalPolynomial bigDecimalPolynomial) {
        BigDecimal[] bigDecimalArr = bigDecimalPolynomial.coeffs;
        int length = bigDecimalArr.length;
        BigDecimal[] bigDecimalArr2 = this.coeffs;
        if (length > bigDecimalArr2.length) {
            int length2 = bigDecimalArr2.length;
            this.coeffs = copyOf(bigDecimalArr2, bigDecimalArr.length);
            while (true) {
                BigDecimal[] bigDecimalArr3 = this.coeffs;
                if (length2 >= bigDecimalArr3.length) {
                    break;
                }
                bigDecimalArr3[length2] = ZERO;
                length2++;
            }
        }
        int i7 = 0;
        while (true) {
            BigDecimal[] bigDecimalArr4 = bigDecimalPolynomial.coeffs;
            if (i7 >= bigDecimalArr4.length) {
                return;
            }
            BigDecimal[] bigDecimalArr5 = this.coeffs;
            bigDecimalArr5[i7] = bigDecimalArr5[i7].add(bigDecimalArr4[i7]);
            i7++;
        }
    }

    public Object clone() {
        return new BigDecimalPolynomial((BigDecimal[]) this.coeffs.clone());
    }

    public BigDecimal[] getCoeffs() {
        BigDecimal[] bigDecimalArr = this.coeffs;
        BigDecimal[] bigDecimalArr2 = new BigDecimal[bigDecimalArr.length];
        System.arraycopy(bigDecimalArr, 0, bigDecimalArr2, 0, bigDecimalArr.length);
        return bigDecimalArr2;
    }

    public void halve() {
        int i7 = 0;
        while (true) {
            BigDecimal[] bigDecimalArr = this.coeffs;
            if (i7 >= bigDecimalArr.length) {
                return;
            }
            bigDecimalArr[i7] = bigDecimalArr[i7].multiply(ONE_HALF);
            i7++;
        }
    }

    public BigDecimalPolynomial mult(BigIntPolynomial bigIntPolynomial) {
        return mult(new BigDecimalPolynomial(bigIntPolynomial));
    }

    public BigIntPolynomial round() {
        int length = this.coeffs.length;
        BigIntPolynomial bigIntPolynomial = new BigIntPolynomial(length);
        for (int i7 = 0; i7 < length; i7++) {
            bigIntPolynomial.coeffs[i7] = this.coeffs[i7].setScale(0, 6).toBigInteger();
        }
        return bigIntPolynomial;
    }

    void sub(BigDecimalPolynomial bigDecimalPolynomial) {
        BigDecimal[] bigDecimalArr = bigDecimalPolynomial.coeffs;
        int length = bigDecimalArr.length;
        BigDecimal[] bigDecimalArr2 = this.coeffs;
        if (length > bigDecimalArr2.length) {
            int length2 = bigDecimalArr2.length;
            this.coeffs = copyOf(bigDecimalArr2, bigDecimalArr.length);
            while (true) {
                BigDecimal[] bigDecimalArr3 = this.coeffs;
                if (length2 >= bigDecimalArr3.length) {
                    break;
                }
                bigDecimalArr3[length2] = ZERO;
                length2++;
            }
        }
        int i7 = 0;
        while (true) {
            BigDecimal[] bigDecimalArr4 = bigDecimalPolynomial.coeffs;
            if (i7 >= bigDecimalArr4.length) {
                return;
            }
            BigDecimal[] bigDecimalArr5 = this.coeffs;
            bigDecimalArr5[i7] = bigDecimalArr5[i7].subtract(bigDecimalArr4[i7]);
            i7++;
        }
    }

    public BigDecimalPolynomial mult(BigDecimalPolynomial bigDecimalPolynomial) {
        BigDecimal[] bigDecimalArr;
        int length = this.coeffs.length;
        if (bigDecimalPolynomial.coeffs.length != length) {
            throw new IllegalArgumentException("Number of coefficients must be the same");
        }
        BigDecimalPolynomial bigDecimalPolynomialMultRecursive = multRecursive(bigDecimalPolynomial);
        if (bigDecimalPolynomialMultRecursive.coeffs.length > length) {
            int i7 = length;
            while (true) {
                bigDecimalArr = bigDecimalPolynomialMultRecursive.coeffs;
                if (i7 >= bigDecimalArr.length) {
                    break;
                }
                int i8 = i7 - length;
                bigDecimalArr[i8] = bigDecimalArr[i8].add(bigDecimalArr[i7]);
                i7++;
            }
            bigDecimalPolynomialMultRecursive.coeffs = copyOf(bigDecimalArr, length);
        }
        return bigDecimalPolynomialMultRecursive;
    }

    BigDecimalPolynomial(BigDecimal[] bigDecimalArr) {
        this.coeffs = bigDecimalArr;
    }

    public BigDecimalPolynomial(BigIntPolynomial bigIntPolynomial) {
        int length = bigIntPolynomial.coeffs.length;
        this.coeffs = new BigDecimal[length];
        for (int i7 = 0; i7 < length; i7++) {
            this.coeffs[i7] = new BigDecimal(bigIntPolynomial.coeffs[i7]);
        }
    }
}
