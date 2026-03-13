package org.apache.commons.lang3;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes6.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f151346a = "The value %s is not in the specified exclusive range of %s to %s";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f151347b = "The value %s is not in the specified inclusive range of %s to %s";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f151348c = "The string %s does not match the pattern %s";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f151349d = "The validated object is null";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f151350e = "The validated expression is false";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f151351f = "The validated array contains null element at index: %d";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f151352g = "The validated collection contains null element at index: %d";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f151353h = "The validated character sequence is blank";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f151354i = "The validated array is empty";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f151355j = "The validated character sequence is empty";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f151356k = "The validated collection is empty";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f151357l = "The validated map is empty";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f151358m = "The validated array index is invalid: %d";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f151359n = "The validated character sequence index is invalid: %d";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f151360o = "The validated collection index is invalid: %d";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f151361p = "The validated state is false";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f151362q = "The validated class can not be converted to the %s class";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f151363r = "The validated object is not an instance of %s";

    public static <T> T[] A(T[] tArr) {
        return (T[]) B(tArr, f151354i, new Object[0]);
    }

    public static <T> T[] B(T[] tArr, String str, Object... objArr) {
        if (tArr == null) {
            throw new NullPointerException(String.format(str, objArr));
        }
        if (tArr.length != 0) {
            return tArr;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static <T> T C(T t7) {
        return (T) D(t7, f151349d, new Object[0]);
    }

    public static <T> T D(T t7, String str, Object... objArr) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(String.format(str, objArr));
    }

    public static <T extends CharSequence> T E(T t7, int i7) {
        return (T) F(t7, i7, f151359n, Integer.valueOf(i7));
    }

    public static <T extends CharSequence> T F(T t7, int i7, String str, Object... objArr) {
        C(t7);
        if (i7 < 0 || i7 >= t7.length()) {
            throw new IndexOutOfBoundsException(String.format(str, objArr));
        }
        return t7;
    }

    public static <T extends Collection<?>> T G(T t7, int i7) {
        return (T) H(t7, i7, f151360o, Integer.valueOf(i7));
    }

    public static <T extends Collection<?>> T H(T t7, int i7, String str, Object... objArr) {
        C(t7);
        if (i7 < 0 || i7 >= t7.size()) {
            throw new IndexOutOfBoundsException(String.format(str, objArr));
        }
        return t7;
    }

    public static <T> T[] I(T[] tArr, int i7) {
        return (T[]) J(tArr, i7, f151358m, Integer.valueOf(i7));
    }

    public static <T> T[] J(T[] tArr, int i7, String str, Object... objArr) {
        C(tArr);
        if (i7 < 0 || i7 >= tArr.length) {
            throw new IndexOutOfBoundsException(String.format(str, objArr));
        }
        return tArr;
    }

    public static void K(boolean z7) {
        if (!z7) {
            throw new IllegalStateException(f151361p);
        }
    }

    public static void L(boolean z7, String str, Object... objArr) {
        if (!z7) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }

    public static <T> void a(T t7, T t8, Comparable<T> comparable) {
        if (comparable.compareTo(t7) <= 0 || comparable.compareTo(t8) >= 0) {
            throw new IllegalArgumentException(String.format(f151346a, comparable, t7, t8));
        }
    }

    public static <T> void b(T t7, T t8, Comparable<T> comparable, String str, Object... objArr) {
        if (comparable.compareTo(t7) <= 0 || comparable.compareTo(t8) >= 0) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static <T> void c(T t7, T t8, Comparable<T> comparable) {
        if (comparable.compareTo(t7) < 0 || comparable.compareTo(t8) > 0) {
            throw new IllegalArgumentException(String.format(f151347b, comparable, t7, t8));
        }
    }

    public static <T> void d(T t7, T t8, Comparable<T> comparable, String str, Object... objArr) {
        if (comparable.compareTo(t7) < 0 || comparable.compareTo(t8) > 0) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void e(Class<?> cls, Class<?> cls2) {
        if (!cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException(String.format(f151362q, cls.getName()));
        }
    }

    public static void f(Class<?> cls, Class<?> cls2, String str, Object... objArr) {
        if (!cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void g(Class<?> cls, Object obj) {
        if (!cls.isInstance(obj)) {
            throw new IllegalArgumentException(String.format(f151363r, cls.getName()));
        }
    }

    public static void h(Class<?> cls, Object obj, String str, Object... objArr) {
        if (!cls.isInstance(obj)) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void i(boolean z7) {
        if (!z7) {
            throw new IllegalArgumentException(f151350e);
        }
    }

    public static void j(boolean z7, String str, double d7) {
        if (!z7) {
            throw new IllegalArgumentException(String.format(str, new Double(d7)));
        }
    }

    public static void k(boolean z7, String str, long j7) {
        if (!z7) {
            throw new IllegalArgumentException(String.format(str, Long.valueOf(j7)));
        }
    }

    public static void l(boolean z7, String str, Object... objArr) {
        if (!z7) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void m(CharSequence charSequence, String str) {
        if (!Pattern.matches(str, charSequence)) {
            throw new IllegalArgumentException(String.format(f151348c, charSequence, str));
        }
    }

    public static void n(CharSequence charSequence, String str, String str2, Object... objArr) {
        if (!Pattern.matches(str, charSequence)) {
            throw new IllegalArgumentException(String.format(str2, objArr));
        }
    }

    public static <T extends Iterable<?>> T o(T t7) {
        return (T) p(t7, f151352g, new Object[0]);
    }

    public static <T extends Iterable<?>> T p(T t7, String str, Object... objArr) {
        C(t7);
        Iterator it = t7.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException(String.format(str, b.z(objArr, Integer.valueOf(i7))));
            }
            i7++;
        }
        return t7;
    }

    public static <T> T[] q(T[] tArr) {
        return (T[]) r(tArr, f151351f, new Object[0]);
    }

    public static <T> T[] r(T[] tArr, String str, Object... objArr) {
        C(tArr);
        for (int i7 = 0; i7 < tArr.length; i7++) {
            if (tArr[i7] == null) {
                throw new IllegalArgumentException(String.format(str, b.o(objArr, Integer.valueOf(i7))));
            }
        }
        return tArr;
    }

    public static <T extends CharSequence> T s(T t7) {
        return (T) t(t7, f151353h, new Object[0]);
    }

    public static <T extends CharSequence> T t(T t7, String str, Object... objArr) {
        if (t7 == null) {
            throw new NullPointerException(String.format(str, objArr));
        }
        if (t.e0(t7)) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
        return t7;
    }

    public static <T extends CharSequence> T u(T t7) {
        return (T) v(t7, f151355j, new Object[0]);
    }

    public static <T extends CharSequence> T v(T t7, String str, Object... objArr) {
        if (t7 == null) {
            throw new NullPointerException(String.format(str, objArr));
        }
        if (t7.length() != 0) {
            return t7;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static <T extends Collection<?>> T w(T t7) {
        return (T) x(t7, f151356k, new Object[0]);
    }

    public static <T extends Collection<?>> T x(T t7, String str, Object... objArr) {
        if (t7 == null) {
            throw new NullPointerException(String.format(str, objArr));
        }
        if (t7.size() != 0) {
            return t7;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    public static <T extends Map<?, ?>> T y(T t7) {
        return (T) z(t7, f151357l, new Object[0]);
    }

    public static <T extends Map<?, ?>> T z(T t7, String str, Object... objArr) {
        if (t7 == null) {
            throw new NullPointerException(String.format(str, objArr));
        }
        if (t7.size() != 0) {
            return t7;
        }
        throw new IllegalArgumentException(String.format(str, objArr));
    }
}
