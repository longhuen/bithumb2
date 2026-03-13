package org.spongycastle.crypto.util;

import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.w0;

/* JADX INFO: loaded from: classes6.dex */
public abstract class Pack {
    public static int bigEndianToInt(byte[] bArr, int i7) {
        return (bArr[i7 + 3] & w0.f144910d) | (bArr[i7] << oms_ab.f122600i) | ((bArr[i7 + 1] & w0.f144910d) << 16) | ((bArr[i7 + 2] & w0.f144910d) << 8);
    }

    public static long bigEndianToLong(byte[] bArr, int i7) {
        int iBigEndianToInt = bigEndianToInt(bArr, i7);
        return (((long) bigEndianToInt(bArr, i7 + 4)) & 4294967295L) | ((((long) iBigEndianToInt) & 4294967295L) << 32);
    }

    public static byte[] intToBigEndian(int i7) {
        byte[] bArr = new byte[4];
        intToBigEndian(i7, bArr, 0);
        return bArr;
    }

    public static byte[] intToLittleEndian(int i7) {
        byte[] bArr = new byte[4];
        intToLittleEndian(i7, bArr, 0);
        return bArr;
    }

    public static int littleEndianToInt(byte[] bArr, int i7) {
        return (bArr[i7 + 3] << oms_ab.f122600i) | (bArr[i7] & w0.f144910d) | ((bArr[i7 + 1] & w0.f144910d) << 8) | ((bArr[i7 + 2] & w0.f144910d) << 16);
    }

    public static long littleEndianToLong(byte[] bArr, int i7) {
        return ((((long) littleEndianToInt(bArr, i7 + 4)) & 4294967295L) << 32) | (((long) littleEndianToInt(bArr, i7)) & 4294967295L);
    }

    public static byte[] longToBigEndian(long j7) {
        byte[] bArr = new byte[8];
        longToBigEndian(j7, bArr, 0);
        return bArr;
    }

    public static byte[] longToLittleEndian(long j7) {
        byte[] bArr = new byte[8];
        longToLittleEndian(j7, bArr, 0);
        return bArr;
    }

    public static void bigEndianToLong(byte[] bArr, int i7, long[] jArr) {
        for (int i8 = 0; i8 < jArr.length; i8++) {
            jArr[i8] = bigEndianToLong(bArr, i7);
            i7 += 8;
        }
    }

    public static void intToBigEndian(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) (i7 >>> 24);
        bArr[i8 + 1] = (byte) (i7 >>> 16);
        bArr[i8 + 2] = (byte) (i7 >>> 8);
        bArr[i8 + 3] = (byte) i7;
    }

    public static void intToLittleEndian(int i7, byte[] bArr, int i8) {
        bArr[i8] = (byte) i7;
        bArr[i8 + 1] = (byte) (i7 >>> 8);
        bArr[i8 + 2] = (byte) (i7 >>> 16);
        bArr[i8 + 3] = (byte) (i7 >>> 24);
    }

    public static void littleEndianToLong(byte[] bArr, int i7, long[] jArr) {
        for (int i8 = 0; i8 < jArr.length; i8++) {
            jArr[i8] = littleEndianToLong(bArr, i7);
            i7 += 8;
        }
    }

    public static void longToBigEndian(long j7, byte[] bArr, int i7) {
        intToBigEndian((int) (j7 >>> 32), bArr, i7);
        intToBigEndian((int) (j7 & 4294967295L), bArr, i7 + 4);
    }

    public static void longToLittleEndian(long j7, byte[] bArr, int i7) {
        intToLittleEndian((int) (4294967295L & j7), bArr, i7);
        intToLittleEndian((int) (j7 >>> 32), bArr, i7 + 4);
    }

    public static void bigEndianToInt(byte[] bArr, int i7, int[] iArr) {
        for (int i8 = 0; i8 < iArr.length; i8++) {
            iArr[i8] = bigEndianToInt(bArr, i7);
            i7 += 4;
        }
    }

    public static void littleEndianToInt(byte[] bArr, int i7, int[] iArr) {
        for (int i8 = 0; i8 < iArr.length; i8++) {
            iArr[i8] = littleEndianToInt(bArr, i7);
            i7 += 4;
        }
    }

    public static byte[] longToBigEndian(long[] jArr) {
        byte[] bArr = new byte[jArr.length * 8];
        longToBigEndian(jArr, bArr, 0);
        return bArr;
    }

    public static byte[] longToLittleEndian(long[] jArr) {
        byte[] bArr = new byte[jArr.length * 8];
        longToLittleEndian(jArr, bArr, 0);
        return bArr;
    }

    public static byte[] intToBigEndian(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        intToBigEndian(iArr, bArr, 0);
        return bArr;
    }

    public static byte[] intToLittleEndian(int[] iArr) {
        byte[] bArr = new byte[iArr.length * 4];
        intToLittleEndian(iArr, bArr, 0);
        return bArr;
    }

    public static void littleEndianToInt(byte[] bArr, int i7, int[] iArr, int i8, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            iArr[i8 + i10] = littleEndianToInt(bArr, i7);
            i7 += 4;
        }
    }

    public static void longToBigEndian(long[] jArr, byte[] bArr, int i7) {
        for (long j7 : jArr) {
            longToBigEndian(j7, bArr, i7);
            i7 += 8;
        }
    }

    public static void longToLittleEndian(long[] jArr, byte[] bArr, int i7) {
        for (long j7 : jArr) {
            longToLittleEndian(j7, bArr, i7);
            i7 += 8;
        }
    }

    public static void intToBigEndian(int[] iArr, byte[] bArr, int i7) {
        for (int i8 : iArr) {
            intToBigEndian(i8, bArr, i7);
            i7 += 4;
        }
    }

    public static void intToLittleEndian(int[] iArr, byte[] bArr, int i7) {
        for (int i8 : iArr) {
            intToLittleEndian(i8, bArr, i7);
            i7 += 4;
        }
    }
}
