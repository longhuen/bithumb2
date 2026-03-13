package kotlinx.coroutines;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kotlinx.coroutines.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7672p0 extends AbstractC7669o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final InterfaceC7670o0 f146566a;

    public C7672p0(@NotNull InterfaceC7670o0 interfaceC7670o0) {
        this.f146566a = interfaceC7670o0;
    }

    @Override // kotlinx.coroutines.AbstractC7671p
    public void a(@Nullable Throwable th) {
        this.f146566a.h();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
        a(th);
        return Unit.f139888a;
    }

    @NotNull
    public String toString() {
        return "DisposeOnCancel[" + this.f146566a + ']';
    }
}
