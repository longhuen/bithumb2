package kotlin.io.path;

import java.nio.file.Path;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kotlin.io.path.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7376z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Path f140370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Object f140371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final C7376z f140372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private Iterator<C7376z> f140373d;

    public C7376z(@NotNull Path path, @Nullable Object obj, @Nullable C7376z c7376z) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f140370a = path;
        this.f140371b = obj;
        this.f140372c = c7376z;
    }

    @Nullable
    public final Iterator<C7376z> a() {
        return this.f140373d;
    }

    @Nullable
    public final Object b() {
        return this.f140371b;
    }

    @Nullable
    public final C7376z c() {
        return this.f140372c;
    }

    @NotNull
    public final Path d() {
        return this.f140370a;
    }

    public final void e(@Nullable Iterator<C7376z> it) {
        this.f140373d = it;
    }
}
