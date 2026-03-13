package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Process;
import android.os.UserHandle;
import androidx.annotation.W;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class J {

    @W(16)
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Object f18569a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f18570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static boolean f18571c;

        private a() {
        }

        @SuppressLint({"PrivateApi"})
        static boolean a(int i7) {
            try {
                synchronized (f18569a) {
                    try {
                        if (!f18571c) {
                            f18571c = true;
                            f18570b = Class.forName("android.os.UserId").getDeclaredMethod("isApp", Integer.TYPE);
                        }
                    } finally {
                    }
                }
                Method method = f18570b;
                if (method != null) {
                    Boolean bool = (Boolean) method.invoke(null, Integer.valueOf(i7));
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    throw new NullPointerException();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return true;
        }
    }

    @W(17)
    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Object f18572a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f18573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static boolean f18574c;

        private b() {
        }

        @SuppressLint({"DiscouragedPrivateApi"})
        static boolean a(int i7) {
            try {
                synchronized (f18572a) {
                    try {
                        if (!f18574c) {
                            f18574c = true;
                            f18573b = UserHandle.class.getDeclaredMethod("isApp", Integer.TYPE);
                        }
                    } finally {
                    }
                }
                Method method = f18573b;
                if (method != null) {
                    Boolean bool = (Boolean) method.invoke(null, Integer.valueOf(i7));
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    throw new NullPointerException();
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            return true;
        }
    }

    @W(24)
    static class c {
        private c() {
        }

        static boolean a(int i7) {
            return Process.isApplicationUid(i7);
        }
    }

    private J() {
    }

    public static boolean a(int i7) {
        return Build.VERSION.SDK_INT >= 24 ? c.a(i7) : b.a(i7);
    }
}
