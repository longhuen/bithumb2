package com.google.android.play.core.tasks;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class q implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f101419a = new Handler(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f101419a.post(runnable);
    }
}
