package androidx.transition;

import android.animation.LayoutTransition;
import android.annotation.SuppressLint;
import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.transition.D;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import x1.C8281a;

/* JADX INFO: loaded from: classes.dex */
class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f29266a = "ViewGroupUtilsApi14";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f29267b = 4;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static LayoutTransition f29268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Field f29269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f29270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f29271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f29272g;

    class a extends LayoutTransition {
        a() {
        }

        @Override // android.animation.LayoutTransition
        public boolean isChangingLayout() {
            return true;
        }
    }

    private b0() {
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    private static void a(LayoutTransition layoutTransition) {
        if (!f29272g) {
            try {
                Method declaredMethod = LayoutTransition.class.getDeclaredMethod(C8281a.f160901h, null);
                f29271f = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
                Log.i(f29266a, "Failed to access cancel method by reflection");
            }
            f29272g = true;
        }
        Method method = f29271f;
        if (method != null) {
            try {
                method.invoke(layoutTransition, null);
            } catch (IllegalAccessException unused2) {
                Log.i(f29266a, "Failed to access cancel method by reflection");
            } catch (InvocationTargetException unused3) {
                Log.i(f29266a, "Failed to invoke cancel method by reflection");
            }
        }
    }

    static void b(@NonNull ViewGroup viewGroup, boolean z7) {
        boolean z8;
        boolean z9 = false;
        if (f29268c == null) {
            a aVar = new a();
            f29268c = aVar;
            aVar.setAnimator(2, null);
            f29268c.setAnimator(0, null);
            f29268c.setAnimator(1, null);
            f29268c.setAnimator(3, null);
            f29268c.setAnimator(4, null);
        }
        if (z7) {
            LayoutTransition layoutTransition = viewGroup.getLayoutTransition();
            if (layoutTransition != null) {
                if (layoutTransition.isRunning()) {
                    a(layoutTransition);
                }
                if (layoutTransition != f29268c) {
                    viewGroup.setTag(D.g.f28167S1, layoutTransition);
                }
            }
            viewGroup.setLayoutTransition(f29268c);
            return;
        }
        viewGroup.setLayoutTransition(null);
        if (!f29270e) {
            try {
                Field declaredField = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
                f29269d = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                Log.i(f29266a, "Failed to access mLayoutSuppressed field by reflection");
            }
            f29270e = true;
        }
        Field field = f29269d;
        if (field != null) {
            try {
                z8 = field.getBoolean(viewGroup);
                if (z8) {
                    try {
                        f29269d.setBoolean(viewGroup, false);
                    } catch (IllegalAccessException unused2) {
                        z9 = z8;
                        Log.i(f29266a, "Failed to get mLayoutSuppressed field by reflection");
                        z8 = z9;
                    }
                }
            } catch (IllegalAccessException unused3) {
            }
            if (z8) {
                viewGroup.requestLayout();
            }
        }
        int i7 = D.g.f28167S1;
        LayoutTransition layoutTransition2 = (LayoutTransition) viewGroup.getTag(i7);
        if (layoutTransition2 != null) {
            viewGroup.setTag(i7, null);
            viewGroup.setLayoutTransition(layoutTransition2);
        }
    }
}
