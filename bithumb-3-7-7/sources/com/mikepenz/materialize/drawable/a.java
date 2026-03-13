package com.mikepenz.materialize.drawable;

import android.R;
import android.annotation.SuppressLint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"InlinedApi"})
public class a extends StateListDrawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f116360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f116361b;

    public a(Drawable drawable, int i7, int i8) {
        Drawable drawableMutate = drawable.mutate();
        addState(new int[]{R.attr.state_selected}, drawableMutate);
        addState(new int[0], drawableMutate);
        this.f116360a = i7;
        this.f116361b = i8;
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.StateListDrawable, android.graphics.drawable.DrawableContainer, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean z7 = false;
        for (int i7 : iArr) {
            if (i7 == 16842913) {
                z7 = true;
            }
        }
        if (z7) {
            super.setColorFilter(this.f116361b, PorterDuff.Mode.SRC_IN);
        } else {
            super.setColorFilter(this.f116360a, PorterDuff.Mode.SRC_IN);
        }
        return super.onStateChange(iArr);
    }

    public a(Drawable drawable, Drawable drawable2, int i7, int i8) {
        Drawable drawableMutate = drawable.mutate();
        addState(new int[]{R.attr.state_selected}, drawable2.mutate());
        addState(new int[0], drawableMutate);
        this.f116360a = i7;
        this.f116361b = i8;
    }
}
