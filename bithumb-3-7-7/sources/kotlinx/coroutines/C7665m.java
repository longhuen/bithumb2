package kotlinx.coroutines;

import java.util.concurrent.Future;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kotlinx.coroutines.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7665m extends AbstractC7669o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Future<?> f146562a;

    public C7665m(@NotNull Future<?> future) {
        this.f146562a = future;
    }

    @Override // kotlinx.coroutines.AbstractC7671p
    public void a(@Nullable Throwable th) {
        if (th != null) {
            this.f146562a.cancel(false);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        a(th);
        return Unit.f139888a;
    }

    @NotNull
    public String toString() {
        return "CancelFutureOnCancel[" + this.f146562a + ']';
    }
}
