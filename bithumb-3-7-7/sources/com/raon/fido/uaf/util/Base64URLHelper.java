package com.raon.fido.uaf.util;

/* JADX INFO: loaded from: classes4.dex */
public class Base64URLHelper {
    public static byte[] M(byte[] bArr) {
        return Base64.M(bArr, 11);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static byte[] m438c(byte[] bArr) {
        return Base64.m435c(bArr, 8);
    }

    public static byte[] c(String str) {
        return Base64.c(str, 8);
    }

    public static String c(byte[] bArr) {
        return Base64.c(bArr, 11);
    }
}
