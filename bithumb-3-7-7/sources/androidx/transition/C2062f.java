package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: androidx.transition.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C2062f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f29281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f29282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f29283c;

    private C2062f() {
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    static void a(@NonNull Canvas canvas, boolean z7) {
        Method method;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            if (z7) {
                canvas.enableZ();
                return;
            } else {
                canvas.disableZ();
                return;
            }
        }
        if (i7 == 28) {
            throw new IllegalStateException("This method doesn't work on Pie!");
        }
        if (!f29283c) {
            try {
                Method declaredMethod = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                f29281a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                f29282b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f29283c = true;
        }
        if (z7) {
            try {
                Method method2 = f29281a;
                if (method2 != null) {
                    method2.invoke(canvas, null);
                }
            } catch (IllegalAccessException unused2) {
                return;
            } catch (InvocationTargetException e7) {
                throw new RuntimeException(e7.getCause());
            }
        }
        if (z7 || (method = f29282b) == null) {
            return;
        }
        method.invoke(canvas, null);
    }
}
