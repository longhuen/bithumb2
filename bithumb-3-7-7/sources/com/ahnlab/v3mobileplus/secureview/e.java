package com.ahnlab.v3mobileplus.secureview;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f33751a = "e";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f33752b = "SecureViewFilter";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SharedPreferences f33753c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f33754d = "IF";

    private static SharedPreferences a(Context context) {
        if (f33753c == null) {
            synchronized (e.class) {
                try {
                    if (f33753c == null) {
                        f33753c = context.getSharedPreferences(f33752b, 0);
                    }
                } finally {
                }
            }
        }
        return f33753c;
    }

    static void b(Context context, boolean z7) {
        a(context).edit().putBoolean(f33754d, z7).apply();
    }

    public static boolean c(Context context) {
        return a(context).getBoolean(f33754d, false);
    }

    public static boolean d() {
        return false;
    }

    public static boolean e() {
        return true;
    }

    public static void f(Context context, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        a(context).registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public static void g(Context context, SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        a(context).unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
