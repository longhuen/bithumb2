package androidx.core.util;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.C7282b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.core.util.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1732b<T> extends AtomicBoolean implements InterfaceC1735e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final kotlin.coroutines.f<T> f18918a;

    /* JADX WARN: Multi-variable type inference failed */
    public C1732b(@NotNull kotlin.coroutines.f<? super T> fVar) {
        super(false);
        this.f18918a = fVar;
    }

    @Override // androidx.core.util.InterfaceC1735e
    public void accept(T t7) {
        if (compareAndSet(false, true)) {
            kotlin.coroutines.f<T> fVar = this.f18918a;
            C7282b0.a aVar = C7282b0.f139893b;
            fVar.resumeWith(C7282b0.b(t7));
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    @NotNull
    public String toString() {
        return "ContinuationConsumer(resultAccepted = " + get() + ')';
    }
}
