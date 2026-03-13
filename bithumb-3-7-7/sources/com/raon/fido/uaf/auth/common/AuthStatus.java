package com.raon.fido.uaf.auth.common;

import com.raon.fido.uaf.util.TLVHelper;

/* JADX INFO: loaded from: classes4.dex */
public class AuthStatus {
    public static boolean F(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 5;
    }

    public static boolean G(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 3;
    }

    public static boolean J(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 0;
    }

    public static boolean M(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 1;
    }

    public static boolean c(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 2;
    }

    public static boolean d(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 6;
    }

    public static boolean h(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 4;
    }

    public static boolean l(byte[] bArr) {
        return TLVHelper.m443c(bArr) == 7;
    }
}
