package org.apache.commons.lang3.exception;

/* JADX INFO: loaded from: classes6.dex */
public class CloneFailedException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f151027a = 20091223;

    public CloneFailedException(String str) {
        super(str);
    }

    public CloneFailedException(Throwable th) {
        super(th);
    }

    public CloneFailedException(String str, Throwable th) {
        super(str, th);
    }
}
