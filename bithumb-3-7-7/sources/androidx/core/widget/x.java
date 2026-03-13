package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import androidx.annotation.P;

/* JADX INFO: loaded from: classes.dex */
public interface x {
    @P
    ColorStateList getSupportCompoundDrawablesTintList();

    @P
    PorterDuff.Mode getSupportCompoundDrawablesTintMode();

    void setSupportCompoundDrawablesTintList(@P ColorStateList colorStateList);

    void setSupportCompoundDrawablesTintMode(@P PorterDuff.Mode mode);
}
