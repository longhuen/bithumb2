package com.raonsecure.touchen.onepass.sdk.structs;

/* JADX INFO: loaded from: classes5.dex */
public class op_y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f123408d = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f123409w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f123410x = "";

    public static String c(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'B');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ 'd');
        }
        return new String(cArr);
    }
}
