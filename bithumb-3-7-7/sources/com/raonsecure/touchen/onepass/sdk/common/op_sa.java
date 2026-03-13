package com.raonsecure.touchen.onepass.sdk.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class op_sa {
    public static void c(byte[] bArr) {
        if (bArr != null) {
            Arrays.fill(bArr, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m848c(byte[] bArr) {
        return bArr == null || bArr.length <= 0;
    }

    public static boolean c(String str) {
        return str == null || str.isEmpty();
    }

    public static void c(byte[] bArr, byte[] bArr2) {
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static boolean m849c(byte[] bArr, byte[] bArr2) {
        return Arrays.equals(bArr, bArr2);
    }
}
