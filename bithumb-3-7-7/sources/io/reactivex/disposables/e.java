package io.reactivex.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
final class e extends AtomicReference<Future<?>> implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f132683b = 6545242830671168775L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f132684a;

    e(Future<?> future, boolean z7) {
        super(future);
        this.f132684a = z7;
    }

    @Override // io.reactivex.disposables.c
    public boolean b() {
        Future<?> future = get();
        return future == null || future.isDone();
    }

    @Override // io.reactivex.disposables.c
    public void h() {
        Future<?> andSet = getAndSet(null);
        if (andSet != null) {
            andSet.cancel(this.f132684a);
        }
    }
}
