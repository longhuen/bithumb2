package com.google.android.play.core.internal;

/* JADX INFO: renamed from: com.google.android.play.core.internal.k0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6428k0 {
    public static Object a(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException((String) obj2);
    }

    public static void b(boolean z7, Object obj) {
        if (!z7) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }
}
