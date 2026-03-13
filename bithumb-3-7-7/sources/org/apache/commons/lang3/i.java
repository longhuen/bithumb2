package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes6.dex */
public class i {
    public static int a(String str, String... strArr) {
        if (t.f0(str) || b(strArr)) {
            return 0;
        }
        h hVarD = h.d(strArr);
        int i7 = 0;
        for (char c7 : str.toCharArray()) {
            if (hVarD.b(c7)) {
                i7++;
            }
        }
        return i7;
    }

    private static boolean b(String[] strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (t.h0(str)) {
                return false;
            }
        }
        return true;
    }

    public static String c(String str, String... strArr) {
        return (t.f0(str) || b(strArr)) ? str : e(str, strArr, false);
    }

    public static String d(String str, String... strArr) {
        if (str == null) {
            return null;
        }
        return (str.length() == 0 || b(strArr)) ? "" : e(str, strArr, true);
    }

    private static String e(String str, String[] strArr, boolean z7) {
        h hVarD = h.d(strArr);
        StringBuilder sb = new StringBuilder(str.length());
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (hVarD.b(charArray[i7]) == z7) {
                sb.append(charArray[i7]);
            }
        }
        return sb.toString();
    }

    public static String f(String str, String... strArr) {
        if (t.f0(str) || b(strArr)) {
            return str;
        }
        h hVarD = h.d(strArr);
        StringBuilder sb = new StringBuilder(str.length());
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        char c7 = ' ';
        for (int i7 = 0; i7 < length; i7++) {
            char c8 = charArray[i7];
            if (c8 != c7 || i7 == 0 || !hVarD.b(c8)) {
                sb.append(c8);
                c7 = c8;
            }
        }
        return sb.toString();
    }
}
