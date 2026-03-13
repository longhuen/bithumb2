package kotlin.coroutines.jvm.internal;

import kotlin.InterfaceC7318e0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class h {
    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC7318e0(version = "1.3")
    @NotNull
    public static final <T> kotlin.coroutines.f<T> a(@NotNull kotlin.coroutines.f<? super T> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return completion;
    }

    @InterfaceC7318e0(version = "1.3")
    public static final void b(@NotNull kotlin.coroutines.f<?> frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }

    @InterfaceC7318e0(version = "1.3")
    public static final void c(@NotNull kotlin.coroutines.f<?> frame) {
        Intrinsics.checkNotNullParameter(frame, "frame");
    }
}
