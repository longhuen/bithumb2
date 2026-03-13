package com.bumptech.glide.request.transition;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public interface f<R> {

    public interface a {
        void c(Drawable drawable);

        @P
        Drawable d();

        View getView();
    }

    boolean a(R r7, a aVar);
}
