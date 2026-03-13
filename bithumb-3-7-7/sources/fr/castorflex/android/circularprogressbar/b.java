package fr.castorflex.android.circularprogressbar;

import android.animation.ValueAnimator;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
class b {
    private b() {
    }

    static void a(int i7) {
        if (i7 < 0 || i7 > 360) {
            throw new IllegalArgumentException(String.format("Illegal angle %d: must be >=0 and <= 360", Integer.valueOf(i7)));
        }
    }

    static void b(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            throw new IllegalArgumentException(dc.m996(-59925278));
        }
    }

    static void c(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(String.format(dc.m990(1115378729), str));
        }
    }

    static void d(int i7, String str) {
        if (i7 <= 0) {
            throw new IllegalArgumentException(String.format(dc.m985(-86211900), str));
        }
    }

    static void e(float f7, String str) {
        if (f7 < 0.0f) {
            throw new IllegalArgumentException(String.format("%s %d must be positive", str, Float.valueOf(f7)));
        }
    }

    static void f(float f7) {
        if (f7 <= 0.0f) {
            throw new IllegalArgumentException(dc.m997(-719028059));
        }
    }

    static float g(ValueAnimator valueAnimator) {
        return valueAnimator.getInterpolator().getInterpolation(Math.min(valueAnimator.getDuration() > 0 ? valueAnimator.getCurrentPlayTime() / valueAnimator.getDuration() : 0.0f, 1.0f));
    }
}
