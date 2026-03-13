package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import r3.InterfaceC7851a;

/* JADX INFO: renamed from: com.google.android.gms.common.internal.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
public final class C5853v {
    private C5853v() {
        throw new AssertionError("Uninstantiable");
    }

    static String A(String str, Object... objArr) {
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + 48);
        int i7 = 0;
        int i8 = 0;
        while (i7 < 3 && (iIndexOf = str.indexOf("%s", i8)) != -1) {
            sb.append(str.substring(i8, iIndexOf));
            sb.append(objArr[i7]);
            i8 = iIndexOf + 2;
            i7++;
        }
        sb.append(str.substring(i8));
        if (i7 < 3) {
            sb.append(" [");
            sb.append(objArr[i7]);
            for (int i9 = i7 + 1; i9 < 3; i9++) {
                sb.append(", ");
                sb.append(objArr[i9]);
            }
            sb.append("]");
        }
        return sb.toString();
    }

    @InterfaceC7851a
    public static void a(boolean z7) {
        if (!z7) {
            throw new IllegalArgumentException();
        }
    }

    @InterfaceC7851a
    public static void b(boolean z7, @NonNull Object obj) {
        if (!z7) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    @InterfaceC7851a
    public static void c(boolean z7, @NonNull String str, @NonNull Object... objArr) {
        if (!z7) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    @InterfaceC7851a
    public static double d(double d7, double d8, double d9, @NonNull String str) {
        if (d7 < d8) {
            throw new IllegalArgumentException(A("%s is out of range of [%f, %f] (too low)", str, Double.valueOf(d8), Double.valueOf(d9)));
        }
        if (d7 <= d9) {
            return d7;
        }
        throw new IllegalArgumentException(A("%s is out of range of [%f, %f] (too high)", str, Double.valueOf(d8), Double.valueOf(d9)));
    }

    @InterfaceC7851a
    public static float e(float f7, float f8, float f9, @NonNull String str) {
        if (f7 < f8) {
            throw new IllegalArgumentException(A("%s is out of range of [%f, %f] (too low)", str, Float.valueOf(f8), Float.valueOf(f9)));
        }
        if (f7 <= f9) {
            return f7;
        }
        throw new IllegalArgumentException(A("%s is out of range of [%f, %f] (too high)", str, Float.valueOf(f8), Float.valueOf(f9)));
    }

    @V3.a
    @InterfaceC7851a
    public static int f(int i7, int i8, int i9, @NonNull String str) {
        if (i7 < i8) {
            throw new IllegalArgumentException(A("%s is out of range of [%d, %d] (too low)", str, Integer.valueOf(i8), Integer.valueOf(i9)));
        }
        if (i7 <= i9) {
            return i7;
        }
        throw new IllegalArgumentException(A("%s is out of range of [%d, %d] (too high)", str, Integer.valueOf(i8), Integer.valueOf(i9)));
    }

    @InterfaceC7851a
    public static long g(long j7, long j8, long j9, @NonNull String str) {
        if (j7 < j8) {
            throw new IllegalArgumentException(A("%s is out of range of [%d, %d] (too low)", str, Long.valueOf(j8), Long.valueOf(j9)));
        }
        if (j7 <= j9) {
            return j7;
        }
        throw new IllegalArgumentException(A("%s is out of range of [%d, %d] (too high)", str, Long.valueOf(j8), Long.valueOf(j9)));
    }

    @InterfaceC7851a
    public static void h(@NonNull Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            throw new IllegalStateException("Must be called on " + handler.getLooper().getThread().getName() + " thread, but got " + name + ".");
        }
    }

    @InterfaceC7851a
    public static void i(@NonNull Handler handler, @NonNull String str) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException(str);
        }
    }

    @InterfaceC7851a
    public static void j() {
        k("Must be called on the main application thread");
    }

    @InterfaceC7851a
    public static void k(@NonNull String str) {
        if (!com.google.android.gms.common.util.F.a()) {
            throw new IllegalStateException(str);
        }
    }

    @NonNull
    @EnsuresNonNull({"#1"})
    @InterfaceC7851a
    @V3.a
    public static String l(@androidx.annotation.P String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        return str;
    }

    @NonNull
    @EnsuresNonNull({"#1"})
    @InterfaceC7851a
    @V3.a
    public static String m(@androidx.annotation.P String str, @NonNull Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return str;
    }

    @InterfaceC7851a
    public static void n() {
        o("Must not be called on GoogleApiHandler thread.");
    }

    @InterfaceC7851a
    public static void o(@NonNull String str) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            String name = looperMyLooper.getThread().getName();
            if (name == "GoogleApiHandler" || (name != null && name.equals("GoogleApiHandler"))) {
                throw new IllegalStateException(str);
            }
        }
    }

    @InterfaceC7851a
    public static void p() {
        q("Must not be called on the main application thread");
    }

    @InterfaceC7851a
    public static void q(@NonNull String str) {
        if (com.google.android.gms.common.util.F.a()) {
            throw new IllegalStateException(str);
        }
    }

    @NonNull
    @EnsuresNonNull({"#1"})
    @InterfaceC7851a
    @V3.a
    public static <T> T r(@androidx.annotation.P T t7) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException("null reference");
    }

    @NonNull
    @EnsuresNonNull({"#1"})
    @InterfaceC7851a
    @V3.a
    public static <T> T s(@NonNull T t7, @NonNull Object obj) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    @V3.a
    @InterfaceC7851a
    public static int t(int i7) {
        if (i7 != 0) {
            return i7;
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    @V3.a
    @InterfaceC7851a
    public static int u(int i7, @NonNull Object obj) {
        if (i7 != 0) {
            return i7;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @V3.a
    @InterfaceC7851a
    public static long v(long j7) {
        if (j7 != 0) {
            return j7;
        }
        throw new IllegalArgumentException("Given Long is zero");
    }

    @V3.a
    @InterfaceC7851a
    public static long w(long j7, @NonNull Object obj) {
        if (j7 != 0) {
            return j7;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @InterfaceC7851a
    public static void x(boolean z7) {
        if (!z7) {
            throw new IllegalStateException();
        }
    }

    @InterfaceC7851a
    public static void y(boolean z7, @NonNull Object obj) {
        if (!z7) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    @V3.h
    @InterfaceC7851a
    public static void z(boolean z7, @V3.i @NonNull String str, @NonNull Object... objArr) {
        if (!z7) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }
}
