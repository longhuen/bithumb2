package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;

/* JADX INFO: renamed from: androidx.core.view.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1827s0 {
    @androidx.annotation.P
    ColorStateList getSupportBackgroundTintList();

    @androidx.annotation.P
    PorterDuff.Mode getSupportBackgroundTintMode();

    void setSupportBackgroundTintList(@androidx.annotation.P ColorStateList colorStateList);

    void setSupportBackgroundTintMode(@androidx.annotation.P PorterDuff.Mode mode);
}
