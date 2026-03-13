package kotlinx.coroutines;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlinx.coroutines.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7668n0 implements InterfaceC7670o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Future<?> f146565a;

    public C7668n0(@NotNull Future<?> future) {
        this.f146565a = future;
    }

    @Override // kotlinx.coroutines.InterfaceC7670o0
    public void h() {
        this.f146565a.cancel(false);
    }

    @NotNull
    public String toString() {
        return "DisposableFutureHandle[" + this.f146565a + ']';
    }
}
