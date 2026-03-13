package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.C7417q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kotlinx.coroutines.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7687x0 {
    @NotNull
    public static final CancellationException a(@Nullable String str, @Nullable Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static final void b(@NotNull Throwable th, @NotNull Throwable th2) {
        C7417q.a(th, th2);
    }
}
