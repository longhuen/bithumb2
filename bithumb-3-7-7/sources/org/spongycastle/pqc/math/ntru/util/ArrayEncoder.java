package org.spongycastle.pqc.math.ntru.util;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.spongycastle.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class ArrayEncoder {
    private static final int[] COEFF1_TABLE = {0, 0, 0, 1, 1, 1, -1, -1};
    private static final int[] COEFF2_TABLE = {0, 1, -1, 0, 1, -1, 0, 1};
    private static final int[] BIT1_TABLE = {1, 1, 1, 0, 0, 0, 1, 0, 1};
    private static final int[] BIT2_TABLE = {1, 1, 1, 1, 0, 0, 0, 1, 0};
    private static final int[] BIT3_TABLE = {1, 0, 1, 0, 0, 1, 1, 1, 0};

    public static int[] decodeMod3Sves(byte[] bArr, int i7) {
        int[] iArr = new int[i7];
        int i8 = 0;
        int i9 = 0;
        while (i8 < bArr.length * 8) {
            int bit = getBit(bArr, i8);
            int i10 = i8 + 2;
            int bit2 = getBit(bArr, i8 + 1);
            i8 += 3;
            int bit3 = (bit * 4) + (bit2 * 2) + getBit(bArr, i10);
            int i11 = i9 + 1;
            iArr[i9] = COEFF1_TABLE[bit3];
            i9 += 2;
            iArr[i11] = COEFF2_TABLE[bit3];
            if (i9 > i7 - 2) {
                break;
            }
        }
        return iArr;
    }

    public static int[] decodeMod3Tight(byte[] bArr, int i7) {
        BigInteger bigInteger = new BigInteger(1, bArr);
        int[] iArr = new int[i7];
        for (int i8 = 0; i8 < i7; i8++) {
            int iIntValue = bigInteger.mod(BigInteger.valueOf(3L)).intValue();
            int i9 = iIntValue - 1;
            iArr[i8] = i9;
            if (i9 > 1) {
                iArr[i8] = iIntValue - 4;
            }
            bigInteger = bigInteger.divide(BigInteger.valueOf(3L));
        }
        return iArr;
    }

    public static int[] decodeModQ(byte[] bArr, int i7, int i8) {
        int[] iArr = new int[i7];
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i8);
        int i9 = i7 * iNumberOfLeadingZeros;
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            if (i11 > 0 && i11 % iNumberOfLeadingZeros == 0) {
                i10++;
            }
            iArr[i10] = iArr[i10] + (getBit(bArr, i11) << (i11 % iNumberOfLeadingZeros));
        }
        return iArr;
    }

    public static byte[] encodeMod3Sves(int[] iArr) {
        byte[] bArr = new byte[((((iArr.length * 3) + 1) / 2) + 7) / 8];
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i7 < (iArr.length / 2) * 2) {
            int i10 = i7 + 1;
            int i11 = iArr[i7] + 1;
            i7 += 2;
            int i12 = iArr[i10] + 1;
            if (i11 == 0 && i12 == 0) {
                throw new IllegalStateException("Illegal encoding!");
            }
            int i13 = (i11 * 3) + i12;
            int[] iArr2 = {BIT1_TABLE[i13], BIT2_TABLE[i13], BIT3_TABLE[i13]};
            for (int i14 = 0; i14 < 3; i14++) {
                bArr[i9] = (byte) (bArr[i9] | (iArr2[i14] << i8));
                if (i8 == 7) {
                    i9++;
                    i8 = 0;
                } else {
                    i8++;
                }
            }
        }
        return bArr;
    }

    public static byte[] encodeMod3Tight(int[] iArr) {
        BigInteger bigIntegerAdd = BigInteger.ZERO;
        for (int length = iArr.length - 1; length >= 0; length--) {
            bigIntegerAdd = bigIntegerAdd.multiply(BigInteger.valueOf(3L)).add(BigInteger.valueOf(iArr[length] + 1));
        }
        int iBitLength = (BigInteger.valueOf(3L).pow(iArr.length).bitLength() + 7) / 8;
        byte[] byteArray = bigIntegerAdd.toByteArray();
        if (byteArray.length >= iBitLength) {
            return byteArray.length > iBitLength ? Arrays.copyOfRange(byteArray, 1, byteArray.length) : byteArray;
        }
        byte[] bArr = new byte[iBitLength];
        System.arraycopy(byteArray, 0, bArr, iBitLength - byteArray.length, byteArray.length);
        return bArr;
    }

    public static byte[] encodeModQ(int[] iArr, int i7) {
        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i7);
        byte[] bArr = new byte[((iArr.length * iNumberOfLeadingZeros) + 7) / 8];
        int i8 = 0;
        int i9 = 0;
        for (int i10 : iArr) {
            for (int i11 = 0; i11 < iNumberOfLeadingZeros; i11++) {
                bArr[i9] = (byte) ((((i10 >> i11) & 1) << i8) | bArr[i9]);
                if (i8 == 7) {
                    i9++;
                    i8 = 0;
                } else {
                    i8++;
                }
            }
        }
        return bArr;
    }

    private static int getBit(byte[] bArr, int i7) {
        return ((bArr[i7 / 8] & 255) >> (i7 % 8)) & 1;
    }

    public static int[] decodeMod3Tight(InputStream inputStream, int i7) throws IOException {
        return decodeMod3Tight(Util.readFullLength(inputStream, (int) Math.ceil(((((double) i7) * Math.log(3.0d)) / Math.log(2.0d)) / 8.0d)), i7);
    }

    public static int[] decodeModQ(InputStream inputStream, int i7, int i8) throws IOException {
        return decodeModQ(Util.readFullLength(inputStream, (((31 - Integer.numberOfLeadingZeros(i8)) * i7) + 7) / 8), i7, i8);
    }
}
