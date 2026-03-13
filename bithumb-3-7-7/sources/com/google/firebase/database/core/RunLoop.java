package com.google.firebase.database.core;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes4.dex */
public interface RunLoop {
    void restart();

    ScheduledFuture schedule(Runnable runnable, long j7);

    void scheduleNow(Runnable runnable);

    void shutdown();
}
