package com.raonsecure.oms.auth.utility.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class oms_va {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f122938u = "lumen";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final boolean f122939x = true;

    public static char L(int i7, int i8) {
        if (i7 >= i8 || i7 < 0 || i8 < 2 || i8 > 36) {
            return (char) 0;
        }
        return (char) (i7 < 10 ? i7 + 48 : i7 + 87);
    }

    public static void j(String str, String str2) {
    }

    public static void m(String str) {
    }

    public static void L(String str) {
    }

    public static void m(String str, String str2) {
    }

    public static void L(String str, String str2) {
    }

    public static void L(String str, byte[] bArr) {
    }

    public static void L(String str, byte[] bArr, int i7, int i8) {
    }

    public static void L(byte[] bArr) {
    }

    public static boolean L(char c7) {
        if (c7 <= 159) {
            return c7 <= 31 || c7 >= 127;
        }
        return false;
    }
}
