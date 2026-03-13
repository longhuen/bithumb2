package com.raon.gson.internal;

/* JADX INFO: renamed from: com.raon.gson.internal.$Gson$Preconditions, reason: invalid class name */
/* JADX INFO: loaded from: classes4.dex */
public final class C$Gson$Preconditions {
    private C$Gson$Preconditions() {
        throw new UnsupportedOperationException();
    }

    public static void checkArgument(boolean z7) {
        if (!z7) {
            throw new IllegalArgumentException();
        }
    }

    public static <T> T checkNotNull(T t7) {
        t7.getClass();
        return t7;
    }
}
