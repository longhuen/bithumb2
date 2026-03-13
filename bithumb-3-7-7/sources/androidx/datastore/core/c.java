package androidx.datastore.core;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface c<T> {
    @Nullable
    Object a(T t7, @NotNull kotlin.coroutines.f<? super Boolean> fVar);

    @Nullable
    Object b(@NotNull kotlin.coroutines.f<? super Unit> fVar);

    @Nullable
    Object c(T t7, @NotNull kotlin.coroutines.f<? super T> fVar);
}
