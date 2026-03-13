package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class K0 extends N0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f144944f = AtomicIntegerFieldUpdater.newUpdater(K0.class, "_invoked");

    @NotNull
    private volatile /* synthetic */ int _invoked = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final Function1<Throwable, Unit> f144945e;

    /* JADX WARN: Multi-variable type inference failed */
    public K0(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f144945e = function1;
    }

    @Override // kotlinx.coroutines.G
    public void F0(@Nullable Throwable th) {
        if (f144944f.compareAndSet(this, 0, 1)) {
            this.f144945e.invoke(th);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        F0(th);
        return Unit.f139888a;
    }
}
