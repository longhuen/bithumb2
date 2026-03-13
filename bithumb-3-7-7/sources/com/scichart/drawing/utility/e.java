package com.scichart.drawing.utility;

import android.graphics.PointF;
import android.graphics.RectF;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.scichart.core.common.Size;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    public static boolean a(PointF pointF, PointF pointF2, PointF pointF3) {
        float f7 = pointF.x;
        float f8 = pointF2.y;
        float f9 = pointF3.y;
        float f10 = pointF2.x;
        float f11 = pointF.y;
        return Float.compare(((f7 * (f8 - f9)) + (f10 * (f9 - f11))) + (pointF3.x * (f11 - f8)), 0.0f) == 0;
    }

    public static void b(PointF pointF, int i7, int i8) {
        float f7 = pointF.x;
        float f8 = i7;
        if (f7 > f8) {
            f7 = f8;
        }
        pointF.x = f7;
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        pointF.x = f7;
        float f9 = pointF.y;
        float f10 = i8;
        if (f9 > f10) {
            f9 = f10;
        }
        pointF.y = f9;
        pointF.y = f9 >= 0.0f ? f9 : 0.0f;
    }

    private static float c(float f7, float f8, float f9, float f10, float f11, float f12) {
        return ((f9 - f7) * (f12 - f8)) - ((f10 - f8) * (f11 - f7));
    }

    private static float d(PointF pointF, PointF pointF2, PointF pointF3) {
        float f7 = pointF2.x;
        float f8 = pointF.x;
        float f9 = pointF3.y;
        float f10 = pointF.y;
        return ((f7 - f8) * (f9 - f10)) - ((pointF2.y - f10) * (pointF3.x - f8));
    }

    public static float e(float f7, float f8, float f9, float f10) {
        float f11 = f7 - f9;
        float f12 = f8 - f10;
        return (float) Math.sqrt((f11 * f11) + (f12 * f12));
    }

    public static float f(PointF pointF, PointF pointF2) {
        return e(pointF.x, pointF.y, pointF2.x, pointF2.y);
    }

    public static float g(float f7, float f8, float f9, float f10, float f11, float f12) {
        return Math.abs(c(f9, f10, f11, f12, f7, f8) / e(f9, f10, f11, f12));
    }

    public static float h(PointF pointF, PointF pointF2, PointF pointF3) {
        return Math.abs(d(pointF2, pointF3, pointF) / f(pointF2, pointF3));
    }

    public static float i(float f7, float f8, float f9, float f10, float f11, float f12) {
        return k(f9, f10, f11, f12, f7, f8) > 0.0f ? e(f11, f12, f7, f8) : k(f11, f12, f9, f10, f7, f8) > 0.0f ? e(f9, f10, f7, f8) : g(f7, f8, f9, f10, f11, f12);
    }

    public static float j(PointF pointF, PointF pointF2, PointF pointF3) {
        return l(pointF2, pointF3, pointF) > 0.0f ? f(pointF3, pointF) : l(pointF3, pointF2, pointF) > 0.0f ? f(pointF2, pointF) : Math.abs(d(pointF2, pointF3, pointF) / f(pointF2, pointF3));
    }

    private static float k(float f7, float f8, float f9, float f10, float f11, float f12) {
        return ((f9 - f7) * (f11 - f9)) + ((f10 - f8) * (f12 - f10));
    }

    private static float l(PointF pointF, PointF pointF2, PointF pointF3) {
        float f7 = pointF2.x;
        float f8 = (f7 - pointF.x) * (pointF3.x - f7);
        float f9 = pointF2.y;
        return f8 + ((f9 - pointF.y) * (pointF3.y - f9));
    }

    public static boolean m(float f7, float f8, float f9, float f10, float f11, float f12) {
        return f7 >= f9 && f7 <= f11 && f8 >= f10 && f8 <= f12;
    }

    public static boolean n(float f7, float f8, RectF rectF) {
        return m(f7, f8, rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static boolean o(float f7, float f8, Size size) {
        return f7 >= 0.0f && f7 <= ((float) size.f125457a) && f8 >= 0.0f && f8 <= ((float) size.f125458b);
    }

    public static boolean p(PointF pointF, Size size) {
        return o(pointF.x, pointF.y, size);
    }

    private static boolean q(PointF pointF, PointF pointF2) {
        return Math.abs(pointF.x - pointF2.x) < Float.MIN_NORMAL && Math.abs(pointF.y - pointF2.y) < Float.MIN_NORMAL;
    }

    public static boolean r(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        boolean zEquals = pointF2.equals(pointF3);
        boolean zEquals2 = pointF3.equals(pointF4);
        if (zEquals && zEquals2) {
            return pointF.equals(pointF2);
        }
        if (zEquals || zEquals2) {
            return j(pointF, pointF2, pointF4) < Float.MIN_NORMAL;
        }
        if (pointF2.equals(pointF4)) {
            return j(pointF, pointF2, pointF3) < Float.MIN_NORMAL;
        }
        boolean z7 = d(pointF, pointF2, pointF3) < Float.MIN_NORMAL;
        boolean z8 = d(pointF, pointF3, pointF4) < Float.MIN_NORMAL;
        return z7 == z8 && z8 == ((d(pointF, pointF4, pointF2) > Float.MIN_NORMAL ? 1 : (d(pointF, pointF4, pointF2) == Float.MIN_NORMAL ? 0 : -1)) < 0);
    }

    public static boolean s(PointF pointF, PointF pointF2, PointF pointF3) {
        return d(pointF2, pointF3, pointF) > 0.0f;
    }

    public static boolean t(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        return u(pointF, pointF2, pointF3, pointF4, pointF5, true);
    }

    private static boolean u(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5, boolean z7) {
        float f7;
        float f8;
        boolean zQ = q(pointF2, pointF3);
        boolean zQ2 = q(pointF4, pointF5);
        if (zQ && zQ2) {
            boolean z8 = Float.compare(f(pointF2, pointF4), 0.0f) == 0;
            if (z8) {
                pointF.set(pointF2);
            }
            return z8;
        }
        if (zQ) {
            boolean z9 = Float.compare(j(pointF2, pointF4, pointF5), 0.0f) == 0;
            if (z9) {
                pointF.set(pointF2);
            }
            return z9;
        }
        if (zQ2) {
            boolean z10 = Float.compare(j(pointF4, pointF2, pointF3), 0.0f) == 0;
            if (z10) {
                pointF.set(pointF4);
            }
            return z10;
        }
        float f9 = pointF5.y;
        float f10 = pointF4.y;
        float f11 = pointF3.x;
        float f12 = pointF2.x;
        float f13 = pointF5.x;
        float f14 = pointF4.x;
        float f15 = pointF3.y;
        float f16 = pointF2.y;
        float f17 = ((f9 - f10) * (f11 - f12)) - ((f13 - f14) * (f15 - f16));
        float f18 = ((f13 - f14) * (f16 - f10)) - ((f9 - f10) * (f12 - f14));
        float f19 = ((f11 - f12) * (f16 - f10)) - ((f15 - f16) * (f12 - f14));
        if (f18 != 0.0f && f19 != 0.0f) {
            if (f17 == 0.0f) {
                return false;
            }
            float f20 = f18 / f17;
            float f21 = f19 / f17;
            if (!z7) {
                double d7 = f20;
                if (d7 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d7 > 1.0d) {
                    return false;
                }
                double d8 = f21;
                if (d8 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || d8 > 1.0d) {
                    return false;
                }
            }
            pointF.set(f12 + ((f11 - f12) * f20), f16 + (f20 * (f15 - f16)));
            return true;
        }
        float f22 = f11 - f12;
        float f23 = f15 - f16;
        if (Math.abs(f22) > Math.abs(f23)) {
            float f24 = pointF4.x;
            float f25 = pointF2.x;
            f7 = (f24 - f25) / f22;
            f8 = (pointF5.x - f25) / f22;
        } else {
            float f26 = pointF4.x;
            float f27 = pointF2.x;
            f7 = (f26 - f27) / f23;
            f8 = (pointF5.x - f27) / f23;
        }
        float fMin = Math.min(f7, f8);
        float fMax = Math.max(f7, f8);
        float fMax2 = Math.max(0.0f, fMin);
        if (fMax2 > Math.min(1.0f, fMax)) {
            return false;
        }
        float f28 = 1.0f - fMax2;
        pointF.set((pointF3.x * fMax2) + (pointF2.x * f28), (pointF3.y * fMax2) + (pointF2.y * f28));
        return true;
    }

    public static boolean v(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4, PointF pointF5) {
        return u(pointF, pointF2, pointF3, pointF4, pointF5, false);
    }
}
