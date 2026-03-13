package r;

import com.xshield.dc;

/* JADX INFO: renamed from: r.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C7837a {
    private C7837a() {
    }

    public static int a(int i7, int i8) {
        int i9 = i7 + i8;
        if ((i7 >= 0) == (i8 >= 0)) {
            if ((i7 >= 0) != (i9 >= 0)) {
                throw new ArithmeticException("integer overflow");
            }
        }
        return i9;
    }

    public static long b(long j7, long j8) {
        long j9 = j7 + j8;
        if ((j7 >= 0) == (j8 >= 0)) {
            if ((j7 >= 0) != (j9 >= 0)) {
                throw new ArithmeticException("integer overflow");
            }
        }
        return j9;
    }

    public static double c(double d7, double d8, double d9) {
        return d7 < d8 ? d8 : d7 > d9 ? d9 : d7;
    }

    public static float d(float f7, float f8, float f9) {
        return f7 < f8 ? f8 : f7 > f9 ? f9 : f7;
    }

    public static int e(int i7, int i8, int i9) {
        return i7 < i8 ? i8 : i7 > i9 ? i9 : i7;
    }

    public static long f(long j7, long j8, long j9) {
        return j7 < j8 ? j8 : j7 > j9 ? j9 : j7;
    }

    public static int g(int i7) {
        if (i7 != Integer.MIN_VALUE) {
            return i7 - 1;
        }
        throw new ArithmeticException(dc.m985(-83900972));
    }

    public static long h(long j7) {
        if (j7 != Long.MIN_VALUE) {
            return j7 - 1;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static int i(int i7) {
        if (i7 != Integer.MAX_VALUE) {
            return i7 + 1;
        }
        throw new ArithmeticException(dc.m985(-83900972));
    }

    public static long j(long j7) {
        if (j7 != Long.MAX_VALUE) {
            return j7 + 1;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static int k(int i7, int i8) {
        int i9 = i7 * i8;
        if (i7 == 0 || i8 == 0 || (i9 / i7 == i8 && i9 / i8 == i7)) {
            return i9;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static long l(long j7, long j8) {
        long j9 = j7 * j8;
        if (j7 == 0 || j8 == 0 || (j9 / j7 == j8 && j9 / j8 == j7)) {
            return j9;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static int m(int i7) {
        if (i7 != Integer.MIN_VALUE) {
            return -i7;
        }
        throw new ArithmeticException(dc.m985(-83900972));
    }

    public static long n(long j7) {
        if (j7 != Long.MIN_VALUE) {
            return -j7;
        }
        throw new ArithmeticException("integer overflow");
    }

    public static int o(int i7, int i8) {
        int i9 = i7 - i8;
        if ((i7 < 0) != (i8 < 0)) {
            if ((i7 < 0) != (i9 < 0)) {
                throw new ArithmeticException("integer overflow");
            }
        }
        return i9;
    }

    public static long p(long j7, long j8) {
        long j9 = j7 - j8;
        if ((j7 < 0) != (j8 < 0)) {
            if ((j7 < 0) != (j9 < 0)) {
                throw new ArithmeticException("integer overflow");
            }
        }
        return j9;
    }

    public static int q(long j7) {
        if (j7 > 2147483647L || j7 < -2147483648L) {
            throw new ArithmeticException("integer overflow");
        }
        return (int) j7;
    }
}
