package com.airbnb.lottie.value;

import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
abstract class f<T> extends j<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final T f36398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final T f36399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Interpolator f36400f;

    f(T t7, T t8) {
        this(t7, t8, new LinearInterpolator());
    }

    @Override // com.airbnb.lottie.value.j
    public T a(b<T> bVar) {
        return e(this.f36398d, this.f36399e, this.f36400f.getInterpolation(bVar.e()));
    }

    abstract T e(T t7, T t8, float f7);

    f(T t7, T t8, Interpolator interpolator) {
        this.f36398d = t7;
        this.f36399e = t8;
        this.f36400f = interpolator;
    }
}
