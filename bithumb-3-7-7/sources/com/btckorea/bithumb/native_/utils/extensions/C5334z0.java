package com.btckorea.bithumb.native_.utils.extensions;

import android.content.res.Resources;

/* JADX INFO: renamed from: com.btckorea.bithumb.native_.utils.extensions.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C5334z0 {
    public static final float a(float f7) {
        return f7 * Resources.getSystem().getDisplayMetrics().density;
    }

    public static final int b(int i7) {
        return (int) (i7 * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int c(float f7) {
        return (int) (f7 / Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int d(int i7) {
        return (int) (i7 / Resources.getSystem().getDisplayMetrics().density);
    }
}
