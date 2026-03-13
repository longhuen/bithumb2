package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public final class ChecksumException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ChecksumException f103424c;

    static {
        ChecksumException checksumException = new ChecksumException();
        f103424c = checksumException;
        checksumException.setStackTrace(ReaderException.f103428b);
    }

    private ChecksumException() {
    }

    public static ChecksumException a() {
        return ReaderException.f103427a ? new ChecksumException() : f103424c;
    }

    public static ChecksumException b(Throwable th) {
        return ReaderException.f103427a ? new ChecksumException(th) : f103424c;
    }

    private ChecksumException(Throwable th) {
        super(th);
    }
}
