package k3;

import android.os.Build;
import android.util.Log;
import com.xshield.dc;

/* JADX INFO: renamed from: k3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C7275a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f138216a = "TRuntime.";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f138217b = 23;

    private C7275a() {
    }

    private static String a(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    public static void b(String str, String str2) {
        String strG = g(str);
        if (Log.isLoggable(strG, 3)) {
            Log.d(strG, str2);
        }
    }

    public static void c(String str, String str2, Object obj) {
        String strG = g(str);
        if (Log.isLoggable(strG, 3)) {
            Log.d(strG, String.format(str2, obj));
        }
    }

    public static void d(String str, String str2, Object obj, Object obj2) {
        String strG = g(str);
        if (Log.isLoggable(strG, 3)) {
            Log.d(strG, String.format(str2, obj, obj2));
        }
    }

    public static void e(String str, String str2, Object... objArr) {
        String strG = g(str);
        if (Log.isLoggable(strG, 3)) {
            Log.d(strG, String.format(str2, objArr));
        }
    }

    public static void f(String str, String str2, Throwable th) {
        String strG = g(str);
        if (Log.isLoggable(strG, 6)) {
            Log.e(strG, str2, th);
        }
    }

    private static String g(String str) {
        int i7 = Build.VERSION.SDK_INT;
        String strM990 = dc.m990(1112033369);
        if (i7 < 26) {
            return a(strM990, str);
        }
        return strM990 + str;
    }

    public static void h(String str, String str2, Object obj) {
        String strG = g(str);
        if (Log.isLoggable(strG, 4)) {
            Log.i(strG, String.format(str2, obj));
        }
    }

    public static void i(String str, String str2, Object obj) {
        String strG = g(str);
        if (Log.isLoggable(strG, 5)) {
            Log.w(strG, String.format(str2, obj));
        }
    }
}
