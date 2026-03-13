package org.apache.commons.lang3.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes6.dex */
public abstract class c<T> implements f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f150973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f150974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Future<T> f150975c;

    private class a implements Callable<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ExecutorService f150976a;

        public a(ExecutorService executorService) {
            this.f150976a = executorService;
        }

        @Override // java.util.concurrent.Callable
        public T call() throws Exception {
            try {
                return (T) c.this.g();
            } finally {
                ExecutorService executorService = this.f150976a;
                if (executorService != null) {
                    executorService.shutdown();
                }
            }
        }
    }

    protected c() {
        this(null);
    }

    private ExecutorService a() {
        return Executors.newFixedThreadPool(f());
    }

    private Callable<T> b(ExecutorService executorService) {
        return new a(executorService);
    }

    protected final synchronized ExecutorService c() {
        return this.f150974b;
    }

    public final synchronized ExecutorService d() {
        return this.f150973a;
    }

    public synchronized Future<T> e() {
        Future<T> future;
        future = this.f150975c;
        if (future == null) {
            throw new IllegalStateException("start() must be called first!");
        }
        return future;
    }

    protected int f() {
        return 1;
    }

    protected abstract T g() throws Exception;

    @Override // org.apache.commons.lang3.concurrent.f
    public T get() throws ConcurrentException {
        try {
            return e().get();
        } catch (InterruptedException e7) {
            Thread.currentThread().interrupt();
            throw new ConcurrentException(e7);
        } catch (ExecutionException e8) {
            g.g(e8);
            return null;
        }
    }

    public synchronized boolean h() {
        return this.f150975c != null;
    }

    public final synchronized void i(ExecutorService executorService) {
        if (h()) {
            throw new IllegalStateException("Cannot set ExecutorService after start()!");
        }
        this.f150973a = executorService;
    }

    public synchronized boolean j() {
        ExecutorService executorServiceA;
        try {
            if (h()) {
                return false;
            }
            ExecutorService executorServiceD = d();
            this.f150974b = executorServiceD;
            if (executorServiceD == null) {
                executorServiceA = a();
                this.f150974b = executorServiceA;
            } else {
                executorServiceA = null;
            }
            this.f150975c = this.f150974b.submit(b(executorServiceA));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    protected c(ExecutorService executorService) {
        i(executorService);
    }
}
