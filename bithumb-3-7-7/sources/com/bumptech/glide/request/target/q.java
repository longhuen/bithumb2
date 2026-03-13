package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public abstract class q<T> extends j<T> {
    public q(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.request.target.j
    protected void o(@P T t7) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.f92720b).getLayoutParams();
        Drawable drawableQ = q(t7);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableQ = new i(drawableQ, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.f92720b).setImageDrawable(drawableQ);
    }

    protected abstract Drawable q(T t7);

    @Deprecated
    public q(ImageView imageView, boolean z7) {
        super(imageView, z7);
    }
}
