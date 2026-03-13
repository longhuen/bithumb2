package com.google.android.gms.flags.impl;

import android.content.SharedPreferences;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends a<Integer> {
    public static Integer a(SharedPreferences sharedPreferences, String str, Integer num) {
        try {
            return (Integer) com.google.android.gms.internal.flags.e.a(new e(sharedPreferences, str, num));
        } catch (Exception e7) {
            String strValueOf = String.valueOf(e7.getMessage());
            Log.w("FlagDataUtils", strValueOf.length() != 0 ? "Flag value not available, returning default: ".concat(strValueOf) : new String("Flag value not available, returning default: "));
            return num;
        }
    }
}
