package kotlinx.coroutines.flow;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface I<T> extends InterfaceC7611i<T> {
    @Override // kotlinx.coroutines.flow.InterfaceC7611i
    @Nullable
    Object collect(@NotNull InterfaceC7612j<? super T> interfaceC7612j, @NotNull kotlin.coroutines.f<?> fVar);

    @NotNull
    List<T> d();
}
