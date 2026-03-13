package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes6.dex */
public class ConcurrentRuntimeException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f150969a = -6582182735562919670L;

    protected ConcurrentRuntimeException() {
    }

    public ConcurrentRuntimeException(Throwable th) {
        super(g.a(th));
    }

    public ConcurrentRuntimeException(String str, Throwable th) {
        super(str, g.a(th));
    }
}
