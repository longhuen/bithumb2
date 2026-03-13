package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public interface w {
    @P
    ColorStateList getSupportButtonTintList();

    @P
    PorterDuff.Mode getSupportButtonTintMode();

    void setSupportButtonTintList(@P ColorStateList colorStateList);

    void setSupportButtonTintMode(@P PorterDuff.Mode mode);
}
