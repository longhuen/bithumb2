package com.raonsecure.common;

/* JADX INFO: loaded from: classes4.dex */
public final class pat_t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f122158e = "1.0.35.0";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f122159f = "release";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f122160r = "1eb4c168";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f122161t = "com.raonsecure.common";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f122162x = false;

    public static String m(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = length - 1;
        while (i7 >= 0) {
            int i8 = i7 - 1;
            cArr[i7] = (char) (str.charAt(i7) ^ 'T');
            if (i8 < 0) {
                break;
            }
            i7 -= 2;
            cArr[i8] = (char) (str.charAt(i8) ^ '=');
        }
        return new String(cArr);
    }
}
