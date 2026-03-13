package io.reactivex.internal.util;

import java.util.concurrent.CountDownLatch;
import v5.InterfaceC8263a;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends CountDownLatch implements v5.g<Throwable>, InterfaceC8263a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f137625a;

    public f() {
        super(1);
    }

    @Override // v5.g
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void accept(Throwable th) {
        this.f137625a = th;
        countDown();
    }

    @Override // v5.InterfaceC8263a
    public void run() {
        countDown();
    }
}
