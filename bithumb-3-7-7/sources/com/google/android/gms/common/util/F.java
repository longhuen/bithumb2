package com.google.android.gms.common.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public final class F {
    public static boolean a() {
        return Looper.getMainLooper() == Looper.myLooper();
    }
}
