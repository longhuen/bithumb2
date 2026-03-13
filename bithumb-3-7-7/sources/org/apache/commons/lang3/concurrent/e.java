package org.apache.commons.lang3.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes6.dex */
public class e<T> extends c<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Callable<T> f150989d;

    public e(Callable<T> callable) {
        k(callable);
        this.f150989d = callable;
    }

    private void k(Callable<T> callable) {
        if (callable == null) {
            throw new IllegalArgumentException("Callable must not be null!");
        }
    }

    @Override // org.apache.commons.lang3.concurrent.c
    protected T g() throws Exception {
        return this.f150989d.call();
    }

    public e(Callable<T> callable, ExecutorService executorService) {
        super(executorService);
        k(callable);
        this.f150989d = callable;
    }
}
