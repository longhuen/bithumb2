package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;
import k3.C7275a;

/* JADX INFO: loaded from: classes2.dex */
class p implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f93405a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f93406a;

        a(Runnable runnable) {
            this.f93406a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f93406a.run();
            } catch (Exception e7) {
                C7275a.f("Executor", "Background execution failure.", e7);
            }
        }
    }

    p(Executor executor) {
        this.f93405a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f93405a.execute(new a(runnable));
    }
}
