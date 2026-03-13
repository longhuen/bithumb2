package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final WeakReference<ClassLoader> f140673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f140674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private ClassLoader f140675c;

    public L(@NotNull ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f140673a = new WeakReference<>(classLoader);
        this.f140674b = System.identityHashCode(classLoader);
        this.f140675c = classLoader;
    }

    public final void a(@Nullable ClassLoader classLoader) {
        this.f140675c = classLoader;
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof L) && this.f140673a.get() == ((L) obj).f140673a.get();
    }

    public int hashCode() {
        return this.f140674b;
    }

    @NotNull
    public String toString() {
        String string;
        ClassLoader classLoader = this.f140673a.get();
        return (classLoader == null || (string = classLoader.toString()) == null) ? "<null>" : string;
    }
}
