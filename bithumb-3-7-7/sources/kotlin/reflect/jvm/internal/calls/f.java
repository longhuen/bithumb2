package kotlin.reflect.jvm.internal.calls;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class f {
    public static final int a(@NotNull d<?> arity) {
        Intrinsics.checkNotNullParameter(arity, "$this$arity");
        return arity.a().size();
    }
}
