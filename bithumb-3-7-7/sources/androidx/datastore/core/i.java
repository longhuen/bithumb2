package androidx.datastore.core;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
final class i<T> extends m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Throwable f20270a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Throwable readException) {
        super(null);
        Intrinsics.checkNotNullParameter(readException, "readException");
        this.f20270a = readException;
    }

    @NotNull
    public final Throwable a() {
        return this.f20270a;
    }
}
