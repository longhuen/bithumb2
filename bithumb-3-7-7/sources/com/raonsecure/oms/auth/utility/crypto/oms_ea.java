package com.raonsecure.oms.auth.utility.crypto;

import kotlin.io.encoding.a;
import kotlin.w0;
import okio.k0;

/* JADX INFO: loaded from: classes5.dex */
public class oms_ea {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final byte[] f122673x = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte[] f122672u = new byte[128];

    static {
        for (int i7 = 65; i7 <= 90; i7++) {
            f122672u[i7] = (byte) (i7 - 65);
        }
        for (int i8 = 97; i8 <= 122; i8++) {
            f122672u[i8] = (byte) (i8 - 71);
        }
        for (int i9 = 48; i9 <= 57; i9++) {
            f122672u[i9] = (byte) (i9 + 4);
        }
        byte[] bArr = f122672u;
        bArr[43] = 62;
        bArr[47] = k0.f150821a;
    }

    public static byte[] L(byte[] bArr) {
        int length = bArr.length % 3;
        byte[] bArr2 = length == 0 ? new byte[(bArr.length * 4) / 3] : new byte[((bArr.length / 3) + 1) * 4];
        int length2 = bArr.length - length;
        int i7 = 0;
        int i8 = 0;
        while (i7 < length2) {
            int i9 = bArr[i7] & w0.f144910d;
            int i10 = bArr[i7 + 1] & w0.f144910d;
            byte b7 = bArr[i7 + 2];
            int i11 = b7 & w0.f144910d;
            byte[] bArr3 = f122673x;
            bArr2[i8] = bArr3[(i9 >>> 2) & 63];
            bArr2[i8 + 1] = bArr3[((i9 << 4) | (i10 >>> 4)) & 63];
            bArr2[i8 + 2] = bArr3[((i10 << 2) | (i11 >>> 6)) & 63];
            i7 += 3;
            bArr2[i8 + 3] = bArr3[b7 & k0.f150821a];
            i8 += 4;
        }
        if (length == 1) {
            int i12 = bArr[bArr.length - 1] & w0.f144910d;
            int length3 = bArr2.length - 4;
            byte[] bArr4 = f122673x;
            bArr2[length3] = bArr4[(i12 >>> 2) & 63];
            bArr2[bArr2.length - 3] = bArr4[(i12 << 4) & 63];
            bArr2[bArr2.length - 2] = a.f140210i;
            bArr2[bArr2.length - 1] = a.f140210i;
            return bArr2;
        }
        if (length == 2) {
            int i13 = bArr[bArr.length - 2] & w0.f144910d;
            int i14 = bArr[bArr.length - 1] & w0.f144910d;
            int length4 = bArr2.length - 4;
            byte[] bArr5 = f122673x;
            bArr2[length4] = bArr5[(i13 >>> 2) & 63];
            bArr2[bArr2.length - 3] = bArr5[((i13 << 4) | (i14 >>> 4)) & 63];
            bArr2[bArr2.length - 2] = bArr5[(i14 << 2) & 63];
            bArr2[bArr2.length - 1] = a.f140210i;
        }
        return bArr2;
    }

