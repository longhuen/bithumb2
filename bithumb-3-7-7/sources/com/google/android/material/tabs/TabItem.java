package com.google.android.material.tabs;

import A3.a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.u1;

/* JADX INFO: loaded from: classes4.dex */
public class TabItem extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f99467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f99468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f99469c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        u1 u1VarF = u1.F(context, attributeSet, a.o.Ar);
        this.f99467a = u1VarF.x(a.o.Dr);
        this.f99468b = u1VarF.h(a.o.Br);
        this.f99469c = u1VarF.u(a.o.Cr, 0);
        u1VarF.I();
    }
}
