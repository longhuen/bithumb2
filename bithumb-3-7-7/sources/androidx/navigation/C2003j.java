package androidx.navigation;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: androidx.navigation.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2003j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f23608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final C2010q f23609b;

    public C2003j(@NotNull String name, @NotNull C2010q argument) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.f23608a = name;
        this.f23609b = argument;
    }

    @NotNull
    public final String a() {
        return this.f23608a;
    }

    @NotNull
    public final C2010q b() {
        return this.f23609b;
    }

    @NotNull
    public final C2010q c() {
        return this.f23609b;
    }

    @NotNull
    public final String d() {
        return this.f23608a;
    }
}
