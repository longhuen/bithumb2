package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.InterfaceC7318e0;
import kotlin.KotlinNullPointerException;
import kotlin.UninitializedPropertyAccessException;

/* JADX INFO: loaded from: classes5.dex */
public class Intrinsics {

    @InterfaceC7318e0(version = "1.4")
    public static class a {
        private a() {
        }
    }

    private Intrinsics() {
    }

    public static String A(String str, Object obj) {
        return str + obj;
    }

    public static void B() {
        throw ((AssertionError) y(new AssertionError()));
    }

    public static void C(String str) {
        throw ((AssertionError) y(new AssertionError(str)));
    }

    public static void D() {
        throw ((IllegalArgumentException) y(new IllegalArgumentException()));
    }

    public static void E(String str) {
        throw ((IllegalArgumentException) y(new IllegalArgumentException(str)));
    }

    public static void F() {
        throw ((IllegalStateException) y(new IllegalStateException()));
    }

    public static void G(String str) {
        throw ((IllegalStateException) y(new IllegalStateException(str)));
    }

    @InterfaceC7318e0(version = "1.4")
    public static void H() {
        throw ((NullPointerException) y(new NullPointerException()));
    }

    @InterfaceC7318e0(version = "1.4")
    public static void I(String str) {
        throw ((NullPointerException) y(new NullPointerException(str)));
    }

    public static void J() {
        throw ((KotlinNullPointerException) y(new KotlinNullPointerException()));
    }

    public static void K(String str) {
        throw ((KotlinNullPointerException) y(new KotlinNullPointerException(str)));
    }

    private static void L(String str) {
        throw ((IllegalArgumentException) y(new IllegalArgumentException(t(str))));
    }

    private static void M(String str) {
        throw ((NullPointerException) y(new NullPointerException(t(str))));
    }

    public static void N() {
        O("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    public static void O(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void P(String str) {
        throw ((UninitializedPropertyAccessException) y(new UninitializedPropertyAccessException(str)));
    }

    public static void Q(String str) {
        P("lateinit property " + str + " has not been initialized");
    }

    @InterfaceC7318e0(version = "1.1")
    public static boolean a(double d7, Double d8) {
        return d8 != null && d7 == d8.doubleValue();
    }

    @InterfaceC7318e0(version = "1.1")
    public static boolean b(float f7, Float f8) {
        return f8 != null && f7 == f8.floatValue();
    }

    @InterfaceC7318e0(version = "1.1")
    public static boolean c(Double d7, double d8) {
        return d7 != null && d7.doubleValue() == d8;
    }

    public static void checkNotNullExpressionValue(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) y(new NullPointerException(str + " must not be null")));
    }

    public static void checkNotNullParameter(Object obj, String str) {
        if (obj == null) {
            M(str);
        }
    }

    @InterfaceC7318e0(version = "1.1")
    public static boolean d(Double d7, Double d8) {
        if (d7 == null) {
            if (d8 != null) {
                return false;
            }
        } else if (d8 == null || d7.doubleValue() != d8.doubleValue()) {
            return false;
        }
        return true;
    }

    @InterfaceC7318e0(version = "1.1")
    public static boolean e(Float f7, float f8) {
        return f7 != null && f7.floatValue() == f8;
    }

    @InterfaceC7318e0(version = "1.1")
    public static boolean f(Float f7, Float f8) {
        if (f7 == null) {
            if (f8 != null) {
                return false;
            }
        } else if (f8 == null || f7.floatValue() != f8.floatValue()) {
            return false;
        }
        return true;
    }

    public static boolean g(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) y(new IllegalStateException(str + " must not be null")));
    }

    public static void i(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) y(new IllegalStateException(str)));
        }
    }

    public static void j(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) y(new IllegalStateException("Field specified as non-null is null: " + str + "." + str2)));
    }

    public static void k(String str) throws ClassNotFoundException {
        String strReplace = str.replace('/', org.apache.commons.lang3.k.f151057a);
        try {
            Class.forName(strReplace);
        } catch (ClassNotFoundException e7) {
            throw ((ClassNotFoundException) y(new ClassNotFoundException("Class " + strReplace + " is not found. Please update the Kotlin runtime to the latest version", e7)));
        }
    }

    public static void l(String str, String str2) throws ClassNotFoundException {
        String strReplace = str.replace('/', org.apache.commons.lang3.k.f151057a);
        try {
            Class.forName(strReplace);
        } catch (ClassNotFoundException e7) {
            throw ((ClassNotFoundException) y(new ClassNotFoundException("Class " + strReplace + " is not found: this code requires the Kotlin runtime of version at least " + str2, e7)));
        }
    }

    public static void m(Object obj) {
        if (obj == null) {
            H();
        }
    }

    public static void n(Object obj, String str) {
        if (obj == null) {
            I(str);
        }
    }

    public static void o(Object obj, String str) {
        if (obj == null) {
            L(str);
        }
    }

    public static void p(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) y(new IllegalStateException(str)));
        }
    }

    public static void q(Object obj, String str, String str2) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) y(new IllegalStateException("Method specified as non-null returned null: " + str + "." + str2)));
    }

    public static int r(int i7, int i8) {
        if (i7 < i8) {
            return -1;
        }
        return i7 == i8 ? 0 : 1;
    }

    public static int s(long j7, long j8) {
        if (j7 < j8) {
            return -1;
        }
        return j7 == j8 ? 0 : 1;
    }

    private static String t(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i7 = 0;
        while (!stackTrace[i7].getClassName().equals(name)) {
            i7++;
        }
        while (stackTrace[i7].getClassName().equals(name)) {
            i7++;
        }
        StackTraceElement stackTraceElement = stackTrace[i7];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    public static void u() {
        N();
    }

    public static void v(String str) {
        O(str);
    }

    public static void w(int i7, String str) {
        N();
    }

    public static void x(int i7, String str, String str2) {
        O(str2);
    }

    private static <T extends Throwable> T y(T t7) {
        return (T) z(t7, Intrinsics.class.getName());
    }

    static <T extends Throwable> T z(T t7, String str) {
        StackTraceElement[] stackTrace = t7.getStackTrace();
        int length = stackTrace.length;
        int i7 = -1;
        for (int i8 = 0; i8 < length; i8++) {
            if (str.equals(stackTrace[i8].getClassName())) {
                i7 = i8;
            }
        }
        t7.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i7 + 1, length));
        return t7;
    }
}
