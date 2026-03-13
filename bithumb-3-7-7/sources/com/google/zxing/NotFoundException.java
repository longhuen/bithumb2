package com.google.zxing;

/* JADX INFO: loaded from: classes4.dex */
public final class NotFoundException extends ReaderException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NotFoundException f103426c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f103426c = notFoundException;
        notFoundException.setStackTrace(ReaderException.f103428b);
    }

    private NotFoundException() {
    }

    public static NotFoundException a() {
        return f103426c;
    }
}
