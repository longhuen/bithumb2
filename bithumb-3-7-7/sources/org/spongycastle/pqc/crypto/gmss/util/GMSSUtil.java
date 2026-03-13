package org.spongycastle.pqc.crypto.gmss.util;

import kotlin.w0;

/* JADX INFO: loaded from: classes6.dex */
public class GMSSUtil {
    public int bytesToIntLittleEndian(byte[] bArr) {
        return ((bArr[3] & w0.f144910d) << 24) | (bArr[0] & w0.f144910d) | ((bArr[1] & w0.f144910d) << 8) | ((bArr[2] & w0.f144910d) << 16);
    }

    public byte[] concatenateArray(byte[][] bArr) {
        byte[] bArr2 = new byte[bArr.length * bArr[0].length];
        int length = 0;
        for (int i7 = 0; i7 < bArr.length; i7++) {
            byte[] bArr3 = bArr[i7];
            System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
            length += bArr[i7].length;
        }
        return bArr2;
    }

    public int getLog(int i7) {
        int i8 = 1;
        int i9 = 2;
        while (i9 < i7) {
            i9 <<= 1;
            i8++;
        }
        return i8;
    }

    public byte[] intToBytesLittleEndian(int i7) {
        return new byte[]{(byte) (i7 & 255), (byte) ((i7 >> 8) & 255), (byte) ((i7 >> 16) & 255), (byte) ((i7 >> 24) & 255)};
    }

    public void printArray(String str, byte[][] bArr) {
        System.out.println(str);
        int i7 = 0;
        for (byte[] bArr2 : bArr) {
            for (int i8 = 0; i8 < bArr[0].length; i8++) {
                System.out.println(i7 + "; " + ((int) bArr2[i8]));
                i7++;
            }
        }
    }

    public boolean testPowerOfTwo(int i7) {
        int i8 = 1;
        while (i8 < i7) {
            i8 <<= 1;
        }
        return i7 == i8;
    }

    public int bytesToIntLittleEndian(byte[] bArr, int i7) {
        int i8 = ((bArr[i7 + 1] & w0.f144910d) << 8) | (bArr[i7] & w0.f144910d);
        return ((bArr[i7 + 3] & w0.f144910d) << 24) | i8 | ((bArr[i7 + 2] & w0.f144910d) << 16);
    }

    public void printArray(String str, byte[] bArr) {
        System.out.println(str);
        int i7 = 0;
        for (byte b7 : bArr) {
            System.out.println(i7 + "; " + ((int) b7));
            i7++;
        }
    }
}
