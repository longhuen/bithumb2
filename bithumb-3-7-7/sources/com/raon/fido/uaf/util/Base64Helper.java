package com.raon.fido.uaf.util;

/* JADX INFO: loaded from: classes4.dex */
public class Base64Helper {
    public static byte[] M(byte[] bArr) {
        return Base64.M(bArr, 2);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static byte[] m437c(byte[] bArr) {
        return Base64.m435c(bArr, 0);
    }

    public static byte[] c(String str) {
        return Base64.c(str, 0);
    }

    public static String c(byte[] bArr) {
        return Base64.c(bArr, 2);
    }
}
