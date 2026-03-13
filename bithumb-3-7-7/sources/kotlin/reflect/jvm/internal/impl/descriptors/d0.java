package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f141222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f141223b;

    protected d0(@NotNull String name, boolean z7) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f141222a = name;
        this.f141223b = z7;
    }

    @Nullable
    protected Integer a(@NotNull d0 visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return c0.e(this, visibility);
    }

    @NotNull
    public String b() {
        return this.f141222a;
    }

    public final boolean c() {
        return this.f141223b;
    }

    public abstract boolean d(@Nullable kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.e eVar, @NotNull InterfaceC7462q interfaceC7462q, @NotNull InterfaceC7458m interfaceC7458m);

    @NotNull
    public d0 e() {
        return this;
    }

    @NotNull
    public final String toString() {
        return b();
    }
}
