package com.raon.fido.uaf.auth.crypto;

/* JADX INFO: loaded from: classes4.dex */
public class SignatureVerifier {
    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ '7');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '%');
        }
        return new String(cArr);
    }
}
