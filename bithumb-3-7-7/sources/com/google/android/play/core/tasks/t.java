package com.google.android.play.core.tasks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f101425a = new CountDownLatch(1);

    private t() {
    }

    public final void a() throws InterruptedException {
        this.f101425a.await();
    }

    public final boolean b(long j7, TimeUnit timeUnit) throws InterruptedException {
        return this.f101425a.await(j7, timeUnit);
    }

    @Override // com.google.android.play.core.tasks.b
    public final void onFailure(Exception exc) {
        this.f101425a.countDown();
    }

    @Override // com.google.android.play.core.tasks.c
    public final void onSuccess(Object obj) {
        this.f101425a.countDown();
    }

    /* synthetic */ t(s sVar) {
    }
}
