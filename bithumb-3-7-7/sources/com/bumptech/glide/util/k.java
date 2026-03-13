package com.bumptech.glide.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.P;
import com.xshield.dc;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    private k() {
    }

    public static void a(boolean z7, @NonNull String str) {
        if (!z7) {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    public static String b(@P String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(dc.m992(-874754533));
        }
        return str;
    }

    @NonNull
    public static <T extends Collection<Y>, Y> T c(@NonNull T t7) {
        if (t7.isEmpty()) {
            throw new IllegalArgumentException(dc.m985(-83907332));
        }
        return t7;
    }

    @NonNull
    public static <T> T d(@P T t7) {
        return (T) e(t7, dc.m990(1113095049));
    }

    @NonNull
    public static <T> T e(@P T t7, @NonNull String str) {
        if (t7 != null) {
            return t7;
        }
        throw new NullPointerException(str);
    }
}
