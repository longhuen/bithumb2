package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends a<Long> {
    public static Long a(SharedPreferences sharedPreferences, String str, Long l7) {
        try {
            return (Long) com.google.android.gms.internal.flags.e.a(new g(sharedPreferences, str, l7));
        } catch (Exception e7) {
            String strValueOf = String.valueOf(e7.getMessage());
            Log.w("FlagDataUtils", strValueOf.length() != 0 ? "Flag value not available, returning default: ".concat(strValueOf) : new String("Flag value not available, returning default: "));
            return l7;
        }
    }
}
