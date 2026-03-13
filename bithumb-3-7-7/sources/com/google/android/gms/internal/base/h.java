package com.google.android.gms.internal.base;

import android.graphics.drawable.Drawable;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes4.dex */
final class h extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f95425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f95426b;

    h(@P h hVar) {
        if (hVar != null) {
            this.f95425a = hVar.f95425a;
            this.f95426b = hVar.f95426b;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return this.f95425a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new i(this);
    }
}