    public static byte[] m(byte[] bArr) {
        byte[] bArr2 = bArr[bArr.length + (-2)] == 61 ? new byte[(((bArr.length / 4) - 1) * 3) + 1] : bArr[bArr.length + (-1)] == 61 ? new byte[(((bArr.length / 4) - 1) * 3) + 2] : new byte[(bArr.length / 4) * 3];
        int i7 = 0;
        int i8 = 0;
        while (i7 < bArr.length - 4) {
            byte[] bArr3 = f122672u;
            byte b7 = bArr3[bArr[i7]];
            byte b8 = bArr3[bArr[i7 + 1]];
            byte b9 = bArr3[bArr[i7 + 2]];
            byte b10 = bArr3[bArr[i7 + 3]];
            bArr2[i8] = (byte) ((b7 << 2) | (b8 >> 4));
            bArr2[i8 + 1] = (byte) ((b8 << 4) | (b9 >> 2));
            i7 += 4;
            bArr2[i8 + 2] = (byte) (b10 | (b9 << 6));
            i8 += 3;
        }
        if (bArr[bArr.length - 2] == 61) {
            byte[] bArr4 = f122672u;
            bArr2[bArr2.length - 1] = (byte) ((bArr4[bArr[bArr.length - 3]] >> 4) | (bArr4[bArr[bArr.length - 4]] << 2));
            return bArr2;
        }
        if (bArr[bArr.length - 1] == 61) {
            byte[] bArr5 = f122672u;
            byte b11 = bArr5[bArr[bArr.length - 4]];
            byte b12 = bArr5[bArr[bArr.length - 3]];
            byte b13 = bArr5[bArr[bArr.length - 2]];
            bArr2[bArr2.length - 2] = (byte) ((b11 << 2) | (b12 >> 4));
            bArr2[bArr2.length - 1] = (byte) ((b13 >> 2) | (b12 << 4));
            return bArr2;
        }
        byte[] bArr6 = f122672u;
        byte b14 = bArr6[bArr[bArr.length - 4]];
        byte b15 = bArr6[bArr[bArr.length - 3]];
        byte b16 = bArr6[bArr[bArr.length - 2]];
        byte b17 = bArr6[bArr[bArr.length - 1]];
        bArr2[bArr2.length - 3] = (byte) ((b14 << 2) | (b15 >> 4));
        bArr2[bArr2.length - 2] = (byte) ((b15 << 4) | (b16 >> 2));
        bArr2[bArr2.length - 1] = (byte) (b17 | (b16 << 6));
        return bArr2;
    }

    public static byte[] L(String str) {
        byte[] bArr;
        if (str.charAt(str.length() - 2) == '=') {
            bArr = new byte[(((str.length() / 4) - 1) * 3) + 1];
        } else if (str.charAt(str.length() - 1) == '=') {
            bArr = new byte[(((str.length() / 4) - 1) * 3) + 2];
        } else {
            bArr = new byte[(str.length() / 4) * 3];
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < str.length() - 4) {
            byte[] bArr2 = f122672u;
            byte b7 = bArr2[str.charAt(i7)];
            byte b8 = bArr2[str.charAt(i7 + 1)];
            byte b9 = bArr2[str.charAt(i7 + 2)];
            byte b10 = bArr2[str.charAt(i7 + 3)];
            bArr[i8] = (byte) ((b7 << 2) | (b8 >> 4));
            bArr[i8 + 1] = (byte) ((b8 << 4) | (b9 >> 2));
            i7 += 4;
            bArr[i8 + 2] = (byte) (b10 | (b9 << 6));
            i8 += 3;
        }
        if (str.charAt(str.length() - 2) == '=') {
            byte[] bArr3 = f122672u;
            bArr[bArr.length - 1] = (byte) ((bArr3[str.charAt(str.length() - 3)] >> 4) | (bArr3[str.charAt(str.length() - 4)] << 2));
            return bArr;
        }
        if (str.charAt(str.length() - 1) == '=') {
            byte[] bArr4 = f122672u;
            byte b11 = bArr4[str.charAt(str.length() - 4)];
            byte b12 = bArr4[str.charAt(str.length() - 3)];
            byte b13 = bArr4[str.charAt(str.length() - 2)];
            bArr[bArr.length - 2] = (byte) ((b11 << 2) | (b12 >> 4));
            bArr[bArr.length - 1] = (byte) ((b13 >> 2) | (b12 << 4));
            return bArr;
        }
        byte[] bArr5 = f122672u;
        byte b14 = bArr5[str.charAt(str.length() - 4)];
        byte b15 = bArr5[str.charAt(str.length() - 3)];
        byte b16 = bArr5[str.charAt(str.length() - 2)];
        byte b17 = bArr5[str.charAt(str.length() - 1)];
        bArr[bArr.length - 3] = (byte) ((b14 << 2) | (b15 >> 4));
        bArr[bArr.length - 2] = (byte) ((b15 << 4) | (b16 >> 2));
        bArr[bArr.length - 1] = (byte) (b17 | (b16 << 6));
        return bArr;
    }
}
