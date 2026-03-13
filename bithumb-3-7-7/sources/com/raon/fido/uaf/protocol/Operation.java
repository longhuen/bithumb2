package com.raon.fido.uaf.protocol;

/* JADX INFO: loaded from: classes4.dex */
public class Operation {
    public static final String Auth = "Auth";
    public static final int ChallengeSize = 32;
    public static final String Dereg = "Dereg";
    public static final String Reg = "Reg";

    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ ',');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'e');
        }
        return new String(cArr);
    }
}
