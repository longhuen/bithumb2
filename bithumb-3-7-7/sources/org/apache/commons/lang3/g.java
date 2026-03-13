package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes6.dex */
public class g {
    static int a(CharSequence charSequence, int i7, int i8) {
        if (charSequence instanceof String) {
            return ((String) charSequence).indexOf(i7, i8);
        }
        int length = charSequence.length();
        if (i8 < 0) {
            i8 = 0;
        }
        while (i8 < length) {
            if (charSequence.charAt(i8) == i7) {
                return i8;
            }
            i8++;
        }
        return -1;
    }

    static int b(CharSequence charSequence, CharSequence charSequence2, int i7) {
        return charSequence.toString().indexOf(charSequence2.toString(), i7);
    }

    static int c(CharSequence charSequence, int i7, int i8) {
        if (charSequence instanceof String) {
            return ((String) charSequence).lastIndexOf(i7, i8);
        }
        int length = charSequence.length();
        if (i8 < 0) {
            return -1;
        }
        if (i8 >= length) {
            i8 = length - 1;
        }
        while (i8 >= 0) {
            if (charSequence.charAt(i8) == i7) {
                return i8;
            }
            i8--;
        }
        return -1;
    }

    static int d(CharSequence charSequence, CharSequence charSequence2, int i7) {
        return charSequence.toString().lastIndexOf(charSequence2.toString(), i7);
    }

    static boolean e(CharSequence charSequence, boolean z7, int i7, CharSequence charSequence2, int i8, int i9) {
        return ((charSequence instanceof String) && (charSequence2 instanceof String)) ? ((String) charSequence).regionMatches(z7, i7, (String) charSequence2, i8, i9) : charSequence.toString().regionMatches(z7, i7, charSequence2.toString(), i8, i9);
    }

    public static CharSequence f(CharSequence charSequence, int i7) {
        if (charSequence == null) {
            return null;
        }
        return charSequence.subSequence(i7, charSequence.length());
    }

    static char[] g(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return ((String) charSequence).toCharArray();
        }
        int length = charSequence.length();
        char[] cArr = new char[charSequence.length()];
        for (int i7 = 0; i7 < length; i7++) {
            cArr[i7] = charSequence.charAt(i7);
        }
        return cArr;
    }
}
