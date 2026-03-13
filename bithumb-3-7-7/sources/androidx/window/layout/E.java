package androidx.window.layout;

import androidx.annotation.b0;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<m> f30436a;

    /* JADX WARN: Multi-variable type inference failed */
    @b0({b0.a.TESTS})
    public E(@NotNull List<? extends m> displayFeatures) {
        Intrinsics.checkNotNullParameter(displayFeatures, "displayFeatures");
        this.f30436a = displayFeatures;
    }

    @NotNull
    public final List<m> a() {
        return this.f30436a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.g(E.class, obj.getClass())) {
            return false;
        }
        return Intrinsics.g(this.f30436a, ((E) obj).f30436a);
    }

    public int hashCode() {
        return this.f30436a.hashCode();
    }

    @NotNull
    public String toString() {
        return CollectionsKt___CollectionsKt.o3(this.f30436a, ", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", 0, null, null, 56, null);
    }
}
