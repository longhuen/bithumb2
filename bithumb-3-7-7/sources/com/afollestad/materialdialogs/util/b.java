package com.afollestad.materialdialogs.util;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.annotation.InterfaceC1512l;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class b {
    public static void a(Drawable drawable, @InterfaceC1512l int i7) {
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(ColorStateList.valueOf(i7));
        }
    }
}
