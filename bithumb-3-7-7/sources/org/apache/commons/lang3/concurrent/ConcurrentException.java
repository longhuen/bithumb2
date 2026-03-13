package org.apache.commons.lang3.concurrent;

/* JADX INFO: loaded from: classes6.dex */
public class ConcurrentException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f150968a = 6622707671812226130L;

    protected ConcurrentException() {
    }

    public ConcurrentException(Throwable th) {
        super(g.a(th));
    }

    public ConcurrentException(String str, Throwable th) {
        super(str, g.a(th));
    }
}
