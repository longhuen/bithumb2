package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public final class FormatException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FormatException f103425c;

    static {
        FormatException formatException = new FormatException();
        f103425c = formatException;
        formatException.setStackTrace(ReaderException.f103428b);
    }

    private FormatException() {
    }

    public static FormatException a() {
        return ReaderException.f103427a ? new FormatException() : f103425c;
    }

    public static FormatException b(Throwable th) {
        return ReaderException.f103427a ? new FormatException(th) : f103425c;
    }

    private FormatException(Throwable th) {
        super(th);
    }
}
