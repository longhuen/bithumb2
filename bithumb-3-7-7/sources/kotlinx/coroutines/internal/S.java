package kotlinx.coroutines.internal;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @I5.f
    @NotNull
    public final String f146465a;

    public S(@NotNull String str) {
        this.f146465a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T a(@Nullable Object obj) {
        if (obj == this) {
            return null;
        }
        return obj;
    }

    @NotNull
    public String toString() {
        return kotlin.text.S.f144676e + this.f146465a + kotlin.text.S.f144677f;
    }
}
