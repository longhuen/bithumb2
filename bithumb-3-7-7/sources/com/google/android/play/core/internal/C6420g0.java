package com.google.android.play.core.internal;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.play.core.internal.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6420g0 {
    public static Context a(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }
}
