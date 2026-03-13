package org.apache.commons.lang3;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f151114a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f151115b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f151116c = 8192;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f151117d = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f151118e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f151119f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Pattern f151120g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f151121h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Method f151122i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Object f151123j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f151124k;

    static {
        f151118e = false;
        f151119f = null;
        Pattern patternCompile = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");
        f151120g = patternCompile;
        f151121h = false;
        f151122i = null;
        f151123j = null;
        f151124k = patternCompile;
        try {
            Class<?> clsLoadClass = Thread.currentThread().getContextClassLoader().loadClass("java.text.Normalizer$Form");
            f151123j = clsLoadClass.getField("NFD").get(null);
            f151122i = Thread.currentThread().getContextClassLoader().loadClass("java.text.Normalizer").getMethod("normalize", CharSequence.class, clsLoadClass);
            f151121h = true;
        } catch (ClassNotFoundException unused) {
            f151121h = false;
        } catch (IllegalAccessException unused2) {
            f151121h = false;
        } catch (NoSuchFieldException unused3) {
            f151121h = false;
        } catch (NoSuchMethodException unused4) {
            f151121h = false;
        }
        try {
            f151119f = Thread.currentThread().getContextClassLoader().loadClass("sun.text.Normalizer").getMethod("decompose", String.class, Boolean.TYPE, Integer.TYPE);
            f151118e = true;
        } catch (ClassNotFoundException unused5) {
            f151118e = false;
        } catch (NoSuchMethodException unused6) {
            f151118e = false;
        }
    }

    public static String A(String str, String str2) {
        if (str == null) {
            return str2;
        }
        if (str2 == null) {
            return str;
        }
        int iT = T(str, str2);
        return iT == -1 ? "" : str2.substring(iT);
    }

    public static int A0(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence != null && charSequence2 != null) {
            if (i7 > charSequence.length() - charSequence2.length()) {
                i7 = charSequence.length() - charSequence2.length();
            }
            if (i7 < 0) {
                return -1;
            }
            if (charSequence2.length() == 0) {
                return i7;
            }
            while (i7 >= 0) {
                if (g.e(charSequence, true, i7, charSequence2, 0, charSequence2.length())) {
                    return i7;
                }
                i7--;
            }
        }
        return -1;
    }

    public static String[] A1(String str, char c7) {
        return D1(str, c7, true);
    }

    public static boolean B(CharSequence charSequence, CharSequence charSequence2) {
        return C(charSequence, charSequence2, false);
    }

    public static int B0(CharSequence charSequence, CharSequence charSequence2, int i7) {
        return M0(charSequence, charSequence2, i7, true);
    }

    public static String[] B1(String str, String str2) {
        return E1(str, str2, -1, true);
    }

    private static boolean C(CharSequence charSequence, CharSequence charSequence2, boolean z7) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == null && charSequence2 == null;
        }
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        return g.e(charSequence, z7, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length());
    }

    public static String C0(String str, int i7) {
        if (str == null) {
            return null;
        }
        return i7 < 0 ? "" : str.length() <= i7 ? str : str.substring(0, i7);
    }

    public static String[] C1(String str, String str2, int i7) {
        return E1(str, str2, i7, true);
    }

    public static boolean D(CharSequence charSequence, CharSequence... charSequenceArr) {
        if (!f0(charSequence) && !b.y0(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (B(charSequence, charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String D0(String str, int i7) {
        return E0(str, i7, ' ');
    }

    private static String[] D1(String str, char c7, boolean z7) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return b.f150899c;
        }
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        boolean z8 = false;
        boolean z9 = false;
        int i8 = 0;
        while (i7 < length) {
            if (str.charAt(i7) == c7) {
                if (z8 || z7) {
                    arrayList.add(str.substring(i8, i7));
                    z8 = false;
                    z9 = true;
                }
                i8 = i7 + 1;
                i7 = i8;
            } else {
                i7++;
                z8 = true;
                z9 = false;
            }
        }
        if (z8 || (z7 && z9)) {
            arrayList.add(str.substring(i8, i7));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean E(CharSequence charSequence, CharSequence charSequence2) {
        return C(charSequence, charSequence2, true);
    }

    public static String E0(String str, int i7, char c7) {
        if (str == null) {
            return null;
        }
        int length = i7 - str.length();
        return length <= 0 ? str : length > 8192 ? F0(str, i7, String.valueOf(c7)) : W0(c7, length).concat(str);
    }

    private static String[] E1(String str, String str2, int i7, boolean z7) {
        int i8;
        boolean z8;
        boolean z9;
        int i9;
        int i10;
        boolean z10;
        boolean z11;
        int i11;
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return b.f150899c;
        }
        ArrayList arrayList = new ArrayList();
        if (str2 == null) {
            i10 = 0;
            z10 = false;
            z11 = false;
            i11 = 0;
            int i12 = 1;
            while (i10 < length) {
                if (Character.isWhitespace(str.charAt(i10))) {
                    if (z10 || z7) {
                        int i13 = i12 + 1;
                        if (i12 == i7) {
                            i10 = length;
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        arrayList.add(str.substring(i11, i10));
                        i12 = i13;
                        z10 = false;
                    }
                    i11 = i10 + 1;
                    i10 = i11;
                } else {
                    i10++;
                    z10 = true;
                    z11 = false;
                }
            }
        } else {
            if (str2.length() == 1) {
                char cCharAt = str2.charAt(0);
                i8 = 0;
                z8 = false;
                z9 = false;
                i9 = 0;
                int i14 = 1;
                while (i8 < length) {
                    if (str.charAt(i8) == cCharAt) {
                        if (z8 || z7) {
                            int i15 = i14 + 1;
                            if (i14 == i7) {
                                i8 = length;
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            arrayList.add(str.substring(i9, i8));
                            i14 = i15;
                            z8 = false;
                        }
                        i9 = i8 + 1;
                        i8 = i9;
                    } else {
                        i8++;
                        z8 = true;
                        z9 = false;
                    }
                }
            } else {
                i8 = 0;
                z8 = false;
                z9 = false;
                i9 = 0;
                int i16 = 1;
                while (i8 < length) {
                    if (str2.indexOf(str.charAt(i8)) >= 0) {
                        if (z8 || z7) {
                            int i17 = i16 + 1;
                            if (i16 == i7) {
                                i8 = length;
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            arrayList.add(str.substring(i9, i8));
                            i16 = i17;
                            z8 = false;
                        }
                        i9 = i8 + 1;
                        i8 = i9;
                    } else {
                        i8++;
                        z8 = true;
                        z9 = false;
                    }
                }
            }
            i10 = i8;
            z10 = z8;
            z11 = z9;
            i11 = i9;
        }
        if (z10 || (z7 && z11)) {
            arrayList.add(str.substring(i11, i10));
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean F(CharSequence charSequence, CharSequence charSequence2) {
        return charSequence == null ? charSequence2 == null : charSequence.equals(charSequence2);
    }

    public static String F0(String str, int i7, String str2) {
        if (str == null) {
            return null;
        }
        if (f0(str2)) {
            str2 = " ";
        }
        int length = str2.length();
        int length2 = i7 - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= 8192) {
            return E0(str, i7, str2.charAt(0));
        }
        if (length2 == length) {
            return str2.concat(str);
        }
        if (length2 < length) {
            return str2.substring(0, length2).concat(str);
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i8 = 0; i8 < length2; i8++) {
            cArr[i8] = charArray[i8 % length];
        }
        return new String(cArr).concat(str);
    }

    public static boolean F1(CharSequence charSequence, CharSequence charSequence2) {
        return G1(charSequence, charSequence2, false);
    }

    public static boolean G(CharSequence charSequence, CharSequence charSequence2) {
        return (charSequence == null || charSequence2 == null) ? charSequence == charSequence2 : g.e(charSequence, true, 0, charSequence2, 0, Math.max(charSequence.length(), charSequence2.length()));
    }

    public static int G0(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        return charSequence.length();
    }

    private static boolean G1(CharSequence charSequence, CharSequence charSequence2, boolean z7) {
        if (charSequence == null || charSequence2 == null) {
            return charSequence == null && charSequence2 == null;
        }
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        return g.e(charSequence, z7, 0, charSequence2, 0, charSequence2.length());
    }

    public static String H(String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return "";
        }
        int iU = U(strArr);
        if (iU != -1) {
            return iU == 0 ? "" : strArr[0].substring(0, iU);
        }
        String str = strArr[0];
        return str == null ? "" : str;
    }

    public static String H0(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase();
    }

    public static boolean H1(CharSequence charSequence, CharSequence... charSequenceArr) {
        if (!f0(charSequence) && !b.y0(charSequenceArr)) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (F1(charSequence, charSequence2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int I(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        int length = charSequence.length();
        int length2 = charSequence2.length();
        if (length == 0) {
            return length2;
        }
        if (length2 == 0) {
            return length;
        }
        if (length > length2) {
            length2 = charSequence.length();
            length = length2;
        } else {
            charSequence2 = charSequence;
            charSequence = charSequence2;
        }
        int i7 = length + 1;
        int[] iArr = new int[i7];
        int[] iArr2 = new int[i7];
        for (int i8 = 0; i8 <= length; i8++) {
            iArr[i8] = i8;
        }
        int i9 = 1;
        while (i9 <= length2) {
            char cCharAt = charSequence.charAt(i9 - 1);
            iArr2[0] = i9;
            for (int i10 = 1; i10 <= length; i10++) {
                int i11 = i10 - 1;
                iArr2[i10] = Math.min(Math.min(iArr2[i11] + 1, iArr[i10] + 1), iArr[i11] + (charSequence2.charAt(i11) == cCharAt ? 0 : 1));
            }
            i9++;
            int[] iArr3 = iArr;
            iArr = iArr2;
            iArr2 = iArr3;
        }
        return iArr[length];
    }

    public static String I0(String str, Locale locale) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase(locale);
    }

    public static boolean I1(CharSequence charSequence, CharSequence charSequence2) {
        return G1(charSequence, charSequence2, true);
    }

    public static int J(CharSequence charSequence, CharSequence charSequence2, int i7) {
        int i8;
        int length;
        CharSequence charSequence3;
        CharSequence charSequence4;
        if (charSequence == null || charSequence2 == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("Threshold must not be negative");
        }
        int length2 = charSequence.length();
        int length3 = charSequence2.length();
        if (length2 == 0) {
            if (length3 <= i7) {
                return length3;
            }
            return -1;
        }
        if (length3 == 0) {
            if (length2 <= i7) {
                return length2;
            }
            return -1;
        }
        if (length2 > length3) {
            length = charSequence.length();
            i8 = length3;
            charSequence4 = charSequence;
            charSequence3 = charSequence2;
        } else {
            i8 = length2;
            length = length3;
            charSequence3 = charSequence;
            charSequence4 = charSequence2;
        }
        int i9 = i8 + 1;
        int[] iArr = new int[i9];
        int[] iArr2 = new int[i9];
        int iMin = Math.min(i8, i7) + 1;
        char c7 = 0;
        for (int i10 = 0; i10 < iMin; i10++) {
            iArr[i10] = i10;
        }
        int i11 = Integer.MAX_VALUE;
        Arrays.fill(iArr, iMin, i9, Integer.MAX_VALUE);
        Arrays.fill(iArr2, Integer.MAX_VALUE);
        int i12 = 1;
        while (i12 <= length) {
            char cCharAt = charSequence4.charAt(i12 - 1);
            iArr2[c7] = i12;
            int iMax = Math.max(1, i12 - i7);
            int iMin2 = Math.min(i8, i12 + i7);
            if (iMax > iMin2) {
                return -1;
            }
            if (iMax > 1) {
                iArr2[iMax - 1] = i11;
            }
            while (iMax <= iMin2) {
                int i13 = iMax - 1;
                if (charSequence3.charAt(i13) == cCharAt) {
                    iArr2[iMax] = iArr[i13];
                } else {
                    iArr2[iMax] = Math.min(Math.min(iArr2[i13], iArr[iMax]), iArr[i13]) + 1;
                }
                iMax++;
            }
            i12++;
            c7 = 0;
            i11 = Integer.MAX_VALUE;
            int[] iArr3 = iArr2;
            iArr2 = iArr;
            iArr = iArr3;
        }
        int i14 = iArr[i8];
        if (i14 <= i7) {
            return i14;
        }
        return -1;
    }

    public static String J0(String str, int i7, int i8) {
        if (str == null) {
            return null;
        }
        if (i8 < 0 || i7 > str.length()) {
            return "";
        }
        if (i7 < 0) {
            i7 = 0;
        }
        int i9 = i8 + i7;
        return str.length() <= i9 ? str.substring(i7) : str.substring(i7, i9);
    }

    public static String J1(String str) {
        return K1(str, null);
    }

    public static int K(CharSequence charSequence, int i7) {
        if (f0(charSequence)) {
            return -1;
        }
        return g.a(charSequence, i7, 0);
    }

    public static String K0(String str) {
        if (str == null) {
            return null;
        }
        return f151117d.matcher(c2(str)).replaceAll(" ");
    }

    public static String K1(String str, String str2) {
        return f0(str) ? str : O1(P1(str, str2), str2);
    }

    public static int L(CharSequence charSequence, int i7, int i8) {
        if (f0(charSequence)) {
            return -1;
        }
        return g.a(charSequence, i7, i8);
    }

    public static int L0(CharSequence charSequence, CharSequence charSequence2, int i7) {
        return M0(charSequence, charSequence2, i7, false);
    }

    public static String L1(String str) {
        if (str == null) {
            return null;
        }
        try {
            if (f151121h) {
                return Q0(str);
            }
            if (f151118e) {
                return R0(str);
            }
            throw new UnsupportedOperationException("The stripAccents(CharSequence) method requires at least Java 1.6 or a Sun JVM");
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("IllegalAccessException occurred", e7);
        } catch (IllegalArgumentException e8) {
            throw new RuntimeException("IllegalArgumentException occurred", e8);
        } catch (SecurityException e9) {
            throw new RuntimeException("SecurityException occurred", e9);
        } catch (InvocationTargetException e10) {
            throw new RuntimeException("InvocationTargetException occurred", e10);
        }
    }

    public static int M(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return g.b(charSequence, charSequence2, 0);
    }

    private static int M0(CharSequence charSequence, CharSequence charSequence2, int i7, boolean z7) {
        if (charSequence != null && charSequence2 != null && i7 > 0) {
            int i8 = 0;
            if (charSequence2.length() == 0) {
                if (z7) {
                    return charSequence.length();
                }
                return 0;
            }
            length = z7 ? charSequence.length() : -1;
            do {
                length = z7 ? g.d(charSequence, charSequence2, length - 1) : g.b(charSequence, charSequence2, length + 1);
                if (length < 0) {
                    return length;
                }
                i8++;
            } while (i8 < i7);
        }
        return length;
    }

    public static String[] M1(String... strArr) {
        return N1(strArr, null);
    }

    public static int N(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return g.b(charSequence, charSequence2, i7);
    }

    public static String N0(String str, String str2, int i7, int i8) {
        if (str == null) {
            return null;
        }
        if (str2 == null) {
            str2 = "";
        }
        int length = str.length();
        if (i7 < 0) {
            i7 = 0;
        }
        if (i7 > length) {
            i7 = length;
        }
        if (i8 < 0) {
            i8 = 0;
        }
        if (i8 > length) {
            i8 = length;
        }
        if (i7 > i8) {
            int i9 = i8;
            i8 = i7;
            i7 = i9;
        }
        StringBuilder sb = new StringBuilder(((length + i7) - i8) + str2.length() + 1);
        sb.append(str.substring(0, i7));
        sb.append(str2);
        sb.append(str.substring(i8));
        return sb.toString();
    }

    public static String[] N1(String[] strArr, String str) {
        int length;
        if (strArr == null || (length = strArr.length) == 0) {
            return strArr;
        }
        String[] strArr2 = new String[length];
        for (int i7 = 0; i7 < length; i7++) {
            strArr2[i7] = K1(strArr[i7], str);
        }
        return strArr2;
    }

    public static int O(CharSequence charSequence, String str) {
        if (f0(charSequence) || f0(str)) {
            return -1;
        }
        return P(charSequence, str.toCharArray());
    }

    public static String O0(String str, char c7) {
        if (f0(str) || str.indexOf(c7) == -1) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int i7 = 0;
        for (char c8 : charArray) {
            if (c8 != c7) {
                charArray[i7] = c8;
                i7++;
            }
        }
        return new String(charArray, 0, i7);
    }

    public static String O1(String str, String str2) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return str;
        }
        if (str2 == null) {
            while (length != 0 && Character.isWhitespace(str.charAt(length - 1))) {
                length--;
            }
        } else {
            if (str2.length() == 0) {
                return str;
            }
            while (length != 0 && str2.indexOf(str.charAt(length - 1)) != -1) {
                length--;
            }
        }
        return str.substring(0, length);
    }

    public static int P(CharSequence charSequence, char... cArr) {
        if (!f0(charSequence) && !b.t0(cArr)) {
            int length = charSequence.length();
            int i7 = length - 1;
            int length2 = cArr.length;
            int i8 = length2 - 1;
            for (int i9 = 0; i9 < length; i9++) {
                char cCharAt = charSequence.charAt(i9);
                for (int i10 = 0; i10 < length2; i10++) {
                    if (cArr[i10] == cCharAt && (i9 >= i7 || i10 >= i8 || !Character.isHighSurrogate(cCharAt) || cArr[i10 + 1] == charSequence.charAt(i9 + 1))) {
                        return i9;
                    }
                }
            }
        }
        return -1;
    }

    public static String P0(String str, String str2) {
        return (f0(str) || f0(str2)) ? str : a1(str, str2, "", -1);
    }

    public static String P1(String str, String str2) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return str;
        }
        int i7 = 0;
        if (str2 == null) {
            while (i7 != length && Character.isWhitespace(str.charAt(i7))) {
                i7++;
            }
        } else {
            if (str2.length() == 0) {
                return str;
            }
            while (i7 != length && str2.indexOf(str.charAt(i7)) != -1) {
                i7++;
            }
        }
        return str.substring(i7);
    }

    public static int Q(CharSequence charSequence, CharSequence... charSequenceArr) {
        int iB;
        if (charSequence == null || charSequenceArr == null) {
            return -1;
        }
        int i7 = Integer.MAX_VALUE;
        for (CharSequence charSequence2 : charSequenceArr) {
            if (charSequence2 != null && (iB = g.b(charSequence, charSequence2, 0)) != -1 && iB < i7) {
                i7 = iB;
            }
        }
        if (i7 == Integer.MAX_VALUE) {
            return -1;
        }
        return i7;
    }

    private static String Q0(CharSequence charSequence) throws IllegalAccessException, InvocationTargetException {
        Object obj;
        if (!f151121h || (obj = f151123j) == null) {
            throw new IllegalStateException("java.text.Normalizer is not available");
        }
        return f151124k.matcher((String) f151122i.invoke(null, charSequence, obj)).replaceAll("");
    }

    public static String Q1(String str) {
        return str == null ? "" : K1(str, null);
    }

    public static int R(CharSequence charSequence, CharSequence charSequence2) {
        if (!f0(charSequence) && !f0(charSequence2)) {
            int length = charSequence.length();
            int i7 = 0;
            while (i7 < length) {
                char cCharAt = charSequence.charAt(i7);
                boolean z7 = g.a(charSequence2, cCharAt, 0) >= 0;
                int i8 = i7 + 1;
                if (i8 < length && Character.isHighSurrogate(cCharAt)) {
                    char cCharAt2 = charSequence.charAt(i8);
                    if (z7 && g.a(charSequence2, cCharAt2, 0) < 0) {
                        return i7;
                    }
                } else if (!z7) {
                    return i7;
                }
                i7 = i8;
            }
        }
        return -1;
    }

    private static String R0(CharSequence charSequence) throws IllegalAccessException, InvocationTargetException {
        if (f151118e) {
            return f151120g.matcher((String) f151119f.invoke(null, charSequence, Boolean.FALSE, 0)).replaceAll("");
        }
        throw new IllegalStateException("sun.text.Normalizer is not available");
    }

    public static String R1(String str) {
        if (str == null) {
            return null;
        }
        String strK1 = K1(str, null);
        if (strK1.length() == 0) {
            return null;
        }
        return strK1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        r6 = r6 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int S(java.lang.CharSequence r11, char... r12) {
        /*
            boolean r0 = f0(r11)
            r1 = -1
            if (r0 != 0) goto L43
            boolean r0 = org.apache.commons.lang3.b.t0(r12)
            if (r0 == 0) goto Le
            goto L43
        Le:
            int r0 = r11.length()
            int r2 = r0 + (-1)
            int r3 = r12.length
            int r4 = r3 + (-1)
            r5 = 0
            r6 = 0
        L19:
            if (r6 >= r0) goto L43
            char r7 = r11.charAt(r6)
            r8 = 0
        L20:
            if (r8 >= r3) goto L42
            char r9 = r12[r8]
            if (r9 != r7) goto L3f
            if (r6 >= r2) goto L3c
            if (r8 >= r4) goto L3c
            boolean r9 = java.lang.Character.isHighSurrogate(r7)
            if (r9 == 0) goto L3c
            int r9 = r8 + 1
            char r9 = r12[r9]
            int r10 = r6 + 1
            char r10 = r11.charAt(r10)
            if (r9 != r10) goto L3f
        L3c:
            int r6 = r6 + 1
            goto L19
        L3f:
            int r8 = r8 + 1
            goto L20
        L42:
            return r6
        L43:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.t.S(java.lang.CharSequence, char[]):int");
    }

    public static String S0(String str, String str2) {
        return (f0(str) || f0(str2) || !str.endsWith(str2)) ? str : str.substring(0, str.length() - str2.length());
    }

    public static String S1(String str, int i7) {
        if (str == null) {
            return null;
        }
        if (i7 < 0) {
            i7 += str.length();
        }
        if (i7 < 0) {
            i7 = 0;
        }
        return i7 > str.length() ? "" : str.substring(i7);
    }

    public static int T(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == charSequence2) {
            return -1;
        }
        int i7 = 0;
        if (charSequence != null && charSequence2 != null) {
            while (i7 < charSequence.length() && i7 < charSequence2.length() && charSequence.charAt(i7) == charSequence2.charAt(i7)) {
                i7++;
            }
            if (i7 >= charSequence2.length() && i7 >= charSequence.length()) {
                return -1;
            }
        }
        return i7;
    }

    public static String T0(String str, String str2) {
        return (f0(str) || f0(str2) || !E(str, str2)) ? str : str.substring(0, str.length() - str2.length());
    }

    public static String T1(String str, int i7, int i8) {
        if (str == null) {
            return null;
        }
        if (i8 < 0) {
            i8 += str.length();
        }
        if (i7 < 0) {
            i7 += str.length();
        }
        if (i8 > str.length()) {
            i8 = str.length();
        }
        if (i7 > i8) {
            return "";
        }
        if (i7 < 0) {
            i7 = 0;
        }
        if (i8 < 0) {
            i8 = 0;
        }
        return str.substring(i7, i8);
    }

    public static int U(CharSequence... charSequenceArr) {
        if (charSequenceArr != null && charSequenceArr.length > 1) {
            int length = charSequenceArr.length;
            int iMin = Integer.MAX_VALUE;
            boolean z7 = true;
            int iMax = 0;
            boolean z8 = false;
            for (int i7 = 0; i7 < length; i7++) {
                CharSequence charSequence = charSequenceArr[i7];
                if (charSequence == null) {
                    iMin = 0;
                    z8 = true;
                } else {
                    iMin = Math.min(charSequence.length(), iMin);
                    iMax = Math.max(charSequenceArr[i7].length(), iMax);
                    z7 = false;
                }
            }
            if (!z7 && (iMax != 0 || z8)) {
                if (iMin == 0) {
                    return 0;
                }
                int i8 = -1;
                for (int i9 = 0; i9 < iMin; i9++) {
                    char cCharAt = charSequenceArr[0].charAt(i9);
                    int i10 = 1;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        if (charSequenceArr[i10].charAt(i9) != cCharAt) {
                            i8 = i9;
                            break;
                        }
                        i10++;
                    }
                    if (i8 != -1) {
                        break;
                    }
                }
                return (i8 != -1 || iMin == iMax) ? i8 : iMin;
            }
        }
        return -1;
    }

    public static String U0(String str, String str2) {
        return (f0(str) || f0(str2) || !str.startsWith(str2)) ? str : str.substring(str2.length());
    }

    public static String U1(String str, String str2) {
        int iIndexOf;
        return f0(str) ? str : (str2 == null || (iIndexOf = str.indexOf(str2)) == -1) ? "" : str.substring(iIndexOf + str2.length());
    }

    public static int V(CharSequence charSequence, CharSequence charSequence2) {
        return W(charSequence, charSequence2, 0);
    }

    public static String V0(String str, String str2) {
        return (f0(str) || f0(str2) || !I1(str, str2)) ? str : str.substring(str2.length());
    }

    public static String V1(String str, String str2) {
        int iLastIndexOf;
        return f0(str) ? str : (f0(str2) || (iLastIndexOf = str.lastIndexOf(str2)) == -1 || iLastIndexOf == str.length() - str2.length()) ? "" : str.substring(iLastIndexOf + str2.length());
    }

    public static int W(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence != null && charSequence2 != null) {
            if (i7 < 0) {
                i7 = 0;
            }
            int length = (charSequence.length() - charSequence2.length()) + 1;
            if (i7 > length) {
                return -1;
            }
            if (charSequence2.length() == 0) {
                return i7;
            }
            while (i7 < length) {
                if (g.e(charSequence, true, i7, charSequence2, 0, charSequence2.length())) {
                    return i7;
                }
                i7++;
            }
        }
        return -1;
    }

    public static String W0(char c7, int i7) {
        char[] cArr = new char[i7];
        for (int i8 = i7 - 1; i8 >= 0; i8--) {
            cArr[i8] = c7;
        }
        return new String(cArr);
    }

    public static String W1(String str, String str2) {
        if (f0(str) || str2 == null) {
            return str;
        }
        if (str2.length() == 0) {
            return "";
        }
        int iIndexOf = str.indexOf(str2);
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    public static boolean X(CharSequence charSequence) {
        if (charSequence == null || f0(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLowerCase(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String X0(String str, int i7) {
        if (str == null) {
            return null;
        }
        if (i7 <= 0) {
            return "";
        }
        int length = str.length();
        if (i7 == 1 || length == 0) {
            return str;
        }
        if (length == 1 && i7 <= 8192) {
            return W0(str.charAt(0), i7);
        }
        int i8 = length * i7;
        if (length == 1) {
            return W0(str.charAt(0), i7);
        }
        if (length != 2) {
            StringBuilder sb = new StringBuilder(i8);
            for (int i9 = 0; i9 < i7; i9++) {
                sb.append(str);
            }
            return sb.toString();
        }
        char cCharAt = str.charAt(0);
        char cCharAt2 = str.charAt(1);
        char[] cArr = new char[i8];
        for (int i10 = (i7 * 2) - 2; i10 >= 0; i10 -= 2) {
            cArr[i10] = cCharAt;
            cArr[i10 + 1] = cCharAt2;
        }
        return new String(cArr);
    }

    public static String X1(String str, String str2) {
        int iLastIndexOf;
        return (f0(str) || f0(str2) || (iLastIndexOf = str.lastIndexOf(str2)) == -1) ? str : str.substring(0, iLastIndexOf);
    }

    public static boolean Y(CharSequence charSequence) {
        if (charSequence == null || f0(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isUpperCase(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String Y0(String str, String str2, int i7) {
        if (str == null || str2 == null) {
            return X0(str, i7);
        }
        return S0(X0(str + str2, i7), str2);
    }

    public static String Y1(String str, String str2) {
        return Z1(str, str2, str2);
    }

    public static boolean Z(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLetter(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String Z0(String str, String str2, String str3) {
        return a1(str, str2, str3, -1);
    }

    public static String Z1(String str, String str2, String str3) {
        int iIndexOf;
        int iIndexOf2;
        if (str == null || str2 == null || str3 == null || (iIndexOf = str.indexOf(str2)) == -1 || (iIndexOf2 = str.indexOf(str3, str2.length() + iIndexOf)) == -1) {
            return null;
        }
        return str.substring(iIndexOf + str2.length(), iIndexOf2);
    }

    public static String a(String str, int i7) {
        return b(str, 0, i7);
    }

    public static boolean a0(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLetter(charSequence.charAt(i7)) && charSequence.charAt(i7) != ' ') {
                return false;
            }
        }
        return true;
    }

    public static String a1(String str, String str2, String str3, int i7) {
        int i8;
        if (f0(str) || f0(str2) || str3 == null || i7 == 0) {
            return str;
        }
        int i9 = 0;
        int iIndexOf = str.indexOf(str2, 0);
        if (iIndexOf == -1) {
            return str;
        }
        int length = str2.length();
        int length2 = str3.length() - length;
        if (length2 < 0) {
            length2 = 0;
        }
        if (i7 < 0) {
            i8 = 16;
        } else {
            i8 = 64;
            if (i7 <= 64) {
                i8 = i7;
            }
        }
        StringBuilder sb = new StringBuilder(str.length() + (length2 * i8));
        while (iIndexOf != -1) {
            sb.append(str.substring(i9, iIndexOf));
            sb.append(str3);
            i9 = iIndexOf + length;
            i7--;
            if (i7 == 0) {
                break;
            }
            iIndexOf = str.indexOf(str2, i9);
        }
        sb.append(str.substring(i9));
        return sb.toString();
    }

    public static String[] a2(String str, String str2, String str3) {
        int iIndexOf;
        int i7;
        int iIndexOf2;
        if (str == null || f0(str2) || f0(str3)) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return b.f150899c;
        }
        int length2 = str3.length();
        int length3 = str2.length();
        ArrayList arrayList = new ArrayList();
        int i8 = 0;
        while (i8 < length - length2 && (iIndexOf = str.indexOf(str2, i8)) >= 0 && (iIndexOf2 = str.indexOf(str3, (i7 = iIndexOf + length3))) >= 0) {
            arrayList.add(str.substring(i7, iIndexOf2));
            i8 = iIndexOf2 + length2;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String b(String str, int i7, int i8) {
        if (str == null) {
            return null;
        }
        if (i8 < 4) {
            throw new IllegalArgumentException("Minimum abbreviation width is 4");
        }
        if (str.length() <= i8) {
            return str;
        }
        if (i7 > str.length()) {
            i7 = str.length();
        }
        int i9 = i8 - 3;
        if (str.length() - i7 < i9) {
            i7 = str.length() - i9;
        }
        if (i7 <= 4) {
            return str.substring(0, i9) + "...";
        }
        if (i8 < 7) {
            throw new IllegalArgumentException("Minimum abbreviation width with offset is 7");
        }
        if (i7 + i9 < str.length()) {
            return "..." + a(str.substring(i7), i9);
        }
        return "..." + str.substring(str.length() - i9);
    }

    public static boolean b0(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLetterOrDigit(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String b1(String str, char c7, char c8) {
        if (str == null) {
            return null;
        }
        return str.replace(c7, c8);
    }

    public static String b2(String str) {
        if (f0(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i7 = 0; i7 < charArray.length; i7++) {
            char c7 = charArray[i7];
            if (Character.isUpperCase(c7)) {
                charArray[i7] = Character.toLowerCase(c7);
            } else if (Character.isTitleCase(c7)) {
                charArray[i7] = Character.toLowerCase(c7);
            } else if (Character.isLowerCase(c7)) {
                charArray[i7] = Character.toUpperCase(c7);
            }
        }
        return new String(charArray);
    }

    public static String c(String str, String str2, int i7) {
        if (f0(str) || f0(str2) || i7 >= str.length() || i7 < str2.length() + 2) {
            return str;
        }
        int length = i7 - str2.length();
        int i8 = length / 2;
        int i9 = (length % 2) + i8;
        int length2 = str.length() - i8;
        StringBuilder sb = new StringBuilder(i7);
        sb.append(str.substring(0, i9));
        sb.append(str2);
        sb.append(str.substring(length2));
        return sb.toString();
    }

    public static boolean c0(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isLetterOrDigit(charSequence.charAt(i7)) && charSequence.charAt(i7) != ' ') {
                return false;
            }
        }
        return true;
    }

    public static String c1(String str, String str2, String str3) {
        if (f0(str) || f0(str2)) {
            return str;
        }
        if (str3 == null) {
            str3 = "";
        }
        int length = str3.length();
        int length2 = str.length();
        StringBuilder sb = new StringBuilder(length2);
        boolean z7 = false;
        for (int i7 = 0; i7 < length2; i7++) {
            char cCharAt = str.charAt(i7);
            int iIndexOf = str2.indexOf(cCharAt);
            if (iIndexOf >= 0) {
                if (iIndexOf < length) {
                    sb.append(str3.charAt(iIndexOf));
                }
                z7 = true;
            } else {
                sb.append(cCharAt);
            }
        }
        return z7 ? sb.toString() : str;
    }

    public static String c2(String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }

    public static String d(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(Character.toTitleCase(str.charAt(0)));
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static boolean d0(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!j.h(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String d1(String str, String[] strArr, String[] strArr2) {
        return e1(str, strArr, strArr2, false, 0);
    }

    public static String d2(String str) {
        return str == null ? "" : str.trim();
    }

    public static String e(String str, int i7) {
        return f(str, i7, ' ');
    }

    public static boolean e0(CharSequence charSequence) {
        int length;
        if (charSequence != null && (length = charSequence.length()) != 0) {
            for (int i7 = 0; i7 < length; i7++) {
                if (!Character.isWhitespace(charSequence.charAt(i7))) {
                    return false;
                }
            }
        }
        return true;
    }

    private static String e1(String str, String[] strArr, String[] strArr2, boolean z7, int i7) {
        String str2;
        String str3;
        int length;
        String str4;
        if (str == null || str.length() == 0 || strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0) {
            return str;
        }
        if (i7 < 0) {
            throw new IllegalStateException("TimeToLive of " + i7 + " is less than 0: " + str);
        }
        int length2 = strArr.length;
        int length3 = strArr2.length;
        if (length2 != length3) {
            throw new IllegalArgumentException("Search and Replace array lengths don't match: " + length2 + " vs " + length3);
        }
        boolean[] zArr = new boolean[length2];
        int i8 = -1;
        int i9 = -1;
        for (int i10 = 0; i10 < length2; i10++) {
            if (!zArr[i10] && (str4 = strArr[i10]) != null && str4.length() != 0 && strArr2[i10] != null) {
                int iIndexOf = str.indexOf(strArr[i10]);
                if (iIndexOf == -1) {
                    zArr[i10] = true;
                } else if (i8 == -1 || iIndexOf < i8) {
                    i9 = i10;
                    i8 = iIndexOf;
                }
            }
        }
        if (i8 == -1) {
            return str;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < strArr.length; i12++) {
            if (strArr[i12] != null && (str3 = strArr2[i12]) != null && (length = str3.length() - strArr[i12].length()) > 0) {
                i11 += length * 3;
            }
        }
        StringBuilder sb = new StringBuilder(str.length() + Math.min(i11, str.length() / 5));
        int length4 = 0;
        while (i8 != -1) {
            while (length4 < i8) {
                sb.append(str.charAt(length4));
                length4++;
            }
            sb.append(strArr2[i9]);
            length4 = strArr[i9].length() + i8;
            i8 = -1;
            i9 = -1;
            for (int i13 = 0; i13 < length2; i13++) {
                if (!zArr[i13] && (str2 = strArr[i13]) != null && str2.length() != 0 && strArr2[i13] != null) {
                    int iIndexOf2 = str.indexOf(strArr[i13], length4);
                    if (iIndexOf2 == -1) {
                        zArr[i13] = true;
                    } else if (i8 == -1 || iIndexOf2 < i8) {
                        i9 = i13;
                        i8 = iIndexOf2;
                    }
                }
            }
        }
        int length5 = str.length();
        while (length4 < length5) {
            sb.append(str.charAt(length4));
            length4++;
        }
        String string = sb.toString();
        return !z7 ? string : e1(string, strArr, strArr2, z7, i7 - 1);
    }

    public static String e2(String str) {
        String strC2 = c2(str);
        if (f0(strC2)) {
            return null;
        }
        return strC2;
    }

    public static String f(String str, int i7, char c7) {
        int length;
        int length2;
        return (str == null || i7 <= 0 || (length2 = i7 - (length = str.length())) <= 0) ? str : l1(E0(str, length + (length2 / 2), c7), i7, c7);
    }

    public static boolean f0(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static String f1(String str, String[] strArr, String[] strArr2) {
        return e1(str, strArr, strArr2, true, strArr == null ? 0 : strArr.length);
    }

    public static String f2(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder(length);
        sb.append(Character.toLowerCase(str.charAt(0)));
        sb.append(str.substring(1));
        return sb.toString();
    }

    public static String g(String str, int i7, String str2) {
        if (str == null || i7 <= 0) {
            return str;
        }
        if (f0(str2)) {
            str2 = " ";
        }
        int length = str.length();
        int i8 = i7 - length;
        return i8 <= 0 ? str : m1(F0(str, length + (i8 / 2), str2), i7, str2);
    }

    public static boolean g0(CharSequence charSequence) {
        return !e0(charSequence);
    }

    public static String g1(String str, String str2, String str3) {
        return a1(str, str2, str3, 1);
    }

    public static String g2(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String h(java.lang.String r6) {
        /*
            boolean r0 = f0(r6)
            if (r0 == 0) goto L7
            return r6
        L7:
            int r0 = r6.length()
            r1 = 10
            r2 = 0
            r3 = 1
            r4 = 13
            if (r0 != r3) goto L20
            char r0 = r6.charAt(r2)
            if (r0 == r4) goto L1d
            if (r0 != r1) goto L1c
            goto L1d
        L1c:
            return r6
        L1d:
            java.lang.String r6 = ""
            return r6
        L20:
            int r0 = r6.length()
            int r3 = r0 + (-1)
            char r5 = r6.charAt(r3)
            if (r5 != r1) goto L37
            int r1 = r0 + (-2)
            char r1 = r6.charAt(r1)
            if (r1 != r4) goto L3a
            int r0 = r0 + (-2)
            goto L3b
        L37:
            if (r5 == r4) goto L3a
            goto L3b
        L3a:
            r0 = r3
        L3b:
            java.lang.String r6 = r6.substring(r2, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.lang3.t.h(java.lang.String):java.lang.String");
    }

    public static boolean h0(CharSequence charSequence) {
        return !f0(charSequence);
    }

    public static String h1(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }

    public static String h2(String str, Locale locale) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase(locale);
    }

    public static String i(String str, String str2) {
        return (f0(str) || str2 == null || !str.endsWith(str2)) ? str : str.substring(0, str.length() - str2.length());
    }

    public static boolean i0(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isDigit(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String i1(String str, char c7) {
        if (str == null) {
            return null;
        }
        String[] strArrO1 = o1(str, c7);
        b.g2(strArrO1);
        return q0(strArrO1, c7);
    }

    public static String j(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length < 2) {
            return "";
        }
        int i7 = length - 1;
        String strSubstring = str.substring(0, i7);
        if (str.charAt(i7) == '\n') {
            int i8 = length - 2;
            if (strSubstring.charAt(i8) == '\r') {
                return strSubstring.substring(0, i8);
            }
        }
        return strSubstring;
    }

    public static boolean j0(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isDigit(charSequence.charAt(i7)) && charSequence.charAt(i7) != ' ') {
                return false;
            }
        }
        return true;
    }

    public static String j1(String str, int i7) {
        if (str == null) {
            return null;
        }
        return i7 < 0 ? "" : str.length() <= i7 ? str : str.substring(str.length() - i7);
    }

    public static boolean k(CharSequence charSequence, int i7) {
        return !f0(charSequence) && g.a(charSequence, i7, 0) >= 0;
    }

    public static boolean k0(CharSequence charSequence) {
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (!Character.isWhitespace(charSequence.charAt(i7))) {
                return false;
            }
        }
        return true;
    }

    public static String k1(String str, int i7) {
        return l1(str, i7, ' ');
    }

    public static boolean l(CharSequence charSequence, CharSequence charSequence2) {
        return (charSequence == null || charSequence2 == null || g.b(charSequence, charSequence2, 0) < 0) ? false : true;
    }

    public static String l0(Iterable<?> iterable, char c7) {
        if (iterable == null) {
            return null;
        }
        return n0(iterable.iterator(), c7);
    }

    public static String l1(String str, int i7, char c7) {
        if (str == null) {
            return null;
        }
        int length = i7 - str.length();
        return length <= 0 ? str : length > 8192 ? m1(str, i7, String.valueOf(c7)) : str.concat(W0(c7, length));
    }

    public static boolean m(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2 == null) {
            return false;
        }
        return n(charSequence, g.g(charSequence2));
    }

    public static String m0(Iterable<?> iterable, String str) {
        if (iterable == null) {
            return null;
        }
        return o0(iterable.iterator(), str);
    }

    public static String m1(String str, int i7, String str2) {
        if (str == null) {
            return null;
        }
        if (f0(str2)) {
            str2 = " ";
        }
        int length = str2.length();
        int length2 = i7 - str.length();
        if (length2 <= 0) {
            return str;
        }
        if (length == 1 && length2 <= 8192) {
            return l1(str, i7, str2.charAt(0));
        }
        if (length2 == length) {
            return str.concat(str2);
        }
        if (length2 < length) {
            return str.concat(str2.substring(0, length2));
        }
        char[] cArr = new char[length2];
        char[] charArray = str2.toCharArray();
        for (int i8 = 0; i8 < length2; i8++) {
            cArr[i8] = charArray[i8 % length];
        }
        return str.concat(new String(cArr));
    }

    public static boolean n(CharSequence charSequence, char... cArr) {
        if (!f0(charSequence) && !b.t0(cArr)) {
            int length = charSequence.length();
            int length2 = cArr.length;
            int i7 = length - 1;
            int i8 = length2 - 1;
            for (int i9 = 0; i9 < length; i9++) {
                char cCharAt = charSequence.charAt(i9);
                for (int i10 = 0; i10 < length2; i10++) {
                    if (cArr[i10] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i10 == i8) {
                            return true;
                        }
                        if (i9 < i7 && cArr[i10 + 1] == charSequence.charAt(i9 + 1)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String n0(Iterator<?> it, char c7) {
        if (it == null) {
            return null;
        }
        if (!it.hasNext()) {
            return "";
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return o.o(next);
        }
        StringBuilder sb = new StringBuilder(256);
        if (next != null) {
            sb.append(next);
        }
        while (it.hasNext()) {
            sb.append(c7);
            Object next2 = it.next();
            if (next2 != null) {
                sb.append(next2);
            }
        }
        return sb.toString();
    }

    public static String[] n1(String str) {
        return q1(str, null, -1);
    }

    public static boolean o(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence != null && charSequence2 != null) {
            int length = charSequence2.length();
            int length2 = charSequence.length() - length;
            for (int i7 = 0; i7 <= length2; i7++) {
                if (g.e(charSequence, true, i7, charSequence2, 0, length)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String o0(Iterator<?> it, String str) {
        if (it == null) {
            return null;
        }
        if (!it.hasNext()) {
            return "";
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return o.o(next);
        }
        StringBuilder sb = new StringBuilder(256);
        if (next != null) {
            sb.append(next);
        }
        while (it.hasNext()) {
            if (str != null) {
                sb.append(str);
            }
            Object next2 = it.next();
            if (next2 != null) {
                sb.append(next2);
            }
        }
        return sb.toString();
    }

    public static String[] o1(String str, char c7) {
        return D1(str, c7, false);
    }

    public static boolean p(CharSequence charSequence, String str) {
        if (charSequence == null || str == null) {
            return true;
        }
        return q(charSequence, str.toCharArray());
    }

    public static <T> String p0(T... tArr) {
        return s0(tArr, null);
    }

    public static String[] p1(String str, String str2) {
        return E1(str, str2, -1, false);
    }

    public static boolean q(CharSequence charSequence, char... cArr) {
        if (charSequence != null && cArr != null) {
            int length = charSequence.length();
            int i7 = length - 1;
            int length2 = cArr.length;
            int i8 = length2 - 1;
            for (int i9 = 0; i9 < length; i9++) {
                char cCharAt = charSequence.charAt(i9);
                for (int i10 = 0; i10 < length2; i10++) {
                    if (cArr[i10] == cCharAt) {
                        if (!Character.isHighSurrogate(cCharAt) || i10 == i8) {
                            return false;
                        }
                        if (i9 < i7 && cArr[i10 + 1] == charSequence.charAt(i9 + 1)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    public static String q0(Object[] objArr, char c7) {
        if (objArr == null) {
            return null;
        }
        return r0(objArr, c7, 0, objArr.length);
    }

    public static String[] q1(String str, String str2, int i7) {
        return E1(str, str2, i7, false);
    }

    public static boolean r(CharSequence charSequence, String str) {
        if (charSequence == null || str == null) {
            return false;
        }
        return s(charSequence, str.toCharArray());
    }

    public static String r0(Object[] objArr, char c7, int i7, int i8) {
        if (objArr == null) {
            return null;
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i9 * 16);
        for (int i10 = i7; i10 < i8; i10++) {
            if (i10 > i7) {
                sb.append(c7);
            }
            Object obj = objArr[i10];
            if (obj != null) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }

    public static String[] r1(String str) {
        return s1(str, false);
    }

    public static boolean s(CharSequence charSequence, char... cArr) {
        if (cArr == null || charSequence == null) {
            return false;
        }
        if (charSequence.length() == 0) {
            return true;
        }
        return cArr.length != 0 && S(charSequence, cArr) == -1;
    }

    public static String s0(Object[] objArr, String str) {
        if (objArr == null) {
            return null;
        }
        return t0(objArr, str, 0, objArr.length);
    }

    private static String[] s1(String str, boolean z7) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return b.f150899c;
        }
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i7 = 0;
        int type = Character.getType(charArray[0]);
        for (int i8 = 1; i8 < charArray.length; i8++) {
            int type2 = Character.getType(charArray[i8]);
            if (type2 != type) {
                if (z7 && type2 == 2 && type == 1) {
                    int i9 = i8 - 1;
                    if (i9 != i7) {
                        arrayList.add(new String(charArray, i7, i9 - i7));
                        i7 = i9;
                    }
                } else {
                    arrayList.add(new String(charArray, i7, i8 - i7));
                    i7 = i8;
                }
                type = type2;
            }
        }
        arrayList.add(new String(charArray, i7, charArray.length - i7));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean t(CharSequence charSequence) {
        if (f0(charSequence)) {
            return false;
        }
        int length = charSequence.length();
        for (int i7 = 0; i7 < length; i7++) {
            if (Character.isWhitespace(charSequence.charAt(i7))) {
                return true;
            }
        }
        return false;
    }

    public static String t0(Object[] objArr, String str, int i7, int i8) {
        if (objArr == null) {
            return null;
        }
        if (str == null) {
            str = "";
        }
        int i9 = i8 - i7;
        if (i9 <= 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(i9 * 16);
        for (int i10 = i7; i10 < i8; i10++) {
            if (i10 > i7) {
                sb.append(str);
            }
            Object obj = objArr[i10];
            if (obj != null) {
                sb.append(obj);
            }
        }
        return sb.toString();
    }

    public static String[] t1(String str) {
        return s1(str, true);
    }

    public static int u(CharSequence charSequence, CharSequence charSequence2) {
        int length = 0;
        if (f0(charSequence) || f0(charSequence2)) {
            return 0;
        }
        int i7 = 0;
        while (true) {
            int iB = g.b(charSequence, charSequence2, length);
            if (iB == -1) {
                return i7;
            }
            i7++;
            length = iB + charSequence2.length();
        }
    }

    public static int u0(CharSequence charSequence, int i7) {
        if (f0(charSequence)) {
            return -1;
        }
        return g.c(charSequence, i7, charSequence.length());
    }

    public static String[] u1(String str, String str2) {
        return y1(str, str2, -1, false);
    }

    public static <T extends CharSequence> T v(T t7, T t8) {
        return e0(t7) ? t8 : t7;
    }

    public static int v0(CharSequence charSequence, int i7, int i8) {
        if (f0(charSequence)) {
            return -1;
        }
        return g.c(charSequence, i7, i8);
    }

    public static String[] v1(String str, String str2, int i7) {
        return y1(str, str2, i7, false);
    }

    public static <T extends CharSequence> T w(T t7, T t8) {
        return f0(t7) ? t8 : t7;
    }

    public static int w0(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return g.d(charSequence, charSequence2, charSequence.length());
    }

    public static String[] w1(String str, String str2) {
        return y1(str, str2, -1, true);
    }

    public static String x(String str) {
        return str == null ? "" : str;
    }

    public static int x0(CharSequence charSequence, CharSequence charSequence2, int i7) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return g.d(charSequence, charSequence2, i7);
    }

    public static String[] x1(String str, String str2, int i7) {
        return y1(str, str2, i7, true);
    }

    public static String y(String str, String str2) {
        return str == null ? str2 : str;
    }

    public static int y0(CharSequence charSequence, CharSequence... charSequenceArr) {
        int iD;
        int i7 = -1;
        if (charSequence != null && charSequenceArr != null) {
            for (CharSequence charSequence2 : charSequenceArr) {
                if (charSequence2 != null && (iD = g.d(charSequence, charSequence2, charSequence.length())) > i7) {
                    i7 = iD;
                }
            }
        }
        return i7;
    }

    private static String[] y1(String str, String str2, int i7, boolean z7) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length == 0) {
            return b.f150899c;
        }
        if (str2 == null || "".equals(str2)) {
            return E1(str, null, i7, z7);
        }
        int length2 = str2.length();
        ArrayList arrayList = new ArrayList();
        int iIndexOf = 0;
        int i8 = 0;
        int i9 = 0;
        while (iIndexOf < length) {
            iIndexOf = str.indexOf(str2, i8);
            if (iIndexOf > -1) {
                if (iIndexOf > i8) {
                    i9++;
                    if (i9 == i7) {
                        arrayList.add(str.substring(i8));
                    } else {
                        arrayList.add(str.substring(i8, iIndexOf));
                    }
                } else if (z7) {
                    i9++;
                    if (i9 == i7) {
                        arrayList.add(str.substring(i8));
                        iIndexOf = length;
                    } else {
                        arrayList.add("");
                    }
                }
                i8 = iIndexOf + length2;
            } else {
                arrayList.add(str.substring(i8));
            }
            iIndexOf = length;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String z(String str) {
        if (f0(str)) {
            return str;
        }
        int length = str.length();
        char[] cArr = new char[length];
        int i7 = 0;
        for (int i8 = 0; i8 < length; i8++) {
            if (!Character.isWhitespace(str.charAt(i8))) {
                cArr[i7] = str.charAt(i8);
                i7++;
            }
        }
        return i7 == length ? str : new String(cArr, 0, i7);
    }

    public static int z0(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence == null || charSequence2 == null) {
            return -1;
        }
        return A0(charSequence, charSequence2, charSequence.length());
    }

    public static String[] z1(String str) {
        return E1(str, null, -1, true);
    }
}
