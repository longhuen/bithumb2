package io.reactivex.parallel;

import v5.InterfaceC8265c;

/* JADX INFO: loaded from: classes5.dex */
public enum a implements InterfaceC8265c<Long, Throwable, a> {
    STOP,
    ERROR,
    SKIP,
    RETRY;

    @Override // v5.InterfaceC8265c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a a(Long l7, Throwable th) {
        return this;
    }
}
