package com.google.android.gms.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
public class A {
    private A() {
    }

    @InterfaceC7851a
    @Deprecated
    public static void a(@NonNull Context context, @NonNull SharedPreferences.Editor editor, @NonNull String str) {
        throw new IllegalStateException("world-readable shared preferences should only be used by apk");
    }
}
