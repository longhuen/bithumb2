package com.softsecurity.transkey.sha;

import com.softsecurity.transkey.C6897a;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f127110a = "SSCrypto_HMACSHA";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f127111b = "HmacSHA256";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f127112c = 64;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f127113d = "HmacSHA1";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f127114e = 40;

    public static int a() {
        return C6897a.f126415b == 0 ? 40 : 64;
    }

    public static String b() {
        return C6897a.f126415b == 0 ? f127113d : "HmacSHA256";
    }

    public static byte[] c(String str, byte[] bArr, int i7) {
        return C6897a.f126415b == 0 ? f.a(str, bArr, i7) : b.b(str, bArr);
    }
}
