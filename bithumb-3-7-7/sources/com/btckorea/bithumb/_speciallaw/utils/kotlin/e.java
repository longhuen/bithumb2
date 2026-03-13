package com.btckorea.bithumb._speciallaw.utils.kotlin;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static final int a(int i7) {
        return (int) (i7 * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int b(int i7) {
        return (int) (i7 / Resources.getSystem().getDisplayMetrics().density);
    }
}
