package com.google.firebase.components;

/* JADX INFO: loaded from: classes4.dex */
public final class Preconditions {
    public static void checkArgument(boolean z7, String str) {
        if (!z7) {
            throw new IllegalArgumentException(str);
        }
    }

    @V3.a
    public static <T> T checkNotNull(T t7) {
        t7.getClass();
        return t7;
    }

    public static void checkState(boolean z7, String str) {
        if (!z7) {
            throw new IllegalStateException(str);
        }
    }

    @V3.a
    public static <T> T checkNotNull(T t7, String str) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(str);
    }
}
