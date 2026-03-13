package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public static final boolean a(@NotNull Throwable isProcessCanceledException) {
        Intrinsics.checkNotNullParameter(isProcessCanceledException, "$this$isProcessCanceledException");
        Class<?> superclass = isProcessCanceledException.getClass();
        while (!Intrinsics.g(superclass.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public static final RuntimeException b(@NotNull Throwable e7) throws Throwable {
        Intrinsics.checkNotNullParameter(e7, "e");
        throw e7;
    }
}
