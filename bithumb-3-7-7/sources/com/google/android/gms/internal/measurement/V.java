package com.google.android.gms.internal.measurement;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f95914a;

    static {
        f95914a = Build.VERSION.SDK_INT >= 31 ? 33554432 : 0;
    }
}
