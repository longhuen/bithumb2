package androidx.core.text;

import android.text.SpannableStringBuilder;
import com.raonsecure.oms.auth.utility.crypto.oms_ab;
import java.util.Locale;
import kotlin.text.S;

/* JADX INFO: renamed from: androidx.core.text.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1723a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final F f18744d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final char f18745e = 8234;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final char f18746f = 8235;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final char f18747g = 8236;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final char f18748h = 8206;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final char f18749i = 8207;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f18750j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f18751k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f18752l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f18753m = 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f18754n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final C1723a f18755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final C1723a f18756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f18757q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f18758r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f18759s = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f18761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F f18762c;

    /* JADX INFO: renamed from: androidx.core.text.a$b */
    private static class b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f18766f = 1792;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final byte[] f18767g = new byte[f18766f];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CharSequence f18768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f18769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f18771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private char f18772e;

        static {
            for (int i7 = 0; i7 < f18766f; i7++) {
                f18767g[i7] = Character.getDirectionality(i7);
            }
        }

        b(CharSequence charSequence, boolean z7) {
            this.f18768a = charSequence;
            this.f18769b = z7;
            this.f18770c = charSequence.length();
        }

        private static byte c(char c7) {
            return c7 < f18766f ? f18767g[c7] : Character.getDirectionality(c7);
        }

        private byte f() {
            char cCharAt;
            int i7 = this.f18771d;
            do {
                int i8 = this.f18771d;
                if (i8 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f18768a;
                int i9 = i8 - 1;
                this.f18771d = i9;
                cCharAt = charSequence.charAt(i9);
                this.f18772e = cCharAt;
                if (cCharAt == '&') {
                    return oms_ab.f122597c;
                }
            } while (cCharAt != ';');
            this.f18771d = i7;
            this.f18772e = ';';
            return (byte) 13;
        }

        private byte g() {
            char cCharAt;
            do {
                int i7 = this.f18771d;
                if (i7 >= this.f18770c) {
                    return oms_ab.f122597c;
                }
                CharSequence charSequence = this.f18768a;
                this.f18771d = i7 + 1;
                cCharAt = charSequence.charAt(i7);
                this.f18772e = cCharAt;
            } while (cCharAt != ';');
            return oms_ab.f122597c;
        }

        private byte h() {
            char cCharAt;
            int i7 = this.f18771d;
            while (true) {
                int i8 = this.f18771d;
                if (i8 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f18768a;
                int i9 = i8 - 1;
                this.f18771d = i9;
                char cCharAt2 = charSequence.charAt(i9);
                this.f18772e = cCharAt2;
                if (cCharAt2 == '<') {
                    return oms_ab.f122597c;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i10 = this.f18771d;
                        if (i10 > 0) {
                            CharSequence charSequence2 = this.f18768a;
                            int i11 = i10 - 1;
                            this.f18771d = i11;
                            cCharAt = charSequence2.charAt(i11);
                            this.f18772e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f18771d = i7;
            this.f18772e = S.f144677f;
            return (byte) 13;
        }

        private byte i() {
            char cCharAt;
            int i7 = this.f18771d;
            while (true) {
                int i8 = this.f18771d;
                if (i8 >= this.f18770c) {
                    this.f18771d = i7;
                    this.f18772e = S.f144676e;
                    return (byte) 13;
                }
                CharSequence charSequence = this.f18768a;
                this.f18771d = i8 + 1;
                char cCharAt2 = charSequence.charAt(i8);
                this.f18772e = cCharAt2;
                if (cCharAt2 == '>') {
                    return oms_ab.f122597c;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i9 = this.f18771d;
                        if (i9 < this.f18770c) {
                            CharSequence charSequence2 = this.f18768a;
                            this.f18771d = i9 + 1;
                            cCharAt = charSequence2.charAt(i9);
                            this.f18772e = cCharAt;
                        }
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        byte a() {
            char cCharAt = this.f18768a.charAt(this.f18771d - 1);
            this.f18772e = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f18768a, this.f18771d);
                this.f18771d -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f18771d--;
            byte bC = c(this.f18772e);
            if (!this.f18769b) {
                return bC;
            }
            char c7 = this.f18772e;
            return c7 == '>' ? h() : c7 == ';' ? f() : bC;
        }

        byte b() {
            char cCharAt = this.f18768a.charAt(this.f18771d);
            this.f18772e = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f18768a, this.f18771d);
                this.f18771d += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f18771d++;
            byte bC = c(this.f18772e);
            if (!this.f18769b) {
                return bC;
            }
            char c7 = this.f18772e;
            return c7 == '<' ? i() : c7 == '&' ? g() : bC;
        }

        int d() {
            this.f18771d = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (this.f18771d < this.f18770c && i7 == 0) {
                byte b7 = b();
                if (b7 != 0) {
                    if (b7 == 1 || b7 == 2) {
                        if (i9 == 0) {
                            return 1;
                        }
                    } else if (b7 != 9) {
                        switch (b7) {
                            case 14:
                            case 15:
                                i9++;
                                i8 = -1;
                                continue;
                            case 16:
                            case 17:
                                i9++;
                                i8 = 1;
                                continue;
                            case 18:
                                i9--;
                                i8 = 0;
                                continue;
                        }
                    }
                } else if (i9 == 0) {
                    return -1;
                }
                i7 = i9;
            }
            if (i7 == 0) {
                return 0;
            }
            if (i8 != 0) {
                return i8;
            }
            while (this.f18771d > 0) {
                switch (a()) {
                    case 14:
                    case 15:
                        if (i7 == i9) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i7 == i9) {
                            return 1;
                        }
                        break;
                    case 18:
                        i9++;
                        continue;
                }
                i9--;
            }
            return 0;
        }

        int e() {
            this.f18771d = this.f18770c;
            int i7 = 0;
            int i8 = 0;
            while (this.f18771d > 0) {
                byte bA = a();
                if (bA == 0) {
                    if (i7 == 0) {
                        return -1;
                    }
                    if (i8 == 0) {
                        i8 = i7;
                    }
                } else if (bA == 1 || bA == 2) {
                    if (i7 == 0) {
                        return 1;
                    }
                    if (i8 == 0) {
                        i8 = i7;
                    }
                } else if (bA != 9) {
                    switch (bA) {
                        case 14:
                        case 15:
                            if (i8 == i7) {
                                return -1;
                            }
                            i7--;
                            break;
                        case 16:
                        case 17:
                            if (i8 == i7) {
                                return 1;
                            }
                            i7--;
                            break;
                        case 18:
                            i7++;
                            break;
                        default:
                            if (i8 == 0) {
                                i8 = i7;
                            }
                            break;
                    }
                } else {
                    continue;
                }
            }
            return 0;
        }
    }

    static {
        F f7 = G.f18728c;
        f18744d = f7;
        f18750j = Character.toString(f18748h);
        f18751k = Character.toString(f18749i);
        f18755o = new C1723a(false, 2, f7);
        f18756p = new C1723a(true, 2, f7);
    }

    C1723a(boolean z7, int i7, F f7) {
        this.f18760a = z7;
        this.f18761b = i7;
        this.f18762c = f7;
    }

    private static int a(CharSequence charSequence) {
        return new b(charSequence, false).d();
    }

    private static int b(CharSequence charSequence) {
        return new b(charSequence, false).e();
    }

    public static C1723a c() {
        return new C0133a().a();
    }

    public static C1723a d(Locale locale) {
        return new C0133a(locale).a();
    }

    public static C1723a e(boolean z7) {
        return new C0133a(z7).a();
    }

    static boolean j(Locale locale) {
        return H.b(locale) == 1;
    }

    private String k(CharSequence charSequence, F f7) {
        boolean zA = f7.a(charSequence, 0, charSequence.length());
        return (this.f18760a || !(zA || b(charSequence) == 1)) ? this.f18760a ? (!zA || b(charSequence) == -1) ? f18751k : "" : "" : f18750j;
    }

    private String l(CharSequence charSequence, F f7) {
        boolean zA = f7.a(charSequence, 0, charSequence.length());
        return (this.f18760a || !(zA || a(charSequence) == 1)) ? this.f18760a ? (!zA || a(charSequence) == -1) ? f18751k : "" : "" : f18750j;
    }

    public boolean f() {
        return (this.f18761b & 2) != 0;
    }

    public boolean g(CharSequence charSequence) {
        return this.f18762c.a(charSequence, 0, charSequence.length());
    }

    public boolean h(String str) {
        return g(str);
    }

    public boolean i() {
        return this.f18760a;
    }

    public CharSequence m(CharSequence charSequence) {
        return o(charSequence, this.f18762c, true);
    }

    public CharSequence n(CharSequence charSequence, F f7) {
        return o(charSequence, f7, true);
    }

    public CharSequence o(CharSequence charSequence, F f7, boolean z7) {
        if (charSequence == null) {
            return null;
        }
        boolean zA = f7.a(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (f() && z7) {
            spannableStringBuilder.append((CharSequence) l(charSequence, zA ? G.f18727b : G.f18726a));
        }
        if (zA != this.f18760a) {
            spannableStringBuilder.append(zA ? f18746f : f18745e);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append(f18747g);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z7) {
            spannableStringBuilder.append((CharSequence) k(charSequence, zA ? G.f18727b : G.f18726a));
        }
        return spannableStringBuilder;
    }

    public CharSequence p(CharSequence charSequence, boolean z7) {
        return o(charSequence, this.f18762c, z7);
    }

    public String q(String str) {
        return s(str, this.f18762c, true);
    }

    public String r(String str, F f7) {
        return s(str, f7, true);
    }

    public String s(String str, F f7, boolean z7) {
        if (str == null) {
            return null;
        }
        return o(str, f7, z7).toString();
    }

    public String t(String str, boolean z7) {
        return s(str, this.f18762c, z7);
    }

    /* JADX INFO: renamed from: androidx.core.text.a$a, reason: collision with other inner class name */
    public static final class C0133a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f18763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f18764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private F f18765c;

        public C0133a() {
            c(C1723a.j(Locale.getDefault()));
        }

        private static C1723a b(boolean z7) {
            return z7 ? C1723a.f18756p : C1723a.f18755o;
        }

        private void c(boolean z7) {
            this.f18763a = z7;
            this.f18765c = C1723a.f18744d;
            this.f18764b = 2;
        }

        public C1723a a() {
            return (this.f18764b == 2 && this.f18765c == C1723a.f18744d) ? b(this.f18763a) : new C1723a(this.f18763a, this.f18764b, this.f18765c);
        }

        public C0133a d(F f7) {
            this.f18765c = f7;
            return this;
        }

        public C0133a e(boolean z7) {
            if (z7) {
                this.f18764b |= 2;
            } else {
                this.f18764b &= -3;
            }
            return this;
        }

        public C0133a(boolean z7) {
            c(z7);
        }

        public C0133a(Locale locale) {
            c(C1723a.j(locale));
        }
    }
}
