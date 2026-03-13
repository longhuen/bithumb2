package org.apache.commons.lang3;

import p6.C7827c;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    public static String A(boolean z7, String str, String str2) {
        return z7 ? str : str2;
    }

    public static String B(Boolean bool) {
        return z(bool, "on", "off", null);
    }

    public static String C(boolean z7) {
        return A(z7, "on", "off");
    }

    public static String D(Boolean bool) {
        return z(bool, "true", "false", null);
    }

    public static String E(boolean z7) {
        return A(z7, "true", "false");
    }

    public static String F(Boolean bool) {
        return z(bool, "yes", "no", null);
    }

    public static String G(boolean z7) {
        return A(z7, "yes", "no");
    }

    public static Boolean H(Boolean... boolArr) {
        if (boolArr == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        if (boolArr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        try {
            return I(b.Q2(boolArr)) ? Boolean.TRUE : Boolean.FALSE;
        } catch (NullPointerException unused) {
            throw new IllegalArgumentException("The array must not contain any null elements");
        }
    }

    public static boolean I(boolean... zArr) {
        if (zArr == null) {
            throw new IllegalArgumentException("The Array must not be null");
        }
        if (zArr.length == 0) {
            throw new IllegalArgumentException("Array is empty");
        }
        int i7 = 0;
        for (boolean z7 : zArr) {
            if (z7) {
                if (i7 >= 1) {
                    return false;
                }
                i7++;
            }
        }
        return i7 == 1;
    }

    public static boolean a(Boolean bool) {
        return Boolean.FALSE.equals(bool);
    }

    public static boolean b(Boolean bool) {
        return !a(bool);
    }

    public static boolean c(Boolean bool) {
        return !d(bool);
    }

    public static boolean d(Boolean bool) {
        return Boolean.TRUE.equals(bool);
    }

    public static Boolean e(Boolean bool) {
        if (bool == null) {
            return null;
        }
        return bool.booleanValue() ? Boolean.FALSE : Boolean.TRUE;
    }

    public static boolean f(int i7) {
        return i7 != 0;
    }

    public static boolean g(int i7, int i8, int i9) {
        if (i7 == i8) {
            return true;
        }
        if (i7 == i9) {
            return false;
        }
        throw new IllegalArgumentException("The Integer did not match either specified value");
    }

    public static boolean h(Boolean bool) {
        return bool != null && bool.booleanValue();
    }

    public static boolean i(Integer num, Integer num2, Integer num3) {
        if (num == null) {
            if (num2 == null) {
                return true;
            }
            if (num3 == null) {
                return false;
            }
        } else {
            if (num.equals(num2)) {
                return true;
            }
            if (num.equals(num3)) {
                return false;
            }
        }
        throw new IllegalArgumentException("The Integer did not match either specified value");
    }

    public static boolean j(String str) {
        return q(str) == Boolean.TRUE;
    }

    public static boolean k(String str, String str2, String str3) {
        if (str == str2) {
            return true;
        }
        if (str == str3) {
            return false;
        }
        if (str != null) {
            if (str.equals(str2)) {
                return true;
            }
            if (str.equals(str3)) {
                return false;
            }
        }
        throw new IllegalArgumentException("The String did not match either specified value");
    }

    public static boolean l(Boolean bool, boolean z7) {
        return bool == null ? z7 : bool.booleanValue();
    }

    public static Boolean m(int i7) {
        return i7 == 0 ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Boolean n(int i7, int i8, int i9, int i10) {
        if (i7 == i8) {
            return Boolean.TRUE;
        }
        if (i7 == i9) {
            return Boolean.FALSE;
        }
        if (i7 == i10) {
            return null;
        }
        throw new IllegalArgumentException("The Integer did not match any specified value");
    }

    public static Boolean o(Integer num) {
        if (num == null) {
            return null;
        }
        return num.intValue() == 0 ? Boolean.FALSE : Boolean.TRUE;
    }

    public static Boolean p(Integer num, Integer num2, Integer num3, Integer num4) {
        if (num == null) {
            if (num2 == null) {
                return Boolean.TRUE;
            }
            if (num3 == null) {
                return Boolean.FALSE;
            }
            if (num4 == null) {
                return null;
            }
        } else {
            if (num.equals(num2)) {
                return Boolean.TRUE;
            }
            if (num.equals(num3)) {
                return Boolean.FALSE;
            }
            if (num.equals(num4)) {
                return null;
            }
        }
        throw new IllegalArgumentException("The Integer did not match any specified value");
    }

    public static Boolean q(String str) {
        if (str == "true") {
            return Boolean.TRUE;
        }
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 1) {
            char cCharAt = str.charAt(0);
            if (cCharAt == 'y' || cCharAt == 'Y' || cCharAt == 't' || cCharAt == 'T') {
                return Boolean.TRUE;
            }
            if (cCharAt == 'n' || cCharAt == 'N' || cCharAt == 'f' || cCharAt == 'F') {
                return Boolean.FALSE;
            }
            return null;
        }
        if (length == 2) {
            char cCharAt2 = str.charAt(0);
            char cCharAt3 = str.charAt(1);
            if ((cCharAt2 == 'o' || cCharAt2 == 'O') && (cCharAt3 == 'n' || cCharAt3 == 'N')) {
                return Boolean.TRUE;
            }
            if (cCharAt2 != 'n' && cCharAt2 != 'N') {
                return null;
            }
            if (cCharAt3 == 'o' || cCharAt3 == 'O') {
                return Boolean.FALSE;
            }
            return null;
        }
        if (length == 3) {
            char cCharAt4 = str.charAt(0);
            char cCharAt5 = str.charAt(1);
            char cCharAt6 = str.charAt(2);
            if ((cCharAt4 == 'y' || cCharAt4 == 'Y') && ((cCharAt5 == 'e' || cCharAt5 == 'E') && (cCharAt6 == 's' || cCharAt6 == 'S'))) {
                return Boolean.TRUE;
            }
            if (cCharAt4 != 'o' && cCharAt4 != 'O') {
                return null;
            }
            if (cCharAt5 != 'f' && cCharAt5 != 'F') {
                return null;
            }
            if (cCharAt6 == 'f' || cCharAt6 == 'F') {
                return Boolean.FALSE;
            }
            return null;
        }
        if (length == 4) {
            char cCharAt7 = str.charAt(0);
            char cCharAt8 = str.charAt(1);
            char cCharAt9 = str.charAt(2);
            char cCharAt10 = str.charAt(3);
            if (cCharAt7 != 't' && cCharAt7 != 'T') {
                return null;
            }
            if (cCharAt8 != 'r' && cCharAt8 != 'R') {
                return null;
            }
            if (cCharAt9 != 'u' && cCharAt9 != 'U') {
                return null;
            }
            if (cCharAt10 == 'e' || cCharAt10 == 'E') {
                return Boolean.TRUE;
            }
            return null;
        }
        if (length != 5) {
            return null;
        }
        char cCharAt11 = str.charAt(0);
        char cCharAt12 = str.charAt(1);
        char cCharAt13 = str.charAt(2);
        char cCharAt14 = str.charAt(3);
        char cCharAt15 = str.charAt(4);
        if (cCharAt11 != 'f' && cCharAt11 != 'F') {
            return null;
        }
        if (cCharAt12 != 'a' && cCharAt12 != 'A') {
            return null;
        }
        if (cCharAt13 != 'l' && cCharAt13 != 'L') {
            return null;
        }
        if (cCharAt14 != 's' && cCharAt14 != 'S') {
            return null;
        }
        if (cCharAt15 == 'e' || cCharAt15 == 'E') {
            return Boolean.FALSE;
        }
        return null;
    }

    public static Boolean r(String str, String str2, String str3, String str4) {
        if (str == null) {
            if (str2 == null) {
                return Boolean.TRUE;
            }
            if (str3 == null) {
                return Boolean.FALSE;
            }
            if (str4 == null) {
                return null;
            }
        } else {
            if (str.equals(str2)) {
                return Boolean.TRUE;
            }
            if (str.equals(str3)) {
                return Boolean.FALSE;
            }
            if (str.equals(str4)) {
                return null;
            }
        }
        throw new IllegalArgumentException("The String did not match any specified value");
    }

    public static int s(Boolean bool, int i7, int i8, int i9) {
        return bool == null ? i9 : bool.booleanValue() ? i7 : i8;
    }

    public static int t(boolean z7) {
        return z7 ? 1 : 0;
    }

    public static int u(boolean z7, int i7, int i8) {
        return z7 ? i7 : i8;
    }

    public static Integer v(Boolean bool) {
        if (bool == null) {
            return null;
        }
        return bool.booleanValue() ? C7827c.f154936e : C7827c.f154935d;
    }

    public static Integer w(Boolean bool, Integer num, Integer num2, Integer num3) {
        return bool == null ? num3 : bool.booleanValue() ? num : num2;
    }

    public static Integer x(boolean z7) {
        return z7 ? C7827c.f154936e : C7827c.f154935d;
    }

    public static Integer y(boolean z7, Integer num, Integer num2) {
        return z7 ? num : num2;
    }

    public static String z(Boolean bool, String str, String str2, String str3) {
        return bool == null ? str3 : bool.booleanValue() ? str : str2;
    }
}
