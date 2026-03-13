package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: loaded from: classes.dex */
public class k<R> implements f<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f92753a;

    interface a {
        Animation a(Context context);
    }

    k(a aVar) {
        this.f92753a = aVar;
    }

    @Override // com.bumptech.glide.request.transition.f
    public boolean a(R r7, f.a aVar) {
        View view = aVar.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.f92753a.a(view.getContext()));
        return false;
    }
}
