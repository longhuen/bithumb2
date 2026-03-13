package kotlin.coroutines;

import kotlin.InterfaceC7318e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.3")
public interface f<T> {
    @NotNull
    CoroutineContext getContext();

    void resumeWith(@NotNull Object obj);
}
