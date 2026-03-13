package com.raon.fido.n;

/* JADX INFO: loaded from: classes4.dex */
public class oms_ok {
    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'G');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'h');
        }
        return new String(cArr);
    }

    public static byte[] m(byte[] bArr) {
        return oms_pg.m(bArr, 2);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m184L(byte[] bArr) {
        return oms_pg.m185L(bArr, 0);
    }

    /* JADX INFO: renamed from: L, reason: collision with other method in class */
    public static byte[] m183L(String str) {
        return oms_pg.L(str, 0);
    }

    public static String L(byte[] bArr) {
        return oms_pg.L(bArr, 2);
    }
}
