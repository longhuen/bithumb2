package com.google.android.gms.common.util.concurrent;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.C5853v;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import r3.InterfaceC7851a;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC7851a
public class c implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f95267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f95268b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThreadFactory f95269c = Executors.defaultThreadFactory();

    @InterfaceC7851a
    public c(@NonNull String str) {
        C5853v.s(str, "Name must not be null");
        this.f95267a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    @NonNull
    public final Thread newThread(@NonNull Runnable runnable) {
        Thread threadNewThread = this.f95269c.newThread(new d(runnable, 0));
        threadNewThread.setName(this.f95267a + "[" + this.f95268b.getAndIncrement() + "]");
        return threadNewThread;
    }
}
