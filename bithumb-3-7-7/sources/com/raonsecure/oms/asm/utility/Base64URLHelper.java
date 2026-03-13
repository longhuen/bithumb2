package com.raonsecure.oms.asm.utility;

/* JADX INFO: loaded from: classes5.dex */
public class Base64URLHelper {
    public static byte[] decode(byte[] bArr) {
        return oms_xc.m(bArr, 8);
    }

    public static byte[] encode(byte[] bArr) {
        return oms_xc.m605L(bArr, 11);
    }

    public static String encodeToString(byte[] bArr) {
        return oms_xc.L(bArr, 11);
    }

    public static byte[] decode(String str) {
        return oms_xc.L(str, 8);
    }
}
