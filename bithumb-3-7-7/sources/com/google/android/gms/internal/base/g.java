package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes4.dex */
final class g extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f95423a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f95424b = new f(null);

    private g() {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return f95424b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@P ColorFilter colorFilter) {
    }
}
