package com.scichart.core.utility;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public class g {
    public static void a(double d7) {
        if (Double.isNaN(d7)) {
            throw new IllegalArgumentException("Value is Double.NaN");
        }
    }

    public static void b(double d7) {
        if (!f.c(d7)) {
            throw new UnsupportedOperationException(String.format("Value %s is not a real number", Double.toString(d7)));
        }
    }

    public static <T> T c(Object obj, Class<T> cls) {
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    public static <T> T d(Object obj, Class<T> cls) {
        return (T) e(obj, cls, dc.m998(2051975391));
    }

    public static <T> T e(Object obj, Class<T> cls, String str) {
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        throw new UnsupportedOperationException(String.format(str, cls.getSimpleName()));
    }

    public static <T> T f(Object obj, Class<T> cls) {
        if (obj != null) {
            return (T) d(obj, cls);
        }
        throw new UnsupportedOperationException(String.format("Expected non null instance of %s", cls.getSimpleName()));
    }

    public static void g(boolean z7, String str) {
        if (!z7) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
