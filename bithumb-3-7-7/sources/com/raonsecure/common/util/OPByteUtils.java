package com.raonsecure.common.util;

import com.raonsecure.common.constant.OPAuthnrResultCode;
import com.raonsecure.common.property.OPProperty;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class OPByteUtils {
    public static String byteArrayToHexString(byte[] bArr) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        String[] strArr = {"0", "1", "2", "3", "4", "5", "6", "7", "8", OPProperty.BIZ_TOKENSELECT_9, OPAuthnrResultCode.m("\u0004"), OPAuthnrResultCode.m("\u0007"), OPAuthnrResultCode.m("\u0006"), OPAuthnrResultCode.m("\u0001"), OPAuthnrResultCode.m("\u0000"), OPAuthnrResultCode.m("\u0003")};
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        int i7 = 0;
        while (i7 < bArr.length) {
            stringBuffer.append(strArr[(byte) (((byte) (((byte) (bArr[i7] & 240)) >>> 4)) & 15)]);
            byte b7 = (byte) (bArr[i7] & 15);
            i7++;
            stringBuffer.append(strArr[b7]);
        }
        return new String(stringBuffer);
    }

    public static boolean compareByteArray(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }

    public static void copyByteArray(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    public static void initByteArray(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    public static boolean isEmptyByteArray(byte[] bArr) {
        return bArr == null || bArr.length <= 0;
    }

    public static boolean isEmptyString(String str) {
        return str == null || str.isEmpty();
    }
}
