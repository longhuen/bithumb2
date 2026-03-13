package com.raon.fido.client.asm.protocol;

/* JADX INFO: loaded from: classes4.dex */
public class StatusCode {
    public static final short UAF_STATUS_ACCESS_DENIED = 2;
    public static final short UAF_STATUS_ERROR = 1;
    public static final short UAF_STATUS_OK = 0;
    public static final short UAF_STATUS_USER_CANCELLED = 3;

    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'F');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '$');
        }
        return new String(cArr);
    }
}
