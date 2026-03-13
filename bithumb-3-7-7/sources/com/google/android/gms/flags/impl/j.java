package com.google.android.gms.flags.impl;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SharedPreferences f95412a;

    public static SharedPreferences a(Context context) throws Exception {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (f95412a == null) {
                    f95412a = (SharedPreferences) com.google.android.gms.internal.flags.e.a(new k(context));
                }
                sharedPreferences = f95412a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }
}
