package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public interface p<R> extends com.bumptech.glide.manager.i {

    /* JADX INFO: renamed from: Q3, reason: collision with root package name */
    public static final int f92716Q3 = Integer.MIN_VALUE;

    @P
    com.bumptech.glide.request.d h0();

    void i0(@NonNull o oVar);

    void j0(@P Drawable drawable);

    void k0(@P Drawable drawable);

    void l0(@NonNull R r7, @P com.bumptech.glide.request.transition.f<? super R> fVar);

    void m0(@P com.bumptech.glide.request.d dVar);

    void n0(@P Drawable drawable);

    void o0(@NonNull o oVar);
}
