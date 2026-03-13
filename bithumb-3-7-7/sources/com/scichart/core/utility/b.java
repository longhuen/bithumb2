package com.scichart.core.utility;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.math.BigDecimal;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public static boolean a(double d7) {
        return k(d7);
    }

    public static boolean b(double d7) {
        return k(d7) && d7 >= -128.0d && d7 <= 127.0d;
    }

    public static boolean c(double d7) {
        return f(d7) && d7 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    public static boolean d(double d7) {
        return k(d7) && d7 >= -3.4028234663852886E38d && d7 <= 3.4028234663852886E38d;
    }

    public static boolean e(double d7) {
        return k(d7) && d7 >= -2.147483648E9d && d7 <= 2.147483647E9d;
    }

    public static boolean f(double d7) {
        return k(d7) && d7 > -9.223372036854776E18d && d7 < 9.223372036854776E18d;
    }

    public static boolean g(double d7) {
        return k(d7) && d7 >= -32768.0d && d7 <= 32767.0d;
    }

    public static <T extends Comparable<T>> int h(T t7, T t8) {
        return t7.compareTo(t8);
    }

    public static <T extends Comparable<T>> T i(double d7, Class<T> cls) {
        if (cls == null) {
            return null;
        }
        if (cls == Double.class) {
            return Double.valueOf(d7);
        }
        if (cls == Float.class) {
            if (d(d7)) {
                return Float.valueOf((float) d7);
            }
            return null;
        }
        if (cls == Long.class) {
            if (f(d7)) {
                return Long.valueOf((long) d7);
            }
            return null;
        }
        if (cls == Integer.class) {
            if (e(d7)) {
                return Integer.valueOf((int) d7);
            }
            return null;
        }
        if (cls == Short.class) {
            if (g(d7)) {
                return Short.valueOf((short) d7);
            }
            return null;
        }
        if (cls == Byte.class) {
            if (b(d7)) {
                return Byte.valueOf((byte) d7);
            }
            return null;
        }
        if (cls == BigDecimal.class) {
            if (a(d7)) {
                return BigDecimal.valueOf(d7);
            }
            return null;
        }
        if (cls == Date.class && c(d7)) {
            return new Date((long) d7);
        }
        return null;
    }

    public static boolean j(byte b7) {
        return (b7 == 127 || b7 == -128) ? false : true;
    }

    public static boolean k(double d7) {
        return (d7 == Double.MAX_VALUE || d7 == -1.7976931348623157E308d || Double.isInfinite(d7) || Double.isNaN(d7)) ? false : true;
    }

    public static boolean l(float f7) {
        return (f7 == Float.MAX_VALUE || f7 == -3.4028235E38f || Float.isInfinite(f7) || Float.isNaN(f7)) ? false : true;
    }

    public static boolean m(int i7) {
        return (i7 == Integer.MAX_VALUE || i7 == Integer.MIN_VALUE) ? false : true;
    }

    public static boolean n(long j7) {
        return (j7 == Long.MAX_VALUE || j7 == Long.MIN_VALUE) ? false : true;
    }

    public static boolean o(Comparable comparable) {
        return comparable != null && r(comparable);
    }

    public static boolean p(Date date) {
        long time = date.getTime();
        return (time == 0 || time == d.f125552i) ? false : true;
    }

    public static boolean q(short s7) {
        return (s7 == Short.MAX_VALUE || s7 == Short.MIN_VALUE) ? false : true;
    }

    private static boolean r(Comparable comparable) {
        if (comparable instanceof Double) {
            return k(((Double) comparable).doubleValue());
        }
        if (comparable instanceof Float) {
            return l(((Float) comparable).floatValue());
        }
        if (comparable instanceof Long) {
            return n(((Long) comparable).longValue());
        }
        if (comparable instanceof Integer) {
            return m(((Integer) comparable).intValue());
        }
        if (comparable instanceof Short) {
            return q(((Short) comparable).shortValue());
        }
        if (comparable instanceof Byte) {
            return j(((Byte) comparable).byteValue());
        }
        if (comparable instanceof Date) {
            return p((Date) comparable);
        }
        if (comparable instanceof BigDecimal) {
            return true;
        }
        throw new UnsupportedOperationException(String.format("The %s is not a valid Comparable Type", comparable.toString()));
    }

    public static <T extends Comparable<T>> T s(T t7, T t8) {
        return t7.compareTo(t8) > 0 ? t7 : t8;
    }

    public static <T extends Comparable<T>> T t(T t7, T t8) {
        return t7.compareTo(t8) < 0 ? t7 : t8;
    }

    public static Date u(double d7) {
        return new Date(o.d((long) d7, 0L, d.f125552i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Date v(Comparable comparable) {
        return comparable instanceof Date ? (Date) comparable : comparable instanceof Number ? new Date(o.d(((Number) comparable).longValue(), 0L, d.f125552i)) : new Date();
    }

    public static double w(double d7) {
        return d7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static double x(Comparable comparable) {
        if (comparable instanceof Date) {
            return ((Date) comparable).getTime();
        }
        if (comparable instanceof Number) {
            return ((Number) comparable).doubleValue();
        }
        throw new IllegalArgumentException(String.format("The type %s could not be converted to double ", comparable.getClass().getName()));
    }
}
