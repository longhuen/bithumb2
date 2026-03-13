package com.raonsecure.license.a;

import com.raonsecure.license.F;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import kotlin.io.encoding.a;
import kotlin.w0;
import okio.k0;

/* JADX INFO: loaded from: classes4.dex */
public final class m {
    public static final byte[] encodingTable = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, oms_ab.f122604t, oms_ab.f122601o, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final /* synthetic */ byte[] anyValidIdentifierName = new byte[128];

    static {
        for (int i7 = 65; i7 <= 90; i7++) {
            anyValidIdentifierName[i7] = (byte) (i7 - 65);
        }
        for (int i8 = 97; i8 <= 122; i8++) {
            anyValidIdentifierName[i8] = (byte) (i8 - 71);
        }
        for (int i9 = 48; i9 <= 57; i9++) {
            anyValidIdentifierName[i9] = (byte) (i9 + 4);
        }
        byte[] bArr = anyValidIdentifierName;
        bArr[43] = 62;
        bArr[47] = k0.f150821a;
    }

    public static byte[] decode(byte[] bArr) throws F {
        int i7;
        if (bArr == null || bArr.length <= 0) {
            throw new F(-203);
        }
        if (bArr.length % 4 != 0) {
            throw new F(-202);
        }
        int length = bArr.length;
        int i8 = length - 2;
        byte[] bArr2 = bArr[i8] == 61 ? new byte[(((length / 4) - 1) * 3) + 1] : bArr[length + (-1)] == 61 ? new byte[(((length / 4) - 1) * 3) + 2] : new byte[(length / 4) * 3];
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i7 = length - 4;
            if (i9 >= i7) {
                break;
            }
            byte[] bArr3 = anyValidIdentifierName;
            byte b7 = bArr3[bArr[i9]];
            byte b8 = bArr3[bArr[i9 + 1]];
            byte b9 = bArr3[bArr[i9 + 2]];
            byte b10 = bArr3[bArr[i9 + 3]];
            bArr2[i10] = (byte) ((b7 << 2) | (b8 >> 4));
            bArr2[i10 + 1] = (byte) ((b8 << 4) | (b9 >> 2));
            i9 += 4;
            bArr2[i10 + 2] = (byte) (b10 | (b9 << 6));
            i10 += 3;
        }
        byte b11 = bArr[i8];
        if (b11 == 61) {
            byte[] bArr4 = anyValidIdentifierName;
            bArr2[bArr2.length - 1] = (byte) ((bArr4[bArr[length - 3]] >> 4) | (bArr4[bArr[i7]] << 2));
            return bArr2;
        }
        byte b12 = bArr[length - 1];
        if (b12 == 61) {
            byte[] bArr5 = anyValidIdentifierName;
            byte b13 = bArr5[bArr[i7]];
            byte b14 = bArr5[bArr[length - 3]];
            byte b15 = bArr5[b11];
            bArr2[bArr2.length - 2] = (byte) ((b13 << 2) | (b14 >> 4));
            bArr2[bArr2.length - 1] = (byte) ((b14 << 4) | (b15 >> 2));
            return bArr2;
        }
        byte[] bArr6 = anyValidIdentifierName;
        byte b16 = bArr6[bArr[i7]];
        byte b17 = bArr6[bArr[length - 3]];
        byte b18 = bArr6[b11];
        byte b19 = bArr6[b12];
        int length2 = bArr2.length;
        bArr2[length2 - 3] = (byte) ((b16 << 2) | (b17 >> 4));
        bArr2[length2 - 2] = (byte) ((b17 << 4) | (b18 >> 2));
        bArr2[length2 - 1] = (byte) ((b18 << 6) | b19);
        return bArr2;
    }

    public static byte[] encode(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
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
            byte[] bArr3 = encodingTable;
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
            byte[] bArr4 = encodingTable;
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
            byte[] bArr5 = encodingTable;
            bArr2[length4] = bArr5[(i13 >>> 2) & 63];
            bArr2[bArr2.length - 3] = bArr5[((i13 << 4) | (i14 >>> 4)) & 63];
            bArr2[bArr2.length - 2] = bArr5[(i14 << 2) & 63];
            bArr2[bArr2.length - 1] = a.f140210i;
        }
        return bArr2;
    }

    public static byte[] decode(String str) throws F {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return decode(str.getBytes());
    }
}
