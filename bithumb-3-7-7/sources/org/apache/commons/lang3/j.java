package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes6.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f151052a = "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u007f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f151053b = new String[128];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Character[] f151054c = new Character[128];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final char f151055d = '\n';

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char f151056e = '\r';

    static {
        for (int i7 = 127; i7 >= 0; i7--) {
            f151053b[i7] = f151052a.substring(i7, i7 + 1);
            f151054c[i7] = new Character((char) i7);
        }
    }

    public static boolean a(char c7) {
        return c7 < 128;
    }

    public static boolean b(char c7) {
        return (c7 >= 'A' && c7 <= 'Z') || (c7 >= 'a' && c7 <= 'z');
    }

    public static boolean c(char c7) {
        return c7 >= 'a' && c7 <= 'z';
    }

    public static boolean d(char c7) {
        return c7 >= 'A' && c7 <= 'Z';
    }

    public static boolean e(char c7) {
        return (c7 >= 'A' && c7 <= 'Z') || (c7 >= 'a' && c7 <= 'z') || (c7 >= '0' && c7 <= '9');
    }

    public static boolean f(char c7) {
        return c7 < ' ' || c7 == 127;
    }

    public static boolean g(char c7) {
        return c7 >= '0' && c7 <= '9';
    }

    public static boolean h(char c7) {
        return c7 >= ' ' && c7 < 127;
    }

    public static char i(Character ch) {
        if (ch != null) {
            return ch.charValue();
        }
        throw new IllegalArgumentException("The Character must not be null");
    }

    public static char j(Character ch, char c7) {
        return ch == null ? c7 : ch.charValue();
    }

    public static char k(String str) {
        if (t.f0(str)) {
            throw new IllegalArgumentException("The String must not be empty");
        }
        return str.charAt(0);
    }

    public static char l(String str, char c7) {
        return t.f0(str) ? c7 : str.charAt(0);
    }

    public static Character m(char c7) {
        Character[] chArr = f151054c;
        return c7 < chArr.length ? chArr[c7] : new Character(c7);
    }

    public static Character n(String str) {
        if (t.f0(str)) {
            return null;
        }
        return m(str.charAt(0));
    }

    public static int o(char c7) {
        if (g(c7)) {
            return c7 - '0';
        }
        throw new IllegalArgumentException("The character " + c7 + " is not in the range '0' - '9'");
    }

    public static int p(char c7, int i7) {
        return !g(c7) ? i7 : c7 - '0';
    }

    public static int q(Character ch) {
        if (ch != null) {
            return o(ch.charValue());
        }
        throw new IllegalArgumentException("The character must not be null");
    }

    public static int r(Character ch, int i7) {
        return ch == null ? i7 : p(ch.charValue(), i7);
    }

    public static String s(char c7) {
        return c7 < 128 ? f151053b[c7] : new String(new char[]{c7});
    }

    public static String t(Character ch) {
        if (ch == null) {
            return null;
        }
        return s(ch.charValue());
    }

    public static String u(char c7) {
        if (c7 < 16) {
            return "\\u000" + Integer.toHexString(c7);
        }
        if (c7 < 256) {
            return "\\u00" + Integer.toHexString(c7);
        }
        if (c7 < 4096) {
            return "\\u0" + Integer.toHexString(c7);
        }
        return "\\u" + Integer.toHexString(c7);
    }

    public static String v(Character ch) {
        if (ch == null) {
            return null;
        }
        return u(ch.charValue());
    }
}
