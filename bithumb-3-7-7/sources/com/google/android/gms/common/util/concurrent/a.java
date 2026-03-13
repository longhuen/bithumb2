package com.google.android.gms.common.util.concurrent;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.common.u;
import java.util.concurrent.Executor;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
public class a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f95264a;

    @InterfaceC7851a
    public a(@NonNull Looper looper) {
        this.f95264a = new u(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NonNull Runnable runnable) {
        this.f95264a.post(runnable);
    }
}
