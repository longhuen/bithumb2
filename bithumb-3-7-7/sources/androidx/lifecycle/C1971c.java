package androidx.lifecycle;

import java.time.Duration;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.W(26)
public final class C1971c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C1971c f22460a = new C1971c();

    private C1971c() {
    }

    public final long a(@NotNull Duration timeout) {
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        return timeout.toMillis();
    }
}
