package com.google.android.play.core.internal;

import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
final class Q implements F {
    Q() {
    }

    @Override // com.google.android.play.core.internal.F
    public final boolean a(Object obj, File file, File file2) {
        try {
            return !((Boolean) Y.f(Class.forName("dalvik.system.DexFile"), "isDexOptNeeded", Boolean.class, String.class, file.getPath())).booleanValue();
        } catch (ClassNotFoundException unused) {
            Log.e("SplitCompat", "Unexpected missing dalvik.system.DexFile.");
            return false;
        }
    }
}
