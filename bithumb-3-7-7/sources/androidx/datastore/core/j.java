package androidx.datastore.core;

import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public interface j<T> {
    T N();

    @Nullable
    Object O(T t7, @NotNull OutputStream outputStream, @NotNull kotlin.coroutines.f<? super Unit> fVar);

    @Nullable
    Object P(@NotNull InputStream inputStream, @NotNull kotlin.coroutines.f<? super T> fVar);
}
