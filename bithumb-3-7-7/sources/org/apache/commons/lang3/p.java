package org.apache.commons.lang3;

import java.util.Random;
import okio.k0;

/* JADX INFO: loaded from: classes6.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Random f151083a = new Random();

    public static String a(int i7) {
        return f(i7, false, false);
    }

    public static String b(int i7, int i8, int i9, boolean z7, boolean z8) {
        return d(i7, i8, i9, z7, z8, null, f151083a);
    }

    public static String c(int i7, int i8, int i9, boolean z7, boolean z8, char... cArr) {
        return d(i7, i8, i9, z7, z8, cArr, f151083a);
    }

    public static String d(int i7, int i8, int i9, boolean z7, boolean z8, char[] cArr, Random random) {
        if (i7 == 0) {
            return "";
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("Requested random string length " + i7 + " is less than 0.");
        }
        if (i8 == 0 && i9 == 0) {
            if (z7 || z8) {
                i9 = 123;
                i8 = 32;
            } else {
                i8 = 0;
                i9 = Integer.MAX_VALUE;
            }
        }
        char[] cArr2 = new char[i7];
        int i10 = i9 - i8;
        while (true) {
            int i11 = i7 - 1;
            if (i7 == 0) {
                return new String(cArr2);
            }
            char cNextInt = cArr == null ? (char) (random.nextInt(i10) + i8) : cArr[random.nextInt(i10) + i8];
            if ((z7 && Character.isLetter(cNextInt)) || ((z8 && Character.isDigit(cNextInt)) || (!z7 && !z8))) {
                if (cNextInt < 56320 || cNextInt > 57343) {
                    if (cNextInt < 55296 || cNextInt > 56191) {
                        if (cNextInt < 56192 || cNextInt > 56319) {
                            cArr2[i11] = cNextInt;
                            i7 = i11;
                        }
                    } else if (i11 != 0) {
                        cArr2[i11] = (char) (random.nextInt(128) + k0.f150825e);
                        i7 -= 2;
                        cArr2[i7] = cNextInt;
                    }
                } else if (i11 != 0) {
                    cArr2[i11] = cNextInt;
                    i7 -= 2;
                    cArr2[i7] = (char) (random.nextInt(128) + 55296);
                }
            }
        }
    }

    public static String e(int i7, String str) {
        return str == null ? d(i7, 0, 0, false, false, null, f151083a) : g(i7, str.toCharArray());
    }

    public static String f(int i7, boolean z7, boolean z8) {
        return b(i7, 0, 0, z7, z8);
    }

    public static String g(int i7, char... cArr) {
        return cArr == null ? d(i7, 0, 0, false, false, null, f151083a) : d(i7, 0, cArr.length, false, false, cArr, f151083a);
    }

    public static String h(int i7) {
        return f(i7, true, false);
    }

    public static String i(int i7) {
        return f(i7, true, true);
    }

    public static String j(int i7) {
        return b(i7, 32, 127, false, false);
    }

    public static String k(int i7) {
        return f(i7, false, true);
    }
}
