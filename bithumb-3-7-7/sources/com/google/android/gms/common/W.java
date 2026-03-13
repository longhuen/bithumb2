package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
final class W extends Y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Callable f94283f;

    /* synthetic */ W(Callable callable, V v7) {
        super();
        this.f94283f = callable;
    }

    @Override // com.google.android.gms.common.Y
    final String a() {
        try {
            return (String) this.f94283f.call();
        } catch (Exception e7) {
            throw new RuntimeException(e7);
        }
    }
}
