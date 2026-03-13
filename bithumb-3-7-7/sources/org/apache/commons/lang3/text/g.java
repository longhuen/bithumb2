package org.apache.commons.lang3.text;

import java.util.Arrays;
import kotlin.text.S;
import org.apache.commons.lang3.t;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f151153a = new a(',');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f151154b = new a('\t');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f151155c = new a(' ');

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f151156d = new b(" \t\n\r\f".toCharArray());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g f151157e = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final g f151158f = new a('\'');

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final g f151159g = new a(S.f144673b);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final g f151160h = new b("'\"".toCharArray());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final g f151161i = new c();

    static final class a extends g {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final char f151162j;

        a(char c7) {
            this.f151162j = c7;
        }

        @Override // org.apache.commons.lang3.text.g
        public int g(char[] cArr, int i7, int i8, int i9) {
            return this.f151162j == cArr[i7] ? 1 : 0;
        }
    }

    static final class b extends g {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final char[] f151163j;

        b(char[] cArr) {
            char[] cArr2 = (char[]) cArr.clone();
            this.f151163j = cArr2;
            Arrays.sort(cArr2);
        }

        @Override // org.apache.commons.lang3.text.g
        public int g(char[] cArr, int i7, int i8, int i9) {
            return Arrays.binarySearch(this.f151163j, cArr[i7]) >= 0 ? 1 : 0;
        }
    }

    static final class c extends g {
        c() {
        }

        @Override // org.apache.commons.lang3.text.g
        public int g(char[] cArr, int i7, int i8, int i9) {
            return 0;
        }
    }

    static final class d extends g {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final char[] f151164j;

        d(String str) {
            this.f151164j = str.toCharArray();
        }

        @Override // org.apache.commons.lang3.text.g
        public int g(char[] cArr, int i7, int i8, int i9) {
            int length = this.f151164j.length;
            if (i7 + length > i9) {
                return 0;
            }
            int i10 = 0;
            while (true) {
                char[] cArr2 = this.f151164j;
                if (i10 >= cArr2.length) {
                    return length;
                }
                if (cArr2[i10] != cArr[i7]) {
                    return 0;
                }
                i10++;
                i7++;
            }
        }
    }

    static final class e extends g {
        e() {
        }

        @Override // org.apache.commons.lang3.text.g
        public int g(char[] cArr, int i7, int i8, int i9) {
            return cArr[i7] <= ' ' ? 1 : 0;
        }
    }

    protected g() {
    }

    public static g a(char c7) {
        return new a(c7);
    }

    public static g b(String str) {
        return (str == null || str.length() == 0) ? f151161i : str.length() == 1 ? new a(str.charAt(0)) : new b(str.toCharArray());
    }

    public static g c(char... cArr) {
        return (cArr == null || cArr.length == 0) ? f151161i : cArr.length == 1 ? new a(cArr[0]) : new b(cArr);
    }

    public static g d() {
        return f151153a;
    }

    public static g e() {
        return f151159g;
    }

    public static g h() {
        return f151161i;
    }

    public static g i() {
        return f151160h;
    }

    public static g j() {
        return f151158f;
    }

    public static g k() {
        return f151155c;
    }

    public static g l() {
        return f151156d;
    }

    public static g m(String str) {
        return t.f0(str) ? f151161i : new d(str);
    }

    public static g n() {
        return f151154b;
    }

    public static g o() {
        return f151157e;
    }

    public int f(char[] cArr, int i7) {
        return g(cArr, i7, 0, cArr.length);
    }

    public abstract int g(char[] cArr, int i7, int i8, int i9);
}
