package com.google.android.gms.tasks;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import v3.HandlerC8259a;

/* JADX INFO: loaded from: classes4.dex */
final class M implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f97475a = new HandlerC8259a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f97475a.post(runnable);
    }
}
