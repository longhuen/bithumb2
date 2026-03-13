package kotlin.coroutines.jvm.internal;

import kotlin.InterfaceC7318e0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC7318e0(version = "1.3")
public interface e {
    @Nullable
    e getCallerFrame();

    @Nullable
    StackTraceElement getStackTraceElement();
}
