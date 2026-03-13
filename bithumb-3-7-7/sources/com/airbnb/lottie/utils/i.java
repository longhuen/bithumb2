package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.InterfaceC1523x;
import com.airbnb.lottie.model.content.n;
import com.bithumb.bithumbchart.common.C2237a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PointF f36363a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static double b(double d7, double d8, double d9) {
        return Math.max(d8, Math.min(d9, d7));
    }

    public static float c(float f7, float f8, float f9) {
        return Math.max(f8, Math.min(f9, f7));
    }

    public static int d(int i7, int i8, int i9) {
        return Math.max(i8, Math.min(i9, i7));
    }

    public static boolean e(float f7, float f8, float f9) {
        return f7 >= f8 && f7 <= f9;
    }

    private static int f(int i7, int i8) {
        int i9 = i7 / i8;
        return (((i7 ^ i8) >= 0) || i7 % i8 == 0) ? i9 : i9 - 1;
    }

    static int g(float f7, float f8) {
        return h((int) f7, (int) f8);
    }

    private static int h(int i7, int i8) {
        return i7 - (i8 * f(i7, i8));
    }

    public static void i(n nVar, Path path) {
        path.reset();
        PointF pointFB = nVar.b();
        path.moveTo(pointFB.x, pointFB.y);
        f36363a.set(pointFB.x, pointFB.y);
        for (int i7 = 0; i7 < nVar.a().size(); i7++) {
            com.airbnb.lottie.model.a aVar = nVar.a().get(i7);
            PointF pointFA = aVar.a();
            PointF pointFB2 = aVar.b();
            PointF pointFC = aVar.c();
            PointF pointF = f36363a;
            if (pointFA.equals(pointF) && pointFB2.equals(pointFC)) {
                path.lineTo(pointFC.x, pointFC.y);
            } else {
                path.cubicTo(pointFA.x, pointFA.y, pointFB2.x, pointFB2.y, pointFC.x, pointFC.y);
            }
            pointF.set(pointFC.x, pointFC.y);
        }
        if (nVar.d()) {
            path.close();
        }
    }

    public static double j(double d7, double d8, @InterfaceC1523x(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = C2237a.f41707b) double d9) {
        return d7 + (d9 * (d8 - d7));
    }

    public static float k(float f7, float f8, @InterfaceC1523x(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = C2237a.f41707b) float f9) {
        return f7 + (f9 * (f8 - f7));
    }

    public static int l(int i7, int i8, @InterfaceC1523x(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = C2237a.f41707b) float f7) {
        return (int) (i7 + (f7 * (i8 - i7)));
    }

    public static void m(com.airbnb.lottie.model.e eVar, int i7, List<com.airbnb.lottie.model.e> list, com.airbnb.lottie.model.e eVar2, com.airbnb.lottie.animation.content.k kVar) {
        if (eVar.c(kVar.getName(), i7)) {
            list.add(eVar2.a(kVar.getName()).j(kVar));
        }
    }
}
