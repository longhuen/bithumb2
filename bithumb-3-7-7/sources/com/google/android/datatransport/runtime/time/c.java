package com.google.android.datatransport.runtime.time;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f93630a;

    public c(long j7) {
        this.f93630a = new AtomicLong(j7);
    }

    @Override // com.google.android.datatransport.runtime.time.a
    public long Y() {
        return this.f93630a.get();
    }

    public void a(long j7) {
        if (j7 < 0) {
            throw new IllegalArgumentException("cannot advance time backwards.");
        }
        this.f93630a.addAndGet(j7);
    }

    public void b() {
        a(1L);
    }
}
