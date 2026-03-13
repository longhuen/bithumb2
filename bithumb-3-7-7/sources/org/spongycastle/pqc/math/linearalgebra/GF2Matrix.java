package org.spongycastle.pqc.math.linearalgebra;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;
import java.security.SecureRandom;
import kotlin.w0;

/* JADX INFO: loaded from: classes6.dex */
public class GF2Matrix extends Matrix {
    private int length;
    private int[][] matrix;

    public GF2Matrix(byte[] bArr) {
        if (bArr.length < 9) {
            throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
        }
        this.numRows = LittleEndianConversions.OS2IP(bArr, 0);
        int iOS2IP = LittleEndianConversions.OS2IP(bArr, 4);
        this.numColumns = iOS2IP;
        int i7 = this.numRows;
        int i8 = ((iOS2IP + 7) >>> 3) * i7;
        if (i7 > 0) {
            int i9 = 8;
            if (i8 == bArr.length - 8) {
                int i10 = (iOS2IP + 31) >>> 5;
                this.length = i10;
                this.matrix = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, i10);
                int i11 = this.numColumns;
                int i12 = i11 >> 5;
                int i13 = i11 & 31;
                for (int i14 = 0; i14 < this.numRows; i14++) {
                    int i15 = 0;
                    while (i15 < i12) {
                        this.matrix[i14][i15] = LittleEndianConversions.OS2IP(bArr, i9);
                        i15++;
                        i9 += 4;
                    }
                    int i16 = 0;
                    while (i16 < i13) {
                        int[] iArr = this.matrix[i14];
                        iArr[i12] = ((bArr[i9] & w0.f144910d) << i16) ^ iArr[i12];
                        i16 += 8;
                        i9++;
                    }
                }
                return;
            }
        }
        throw new ArithmeticException("given array is not an encoded matrix over GF(2)");
    }

    private static void addToRow(int[] iArr, int[] iArr2, int i7) {
        for (int length = iArr2.length - 1; length >= i7; length--) {
            iArr2[length] = iArr[length] ^ iArr2[length];
        }
    }

    private void assignRandomLowerTriangularMatrix(int i7, SecureRandom secureRandom) {
        this.numRows = i7;
        this.numColumns = i7;
        int i8 = (i7 + 31) >>> 5;
        this.length = i8;
        this.matrix = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, i8);
        for (int i9 = 0; i9 < this.numRows; i9++) {
            int i10 = i9 >>> 5;
            int i11 = i9 & 31;
            int i12 = 31 - i11;
            int i13 = 1 << i11;
            for (int i14 = 0; i14 < i10; i14++) {
                this.matrix[i9][i14] = secureRandom.nextInt();
            }
            this.matrix[i9][i10] = i13 | (secureRandom.nextInt() >>> i12);
            while (true) {
                i10++;
                if (i10 < this.length) {
                    this.matrix[i9][i10] = 0;
                }
            }
        }
    }

    private void assignRandomRegularMatrix(int i7, SecureRandom secureRandom) {
        this.numRows = i7;
        this.numColumns = i7;
        int i8 = (i7 + 31) >>> 5;
        this.length = i8;
        this.matrix = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, i8);
        GF2Matrix gF2Matrix = (GF2Matrix) new GF2Matrix(i7, Matrix.MATRIX_TYPE_RANDOM_LT, secureRandom).rightMultiply(new GF2Matrix(i7, Matrix.MATRIX_TYPE_RANDOM_UT, secureRandom));
        int[] vector = new Permutation(i7, secureRandom).getVector();
        for (int i9 = 0; i9 < i7; i9++) {
            System.arraycopy(gF2Matrix.matrix[i9], 0, this.matrix[vector[i9]], 0, this.length);
        }
    }

    private void assignRandomUpperTriangularMatrix(int i7, SecureRandom secureRandom) {
        int i8;
        this.numRows = i7;
        this.numColumns = i7;
        int i9 = (i7 + 31) >>> 5;
        this.length = i9;
        this.matrix = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, i9);
        int i10 = i7 & 31;
        int i11 = i10 == 0 ? -1 : (1 << i10) - 1;
        for (int i12 = 0; i12 < this.numRows; i12++) {
            int i13 = i12 >>> 5;
            int i14 = i12 & 31;
            int i15 = 1 << i14;
            for (int i16 = 0; i16 < i13; i16++) {
                this.matrix[i12][i16] = 0;
            }
            this.matrix[i12][i13] = (secureRandom.nextInt() << i14) | i15;
            while (true) {
                i13++;
                i8 = this.length;
                if (i13 < i8) {
                    this.matrix[i12][i13] = secureRandom.nextInt();
                }
            }
            int[] iArr = this.matrix[i12];
            int i17 = i8 - 1;
            iArr[i17] = iArr[i17] & i11;
        }
    }

    private void assignUnitMatrix(int i7) {
        this.numRows = i7;
        this.numColumns = i7;
        int i8 = (i7 + 31) >>> 5;
        this.length = i8;
        int[] iArr = {i7, i8};
        this.matrix = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iArr);
        for (int i9 = 0; i9 < this.numRows; i9++) {
            for (int i10 = 0; i10 < this.length; i10++) {
                this.matrix[i9][i10] = 0;
            }
        }
        for (int i11 = 0; i11 < this.numRows; i11++) {
            this.matrix[i11][i11 >>> 5] = 1 << (i11 & 31);
        }
    }

    private void assignZeroMatrix(int i7, int i8) {
        this.numRows = i7;
        this.numColumns = i8;
        int i9 = (i8 + 31) >>> 5;
        this.length = i9;
        this.matrix = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, i9);
        for (int i10 = 0; i10 < this.numRows; i10++) {
            for (int i11 = 0; i11 < this.length; i11++) {
                this.matrix[i10][i11] = 0;
            }
        }
    }

    public static GF2Matrix[] createRandomRegularMatrixAndItsInverse(int i7, SecureRandom secureRandom) {
        int i8 = (i7 + 31) >> 5;
        GF2Matrix gF2Matrix = new GF2Matrix(i7, Matrix.MATRIX_TYPE_RANDOM_LT, secureRandom);
        GF2Matrix gF2Matrix2 = new GF2Matrix(i7, Matrix.MATRIX_TYPE_RANDOM_UT, secureRandom);
        GF2Matrix gF2Matrix3 = (GF2Matrix) gF2Matrix.rightMultiply(gF2Matrix2);
        Permutation permutation = new Permutation(i7, secureRandom);
        int[] vector = permutation.getVector();
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, i8);
        for (int i9 = 0; i9 < i7; i9++) {
            System.arraycopy(gF2Matrix3.matrix[vector[i9]], 0, iArr[i9], 0, i8);
        }
        GF2Matrix gF2Matrix4 = new GF2Matrix(i7, iArr);
        GF2Matrix gF2Matrix5 = new GF2Matrix(i7, 'I');
        int i10 = 0;
        while (i10 < i7) {
            int i11 = i10 >>> 5;
            int i12 = 1 << (i10 & 31);
            int i13 = i10 + 1;
            for (int i14 = i13; i14 < i7; i14++) {
                if ((gF2Matrix.matrix[i14][i11] & i12) != 0) {
                    for (int i15 = 0; i15 <= i11; i15++) {
                        int[][] iArr2 = gF2Matrix5.matrix;
                        int[] iArr3 = iArr2[i14];
                        iArr3[i15] = iArr3[i15] ^ iArr2[i10][i15];
                    }
                }
            }
            i10 = i13;
        }
        GF2Matrix gF2Matrix6 = new GF2Matrix(i7, 'I');
        for (int i16 = i7 - 1; i16 >= 0; i16--) {
            int i17 = i16 >>> 5;
            int i18 = 1 << (i16 & 31);
            for (int i19 = i16 - 1; i19 >= 0; i19--) {
                if ((gF2Matrix2.matrix[i19][i17] & i18) != 0) {
                    for (int i20 = i17; i20 < i8; i20++) {
                        int[][] iArr4 = gF2Matrix6.matrix;
                        int[] iArr5 = iArr4[i19];
                        iArr5[i20] = iArr4[i16][i20] ^ iArr5[i20];
                    }
                }
            }
        }
        return new GF2Matrix[]{gF2Matrix4, (GF2Matrix) gF2Matrix6.rightMultiply(gF2Matrix5.rightMultiply(permutation))};
    }

    private static void swapRows(int[][] iArr, int i7, int i8) {
        int[] iArr2 = iArr[i7];
        iArr[i7] = iArr[i8];
        iArr[i8] = iArr2;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public Matrix computeInverse() {
        int i7 = this.numRows;
        if (i7 != this.numColumns) {
            throw new ArithmeticException("Matrix is not invertible.");
        }
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i7, this.length);
        for (int i8 = this.numRows - 1; i8 >= 0; i8--) {
            iArr[i8] = IntUtils.clone(this.matrix[i8]);
        }
        int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.numRows, this.length);
        for (int i9 = this.numRows - 1; i9 >= 0; i9--) {
            iArr2[i9][i9 >> 5] = 1 << (i9 & 31);
        }
        for (int i10 = 0; i10 < this.numRows; i10++) {
            int i11 = i10 >> 5;
            int i12 = 1 << (i10 & 31);
            if ((iArr[i10][i11] & i12) == 0) {
                int i13 = i10 + 1;
                boolean z7 = false;
                while (i13 < this.numRows) {
                    if ((iArr[i13][i11] & i12) != 0) {
                        swapRows(iArr, i10, i13);
                        swapRows(iArr2, i10, i13);
                        i13 = this.numRows;
                        z7 = true;
                    }
                    i13++;
                }
                if (!z7) {
                    throw new ArithmeticException("Matrix is not invertible.");
                }
            }
            for (int i14 = this.numRows - 1; i14 >= 0; i14--) {
                if (i14 != i10) {
                    int[] iArr3 = iArr[i14];
                    if ((iArr3[i11] & i12) != 0) {
                        addToRow(iArr[i10], iArr3, i11);
                        addToRow(iArr2[i10], iArr2[i14], 0);
                    }
                }
            }
        }
        return new GF2Matrix(this.numColumns, iArr2);
    }

    public Matrix computeTranspose() {
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, this.numColumns, (this.numRows + 31) >>> 5);
        int i7 = 0;
        while (true) {
            int i8 = this.numRows;
            if (i7 >= i8) {
                return new GF2Matrix(i8, iArr);
            }
            for (int i9 = 0; i9 < this.numColumns; i9++) {
                int i10 = i7 >>> 5;
                int i11 = i7 & 31;
                if (((this.matrix[i7][i9 >>> 5] >>> (i9 & 31)) & 1) == 1) {
                    int[] iArr2 = iArr[i9];
                    iArr2[i10] = (1 << i11) | iArr2[i10];
                }
            }
            i7++;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GF2Matrix)) {
            return false;
        }
        GF2Matrix gF2Matrix = (GF2Matrix) obj;
        if (this.numRows != gF2Matrix.numRows || this.numColumns != gF2Matrix.numColumns || this.length != gF2Matrix.length) {
            return false;
        }
        for (int i7 = 0; i7 < this.numRows; i7++) {
            if (!IntUtils.equals(this.matrix[i7], gF2Matrix.matrix[i7])) {
                return false;
            }
        }
        return true;
    }

    public GF2Matrix extendLeftCompactForm() {
        int i7 = this.numColumns;
        int i8 = this.numRows;
        GF2Matrix gF2Matrix = new GF2Matrix(i8, i7 + i8);
        int i9 = this.numRows;
        int i10 = (i9 - 1) + this.numColumns;
        int i11 = i9 - 1;
        while (i11 >= 0) {
            System.arraycopy(this.matrix[i11], 0, gF2Matrix.matrix[i11], 0, this.length);
            int[] iArr = gF2Matrix.matrix[i11];
            int i12 = i10 >> 5;
            iArr[i12] = iArr[i12] | (1 << (i10 & 31));
            i11--;
            i10--;
        }
        return gF2Matrix;
    }

    public GF2Matrix extendRightCompactForm() {
        int i7;
        int i8 = this.numRows;
        GF2Matrix gF2Matrix = new GF2Matrix(i8, this.numColumns + i8);
        int i9 = this.numRows;
        int i10 = i9 >> 5;
        int i11 = i9 & 31;
        for (int i12 = i9 - 1; i12 >= 0; i12--) {
            int[] iArr = gF2Matrix.matrix[i12];
            int i13 = i12 >> 5;
            iArr[i13] = iArr[i13] | (1 << (i12 & 31));
            int i14 = 0;
            if (i11 != 0) {
                int i15 = i10;
                while (true) {
                    i7 = this.length;
                    if (i14 >= i7 - 1) {
                        break;
                    }
                    int i16 = this.matrix[i12][i14];
                    int[] iArr2 = gF2Matrix.matrix[i12];
                    int i17 = i15 + 1;
                    iArr2[i15] = iArr2[i15] | (i16 << i11);
                    iArr2[i17] = iArr2[i17] | (i16 >>> (32 - i11));
                    i14++;
                    i15 = i17;
                }
                int i18 = this.matrix[i12][i7 - 1];
                int[] iArr3 = gF2Matrix.matrix[i12];
                int i19 = i15 + 1;
                iArr3[i15] = iArr3[i15] | (i18 << i11);
                if (i19 < gF2Matrix.length) {
                    iArr3[i19] = iArr3[i19] | (i18 >>> (32 - i11));
                }
            } else {
                System.arraycopy(this.matrix[i12], 0, iArr, i10, this.length);
            }
        }
        return gF2Matrix;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public byte[] getEncoded() {
        int i7 = (this.numColumns + 7) >>> 3;
        int i8 = this.numRows;
        int i9 = 8;
        byte[] bArr = new byte[(i7 * i8) + 8];
        LittleEndianConversions.I2OSP(i8, bArr, 0);
        LittleEndianConversions.I2OSP(this.numColumns, bArr, 4);
        int i10 = this.numColumns;
        int i11 = i10 >>> 5;
        int i12 = i10 & 31;
        for (int i13 = 0; i13 < this.numRows; i13++) {
            int i14 = 0;
            while (i14 < i11) {
                LittleEndianConversions.I2OSP(this.matrix[i13][i14], bArr, i9);
                i14++;
                i9 += 4;
            }
            int i15 = 0;
            while (i15 < i12) {
                bArr[i9] = (byte) ((this.matrix[i13][i11] >>> i15) & 255);
                i15 += 8;
                i9++;
            }
        }
        return bArr;
    }

    public double getHammingWeight() {
        int i7 = this.numColumns & 31;
        int i8 = i7 == 0 ? this.length : this.length - 1;
        double d7 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d8 = 0.0d;
        for (int i9 = 0; i9 < this.numRows; i9++) {
            for (int i10 = 0; i10 < i8; i10++) {
                int i11 = this.matrix[i9][i10];
                for (int i12 = 0; i12 < 32; i12++) {
                    d7 += (double) ((i11 >>> i12) & 1);
                    d8 += 1.0d;
                }
            }
            int i13 = this.matrix[i9][this.length - 1];
            for (int i14 = 0; i14 < i7; i14++) {
                d7 += (double) ((i13 >>> i14) & 1);
                d8 += 1.0d;
            }
        }
        return d7 / d8;
    }

    public int[][] getIntArray() {
        return this.matrix;
    }

    public GF2Matrix getLeftSubMatrix() {
        int i7 = this.numColumns;
        int i8 = this.numRows;
        if (i7 <= i8) {
            throw new ArithmeticException("empty submatrix");
        }
        int i9 = (i8 + 31) >> 5;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i8, i9);
        int i10 = this.numRows;
        int i11 = (1 << (i10 & 31)) - 1;
        if (i11 == 0) {
            i11 = -1;
        }
        for (int i12 = i10 - 1; i12 >= 0; i12--) {
            System.arraycopy(this.matrix[i12], 0, iArr[i12], 0, i9);
            int[] iArr2 = iArr[i12];
            int i13 = i9 - 1;
            iArr2[i13] = iArr2[i13] & i11;
        }
        return new GF2Matrix(this.numRows, iArr);
    }

    public int getLength() {
        return this.length;
    }

    public GF2Matrix getRightSubMatrix() {
        int i7;
        int i8 = this.numColumns;
        int i9 = this.numRows;
        if (i8 <= i9) {
            throw new ArithmeticException("empty submatrix");
        }
        int i10 = i9 >> 5;
        int i11 = i9 & 31;
        GF2Matrix gF2Matrix = new GF2Matrix(i9, i8 - i9);
        for (int i12 = this.numRows - 1; i12 >= 0; i12--) {
            int i13 = 0;
            if (i11 != 0) {
                int i14 = i10;
                while (true) {
                    i7 = gF2Matrix.length;
                    if (i13 >= i7 - 1) {
                        break;
                    }
                    int[] iArr = gF2Matrix.matrix[i12];
                    int[] iArr2 = this.matrix[i12];
                    int i15 = i14 + 1;
                    iArr[i13] = (iArr2[i14] >>> i11) | (iArr2[i15] << (32 - i11));
                    i13++;
                    i14 = i15;
                }
                int[] iArr3 = gF2Matrix.matrix[i12];
                int[] iArr4 = this.matrix[i12];
                int i16 = i14 + 1;
                iArr3[i7 - 1] = iArr4[i14] >>> i11;
                if (i16 < this.length) {
                    int i17 = i7 - 1;
                    iArr3[i17] = iArr3[i17] | (iArr4[i16] << (32 - i11));
                }
            } else {
                System.arraycopy(this.matrix[i12], i10, gF2Matrix.matrix[i12], 0, gF2Matrix.length);
            }
        }
        return gF2Matrix;
    }

    public int[] getRow(int i7) {
        return this.matrix[i7];
    }

    public int hashCode() {
        int iHashCode = (((this.numRows * 31) + this.numColumns) * 31) + this.length;
        for (int i7 = 0; i7 < this.numRows; i7++) {
            iHashCode = (iHashCode * 31) + this.matrix[i7].hashCode();
        }
        return iHashCode;
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public boolean isZero() {
        for (int i7 = 0; i7 < this.numRows; i7++) {
            for (int i8 = 0; i8 < this.length; i8++) {
                if (this.matrix[i7][i8] != 0) {
                    return false;
                }
            }
        }
        return true;
    }

    public Matrix leftMultiply(Permutation permutation) {
        int[] vector = permutation.getVector();
        int length = vector.length;
        int i7 = this.numRows;
        if (length != i7) {
            throw new ArithmeticException("length mismatch");
        }
        int[][] iArr = new int[i7][];
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            iArr[i8] = IntUtils.clone(this.matrix[vector[i8]]);
        }
        return new GF2Matrix(this.numRows, iArr);
    }

    public Vector leftMultiplyLeftCompactForm(Vector vector) {
        if (!(vector instanceof GF2Vector)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        }
        if (vector.length != this.numRows) {
            throw new ArithmeticException("length mismatch");
        }
        int[] vecArray = ((GF2Vector) vector).getVecArray();
        int i7 = this.numRows;
        int[] iArr = new int[((this.numColumns + i7) + 31) >>> 5];
        int i8 = i7 >>> 5;
        int i9 = 0;
        for (int i10 = 0; i10 < i8; i10++) {
            int i11 = 1;
            do {
                if ((vecArray[i10] & i11) != 0) {
                    for (int i12 = 0; i12 < this.length; i12++) {
                        iArr[i12] = iArr[i12] ^ this.matrix[i9][i12];
                    }
                    int i13 = this.numColumns;
                    int i14 = (i13 + i9) >>> 5;
                    iArr[i14] = (1 << ((i13 + i9) & 31)) | iArr[i14];
                }
                i9++;
                i11 <<= 1;
            } while (i11 != 0);
        }
        int i15 = 1 << (this.numRows & 31);
        for (int i16 = 1; i16 != i15; i16 <<= 1) {
            if ((vecArray[i8] & i16) != 0) {
                for (int i17 = 0; i17 < this.length; i17++) {
                    iArr[i17] = iArr[i17] ^ this.matrix[i9][i17];
                }
                int i18 = this.numColumns;
                int i19 = (i18 + i9) >>> 5;
                iArr[i19] = (1 << ((i18 + i9) & 31)) | iArr[i19];
            }
            i9++;
        }
        return new GF2Vector(iArr, this.numRows + this.numColumns);
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public Matrix rightMultiply(Matrix matrix) {
        if (!(matrix instanceof GF2Matrix)) {
            throw new ArithmeticException("matrix is not defined over GF(2)");
        }
        if (matrix.numRows != this.numColumns) {
            throw new ArithmeticException("length mismatch");
        }
        GF2Matrix gF2Matrix = (GF2Matrix) matrix;
        GF2Matrix gF2Matrix2 = new GF2Matrix(this.numRows, matrix.numColumns);
        int i7 = this.numColumns & 31;
        int i8 = i7 == 0 ? this.length : this.length - 1;
        for (int i9 = 0; i9 < this.numRows; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i8; i11++) {
                int i12 = this.matrix[i9][i11];
                for (int i13 = 0; i13 < 32; i13++) {
                    if (((1 << i13) & i12) != 0) {
                        for (int i14 = 0; i14 < gF2Matrix.length; i14++) {
                            int[] iArr = gF2Matrix2.matrix[i9];
                            iArr[i14] = iArr[i14] ^ gF2Matrix.matrix[i10][i14];
                        }
                    }
                    i10++;
                }
            }
            int i15 = this.matrix[i9][this.length - 1];
            for (int i16 = 0; i16 < i7; i16++) {
                if (((1 << i16) & i15) != 0) {
                    for (int i17 = 0; i17 < gF2Matrix.length; i17++) {
                        int[] iArr2 = gF2Matrix2.matrix[i9];
                        iArr2[i17] = iArr2[i17] ^ gF2Matrix.matrix[i10][i17];
                    }
                }
                i10++;
            }
        }
        return gF2Matrix2;
    }

    public Vector rightMultiplyRightCompactForm(Vector vector) {
        int i7;
        if (!(vector instanceof GF2Vector)) {
            throw new ArithmeticException("vector is not defined over GF(2)");
        }
        if (vector.length != this.numColumns + this.numRows) {
            throw new ArithmeticException("length mismatch");
        }
        int[] vecArray = ((GF2Vector) vector).getVecArray();
        int i8 = this.numRows;
        int[] iArr = new int[(i8 + 31) >>> 5];
        int i9 = i8 >> 5;
        int i10 = i8 & 31;
        int i11 = 0;
        while (true) {
            int i12 = this.numRows;
            if (i11 >= i12) {
                return new GF2Vector(iArr, i12);
            }
            int i13 = i11 >> 5;
            int i14 = i11 & 31;
            int i15 = (vecArray[i13] >>> i14) & 1;
            if (i10 != 0) {
                int i16 = i9;
                int i17 = 0;
                while (true) {
                    i7 = this.length;
                    if (i17 >= i7 - 1) {
                        break;
                    }
                    int i18 = i16 + 1;
                    i15 ^= ((vecArray[i16] >>> i10) | (vecArray[i18] << (32 - i10))) & this.matrix[i11][i17];
                    i17++;
                    i16 = i18;
                }
                int i19 = i16 + 1;
                int i20 = vecArray[i16] >>> i10;
                if (i19 < vecArray.length) {
                    i20 |= vecArray[i19] << (32 - i10);
                }
                i15 ^= this.matrix[i11][i7 - 1] & i20;
            } else {
                int i21 = i9;
                int i22 = 0;
                while (i22 < this.length) {
                    i15 ^= vecArray[i21] & this.matrix[i11][i22];
                    i22++;
                    i21++;
                }
            }
            int i23 = 0;
            for (int i24 = 0; i24 < 32; i24++) {
                i23 ^= i15 & 1;
                i15 >>>= 1;
            }
            if (i23 == 1) {
                iArr[i13] = iArr[i13] | (1 << i14);
            }
            i11++;
        }
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public String toString() {
        int i7 = this.numColumns & 31;
        int i8 = i7 == 0 ? this.length : this.length - 1;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i9 = 0; i9 < this.numRows; i9++) {
            stringBuffer.append(i9 + ": ");
            for (int i10 = 0; i10 < i8; i10++) {
                int i11 = this.matrix[i9][i10];
                for (int i12 = 0; i12 < 32; i12++) {
                    if (((i11 >>> i12) & 1) == 0) {
                        stringBuffer.append('0');
                    } else {
                        stringBuffer.append('1');
                    }
                }
                stringBuffer.append(' ');
            }
            int i13 = this.matrix[i9][this.length - 1];
            for (int i14 = 0; i14 < i7; i14++) {
                if (((i13 >>> i14) & 1) == 0) {
                    stringBuffer.append('0');
                } else {
                    stringBuffer.append('1');
                }
            }
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public Vector leftMultiply(Vector vector) {
        if (vector instanceof GF2Vector) {
            if (vector.length == this.numRows) {
                int[] vecArray = ((GF2Vector) vector).getVecArray();
                int[] iArr = new int[this.length];
                int i7 = this.numRows;
                int i8 = i7 >> 5;
                int i9 = 1 << (i7 & 31);
                int i10 = 0;
                for (int i11 = 0; i11 < i8; i11++) {
                    int i12 = 1;
                    do {
                        if ((vecArray[i11] & i12) != 0) {
                            for (int i13 = 0; i13 < this.length; i13++) {
                                iArr[i13] = iArr[i13] ^ this.matrix[i10][i13];
                            }
                        }
                        i10++;
                        i12 <<= 1;
                    } while (i12 != 0);
                }
                for (int i14 = 1; i14 != i9; i14 <<= 1) {
                    if ((vecArray[i8] & i14) != 0) {
                        for (int i15 = 0; i15 < this.length; i15++) {
                            iArr[i15] = iArr[i15] ^ this.matrix[i10][i15];
                        }
                    }
                    i10++;
                }
                return new GF2Vector(iArr, this.numColumns);
            }
            throw new ArithmeticException("length mismatch");
        }
        throw new ArithmeticException("vector is not defined over GF(2)");
    }

    public GF2Matrix(int i7, int[][] iArr) {
        int[] iArr2 = iArr[0];
        if (iArr2.length == ((i7 + 31) >> 5)) {
            this.numColumns = i7;
            this.numRows = iArr.length;
            this.length = iArr2.length;
            int i8 = i7 & 31;
            int i9 = i8 == 0 ? -1 : (1 << i8) - 1;
            for (int i10 = 0; i10 < this.numRows; i10++) {
                int[] iArr3 = iArr[i10];
                int i11 = this.length - 1;
                iArr3[i11] = iArr3[i11] & i9;
            }
            this.matrix = iArr;
            return;
        }
        throw new ArithmeticException("Int array does not match given number of columns.");
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public Matrix rightMultiply(Permutation permutation) {
        int[] vector = permutation.getVector();
        int length = vector.length;
        int i7 = this.numColumns;
        if (length == i7) {
            GF2Matrix gF2Matrix = new GF2Matrix(this.numRows, i7);
            for (int i8 = this.numColumns - 1; i8 >= 0; i8--) {
                int i9 = i8 >>> 5;
                int i10 = i8 & 31;
                int i11 = vector[i8];
                int i12 = i11 >>> 5;
                int i13 = i11 & 31;
                for (int i14 = this.numRows - 1; i14 >= 0; i14--) {
                    int[] iArr = gF2Matrix.matrix[i14];
                    iArr[i9] = iArr[i9] | (((this.matrix[i14][i12] >>> i13) & 1) << i10);
                }
            }
            return gF2Matrix;
        }
        throw new ArithmeticException("length mismatch");
    }

    public GF2Matrix(int i7, char c7) {
        this(i7, c7, new SecureRandom());
    }

    public GF2Matrix(int i7, char c7, SecureRandom secureRandom) {
        if (i7 <= 0) {
            throw new ArithmeticException("Size of matrix is non-positive.");
        }
        if (c7 == 'I') {
            assignUnitMatrix(i7);
            return;
        }
        if (c7 == 'L') {
            assignRandomLowerTriangularMatrix(i7, secureRandom);
            return;
        }
        if (c7 == 'R') {
            assignRandomRegularMatrix(i7, secureRandom);
        } else if (c7 == 'U') {
            assignRandomUpperTriangularMatrix(i7, secureRandom);
        } else {
            if (c7 == 'Z') {
                assignZeroMatrix(i7, i7);
                return;
            }
            throw new ArithmeticException("Unknown matrix type.");
        }
    }

    @Override // org.spongycastle.pqc.math.linearalgebra.Matrix
    public Vector rightMultiply(Vector vector) {
        if (vector instanceof GF2Vector) {
            if (vector.length == this.numColumns) {
                int[] vecArray = ((GF2Vector) vector).getVecArray();
                int[] iArr = new int[(this.numRows + 31) >>> 5];
                int i7 = 0;
                while (true) {
                    int i8 = this.numRows;
                    if (i7 < i8) {
                        int i9 = 0;
                        for (int i10 = 0; i10 < this.length; i10++) {
                            i9 ^= this.matrix[i7][i10] & vecArray[i10];
                        }
                        int i11 = 0;
                        for (int i12 = 0; i12 < 32; i12++) {
                            i11 ^= (i9 >>> i12) & 1;
                        }
                        if (i11 == 1) {
                            int i13 = i7 >>> 5;
                            iArr[i13] = iArr[i13] | (1 << (i7 & 31));
                        }
                        i7++;
                    } else {
                        return new GF2Vector(iArr, i8);
                    }
                }
            } else {
                throw new ArithmeticException("length mismatch");
            }
        } else {
            throw new ArithmeticException("vector is not defined over GF(2)");
        }
    }

    public GF2Matrix(GF2Matrix gF2Matrix) {
        this.numColumns = gF2Matrix.getNumColumns();
        this.numRows = gF2Matrix.getNumRows();
        this.length = gF2Matrix.length;
        this.matrix = new int[gF2Matrix.matrix.length][];
        int i7 = 0;
        while (true) {
            int[][] iArr = this.matrix;
            if (i7 >= iArr.length) {
                return;
            }
            iArr[i7] = IntUtils.clone(gF2Matrix.matrix[i7]);
            i7++;
        }
    }

    private GF2Matrix(int i7, int i8) {
        if (i8 > 0 && i7 > 0) {
            assignZeroMatrix(i7, i8);
            return;
        }
        throw new ArithmeticException("size of matrix is non-positive");
    }
}
