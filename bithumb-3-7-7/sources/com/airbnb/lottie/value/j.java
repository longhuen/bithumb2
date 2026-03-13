package com.airbnb.lottie.value;

import androidx.annotation.P;
import androidx.annotation.b0;

/* JADX INFO: loaded from: classes.dex */
public class j<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<T> f36402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    private com.airbnb.lottie.animation.keyframe.a<?, ?> f36403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @P
    protected T f36404c;

    public j() {
        this.f36402a = new b<>();
        this.f36404c = null;
    }

    @P
    public T a(b<T> bVar) {
        return this.f36404c;
    }

    @P
    @b0({b0.a.LIBRARY})
    public final T b(float f7, float f8, T t7, T t8, float f9, float f10, float f11) {
        return a(this.f36402a.h(f7, f8, t7, t8, f9, f10, f11));
    }

    @b0({b0.a.LIBRARY})
    public final void c(@P com.airbnb.lottie.animation.keyframe.a<?, ?> aVar) {
        this.f36403b = aVar;
    }

    public final void d(@P T t7) {
        this.f36404c = t7;
        com.airbnb.lottie.animation.keyframe.a<?, ?> aVar = this.f36403b;
        if (aVar != null) {
            aVar.k();
        }
    }

    public j(@P T t7) {
        this.f36402a = new b<>();
        this.f36404c = t7;
    }
}
