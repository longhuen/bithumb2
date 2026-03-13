package io.reactivex.exceptions;

import com.xshield.dc;
import u5.f;

/* JADX INFO: loaded from: classes5.dex */
public final class OnErrorNotImplementedException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f132698a = -6298857009889503852L;

    public OnErrorNotImplementedException(String str, @f Throwable th) {
        super(str, th == null ? new NullPointerException() : th);
    }

    public OnErrorNotImplementedException(@f Throwable th) {
        this(dc.m996(-59964342) + th, th);
    }
}
