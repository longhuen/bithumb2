package io.reactivex.exceptions;

import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
public final class UndeliverableException extends IllegalStateException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f132700a = 1644750035281290266L;

    public UndeliverableException(Throwable th) {
        super(dc.m990(1115412745) + th, th);
    }
}
