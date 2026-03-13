package org.spongycastle.pqc.math.linearalgebra;

/* JADX INFO: loaded from: classes6.dex */
public final class CharUtils {
    private CharUtils() {
    }

    public static char[] clone(char[] cArr) {
        char[] cArr2 = new char[cArr.length];
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
        return cArr2;
    }

    public static boolean equals(char[] cArr, char[] cArr2) {
        if (cArr.length != cArr2.length) {
            return false;
        }
        boolean z7 = true;
        for (int length = cArr.length - 1; length >= 0; length--) {
            z7 &= cArr[length] == cArr2[length];
        }
        return z7;
    }

    public static byte[] toByteArray(char[] cArr) {
        byte[] bArr = new byte[cArr.length];
        for (int length = cArr.length - 1; length >= 0; length--) {
            bArr[length] = (byte) cArr[length];
        }
        return bArr;
    }

    public static byte[] toByteArrayForPBE(char[] cArr) {
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i7 = 0; i7 < cArr.length; i7++) {
            bArr[i7] = (byte) cArr[i7];
        }
        int i8 = length * 2;
        byte[] bArr2 = new byte[i8 + 2];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            bArr2[i10] = 0;
            bArr2[i10 + 1] = bArr[i9];
        }
        bArr2[i8] = 0;
        bArr2[i8 + 1] = 0;
        return bArr2;
    }
}
