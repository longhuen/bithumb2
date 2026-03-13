package com.nineoldandroids.view;

import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import com.nineoldandroids.animation.a;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final WeakHashMap<View, b> f118241a = new WeakHashMap<>(0);

    public static b c(View view) {
        WeakHashMap<View, b> weakHashMap = f118241a;
        b dVar = weakHashMap.get(view);
        if (dVar == null) {
            int iIntValue = Integer.valueOf(Build.VERSION.SDK).intValue();
            dVar = iIntValue >= 14 ? new d(view) : iIntValue >= 11 ? new c(view) : new e(view);
            weakHashMap.put(view, dVar);
        }
        return dVar;
    }

    public abstract b A(float f7);

    public abstract b B(float f7);

    public abstract b C(float f7);

    public abstract b a(float f7);

    public abstract b b(float f7);

    public abstract void d();

    public abstract long e();

    public abstract long f();

    public abstract b g(float f7);

    public abstract b h(float f7);

    public abstract b i(float f7);

    public abstract b j(float f7);

    public abstract b k(float f7);

    public abstract b l(float f7);

    public abstract b m(float f7);

    public abstract b n(float f7);

    public abstract b o(float f7);

    public abstract b p(float f7);

    public abstract b q(long j7);

    public abstract b r(Interpolator interpolator);

    public abstract b s(a.InterfaceC0971a interfaceC0971a);

    public abstract b t(long j7);

    public abstract void u();

    public abstract b v(float f7);

    public abstract b w(float f7);

    public abstract b x(float f7);

    public abstract b y(float f7);

    public abstract b z(float f7);
}
