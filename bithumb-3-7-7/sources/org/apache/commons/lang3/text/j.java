package org.apache.commons.lang3.text;

import org.apache.commons.lang3.t;
import org.apache.commons.lang3.u;

/* JADX INFO: loaded from: classes6.dex */
public class j {
    public static String a(String str) {
        return b(str, null);
    }

    public static String b(String str, char... cArr) {
        int length = cArr == null ? -1 : cArr.length;
        if (t.f0(str) || length == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        boolean z7 = true;
        for (int i7 = 0; i7 < charArray.length; i7++) {
            char c7 = charArray[i7];
            if (g(c7, cArr)) {
                z7 = true;
            } else if (z7) {
                charArray[i7] = Character.toTitleCase(c7);
                z7 = false;
            }
        }
        return new String(charArray);
    }

    public static String c(String str) {
        return d(str, null);
    }

    public static String d(String str, char... cArr) {
        return (t.f0(str) || (cArr == null ? -1 : cArr.length) == 0) ? str : b(str.toLowerCase(), cArr);
    }

    public static String e(String str) {
        return f(str, null);
    }

    public static String f(String str, char... cArr) {
        if (t.f0(str)) {
            return str;
        }
        if (cArr != null && cArr.length == 0) {
            return "";
        }
        int length = str.length();
        char[] cArr2 = new char[(length / 2) + 1];
        int i7 = 0;
        boolean z7 = true;
        for (int i8 = 0; i8 < length; i8++) {
            char cCharAt = str.charAt(i8);
            if (g(cCharAt, cArr)) {
                z7 = true;
            } else if (z7) {
                cArr2[i7] = cCharAt;
                i7++;
                z7 = false;
            }
        }
        return new String(cArr2, 0, i7);
    }

    private static boolean g(char c7, char[] cArr) {
        if (cArr == null) {
            return Character.isWhitespace(c7);
        }
        for (char c8 : cArr) {
            if (c7 == c8) {
                return true;
            }
        }
        return false;
    }

    public static String h(String str) {
        if (t.f0(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        boolean zIsWhitespace = true;
        int i7 = 0;
        while (i7 < charArray.length) {
            char c7 = charArray[i7];
            if (Character.isUpperCase(c7) || Character.isTitleCase(c7)) {
                charArray[i7] = Character.toLowerCase(c7);
            } else {
                if (!Character.isLowerCase(c7)) {
                    zIsWhitespace = Character.isWhitespace(c7);
                } else if (zIsWhitespace) {
                    charArray[i7] = Character.toTitleCase(c7);
                } else {
                    charArray[i7] = Character.toUpperCase(c7);
                }
                i7++;
            }
            zIsWhitespace = false;
            i7++;
        }
        return new String(charArray);
    }

    public static String i(String str) {
        return j(str, null);
    }

    public static String j(String str, char... cArr) {
        int length = cArr == null ? -1 : cArr.length;
        if (t.f0(str) || length == 0) {
            return str;
        }
        char[] charArray = str.toCharArray();
        boolean z7 = true;
        for (int i7 = 0; i7 < charArray.length; i7++) {
            char c7 = charArray[i7];
            if (g(c7, cArr)) {
                z7 = true;
            } else if (z7) {
                charArray[i7] = Character.toLowerCase(c7);
                z7 = false;
            }
        }
        return new String(charArray);
    }

    public static String k(String str, int i7) {
        return l(str, i7, null, false);
    }

    public static String l(String str, int i7, String str2, boolean z7) {
        if (str == null) {
            return null;
        }
        if (str2 == null) {
            str2 = u.f151283L;
        }
        if (i7 < 1) {
            i7 = 1;
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder(length + 32);
        int i8 = 0;
        while (length - i8 > i7) {
            if (str.charAt(i8) == ' ') {
                i8++;
            } else {
                int i9 = i7 + i8;
                int iLastIndexOf = str.lastIndexOf(32, i9);
                if (iLastIndexOf >= i8) {
                    sb.append(str.substring(i8, iLastIndexOf));
                    sb.append(str2);
                    i8 = iLastIndexOf + 1;
                } else {
                    if (z7) {
                        sb.append(str.substring(i8, i9));
                        sb.append(str2);
                    } else {
                        int iIndexOf = str.indexOf(32, i9);
                        if (iIndexOf >= 0) {
                            sb.append(str.substring(i8, iIndexOf));
                            sb.append(str2);
                            i9 = iIndexOf + 1;
                        } else {
                            sb.append(str.substring(i8));
                            i8 = length;
                        }
                    }
                    i8 = i9;
                }
            }
        }
        sb.append(str.substring(i8));
        return sb.toString();
    }
}
