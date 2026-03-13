package com.google.android.play.core.missingsplits;

import android.content.Context;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReference f101160a = new AtomicReference(null);

    private c() {
    }

    @NonNull
    @Deprecated
    public static b a(@NonNull Context context) {
        return new f(context, Runtime.getRuntime(), new d(context, context.getPackageManager()), f101160a);
    }
}
