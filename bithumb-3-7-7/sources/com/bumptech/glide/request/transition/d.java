package com.bumptech.glide.request.transition;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: loaded from: classes.dex */
public class d implements f<Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f92742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f92743b;

    public d(int i7, boolean z7) {
        this.f92742a = i7;
        this.f92743b = z7;
    }

    @Override // com.bumptech.glide.request.transition.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public boolean a(Drawable drawable, f.a aVar) {
        Drawable drawableD = aVar.d();
        if (drawableD == null) {
            drawableD = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawableD, drawable});
        transitionDrawable.setCrossFadeEnabled(this.f92743b);
        transitionDrawable.startTransition(this.f92742a);
        aVar.c(transitionDrawable);
        return true;
    }
}
