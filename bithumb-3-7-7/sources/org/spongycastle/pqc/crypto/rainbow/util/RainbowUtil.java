package org.spongycastle.pqc.crypto.rainbow.util;

import java.lang.reflect.Array;
import kotlin.w0;

/* JADX INFO: loaded from: classes6.dex */
public class RainbowUtil {
    public static short[] convertArray(byte[] bArr) {
        short[] sArr = new short[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            sArr[i7] = (short) (bArr[i7] & w0.f144910d);
        }
        return sArr;
    }

    public static int[] convertArraytoInt(byte[] bArr) {
        int[] iArr = new int[bArr.length];
        for (int i7 = 0; i7 < bArr.length; i7++) {
            iArr[i7] = bArr[i7] & w0.f144910d;
        }
        return iArr;
    }

    public static byte[] convertIntArray(int[] iArr) {
        byte[] bArr = new byte[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            bArr[i7] = (byte) iArr[i7];
        }
        return bArr;
    }

    public static boolean equals(short[] sArr, short[] sArr2) {
        if (sArr.length != sArr2.length) {
            return false;
        }
        boolean z7 = true;
        for (int length = sArr.length - 1; length >= 0; length--) {
            z7 &= sArr[length] == sArr2[length];
        }
        return z7;
    }

    public static short[][] convertArray(byte[][] bArr) {
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, bArr.length, bArr[0].length);
        for (int i7 = 0; i7 < bArr.length; i7++) {
            for (int i8 = 0; i8 < bArr[0].length; i8++) {
                sArr[i7][i8] = (short) (bArr[i7][i8] & w0.f144910d);
            }
        }
        return sArr;
    }

    public static boolean equals(short[][] sArr, short[][] sArr2) {
        if (sArr.length != sArr2.length) {
            return false;
        }
        boolean zEquals = true;
        for (int length = sArr.length - 1; length >= 0; length--) {
            zEquals &= equals(sArr[length], sArr2[length]);
        }
        return zEquals;
    }

    public static boolean equals(short[][][] sArr, short[][][] sArr2) {
        if (sArr.length != sArr2.length) {
            return false;
        }
        boolean zEquals = true;
        for (int length = sArr.length - 1; length >= 0; length--) {
            zEquals &= equals(sArr[length], sArr2[length]);
        }
        return zEquals;
    }

    public static short[][][] convertArray(byte[][][] bArr) {
        int length = bArr.length;
        byte[][] bArr2 = bArr[0];
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, length, bArr2.length, bArr2[0].length);
        for (int i7 = 0; i7 < bArr.length; i7++) {
            for (int i8 = 0; i8 < bArr[0].length; i8++) {
                for (int i9 = 0; i9 < bArr[0][0].length; i9++) {
                    sArr[i7][i8][i9] = (short) (bArr[i7][i8][i9] & w0.f144910d);
                }
            }
        }
        return sArr;
    }

    public static byte[] convertArray(short[] sArr) {
        byte[] bArr = new byte[sArr.length];
        for (int i7 = 0; i7 < sArr.length; i7++) {
            bArr[i7] = (byte) sArr[i7];
        }
        return bArr;
    }

    public static byte[][] convertArray(short[][] sArr) {
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, sArr.length, sArr[0].length);
        for (int i7 = 0; i7 < sArr.length; i7++) {
            for (int i8 = 0; i8 < sArr[0].length; i8++) {
                bArr[i7][i8] = (byte) sArr[i7][i8];
            }
        }
        return bArr;
    }

    public static byte[][][] convertArray(short[][][] sArr) {
        int length = sArr.length;
        short[][] sArr2 = sArr[0];
        byte[][][] bArr = (byte[][][]) Array.newInstance((Class<?>) Byte.TYPE, length, sArr2.length, sArr2[0].length);
        for (int i7 = 0; i7 < sArr.length; i7++) {
            for (int i8 = 0; i8 < sArr[0].length; i8++) {
                for (int i9 = 0; i9 < sArr[0][0].length; i9++) {
                    bArr[i7][i8][i9] = (byte) sArr[i7][i8][i9];
                }
            }
        }
        return bArr;
    }
}
