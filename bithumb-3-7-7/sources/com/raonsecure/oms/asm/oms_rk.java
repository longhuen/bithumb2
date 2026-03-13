package com.raonsecure.oms.asm;

/* JADX INFO: loaded from: classes5.dex */
public class oms_rk {
    private static /* synthetic */ char L(int i7, int i8) {
        if (i7 >= i8 || i7 < 0 || i8 < 2 || i8 > 36) {
            return (char) 0;
        }
        return (char) (i7 < 10 ? i7 + 48 : i7 + 87);
    }

    public static String L(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ ']');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'C');
        }
        return new String(cArr);
    }

    private static /* synthetic */ boolean L(char c7) {
        if (c7 <= 159) {
            return c7 <= 31 || c7 >= 127;
        }
        return false;
    }
}
