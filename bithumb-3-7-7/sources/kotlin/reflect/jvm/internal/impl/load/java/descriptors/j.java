package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class j extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f141647a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(@NotNull String value) {
        super(null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f141647a = value;
    }

    @NotNull
    public final String a() {
        return this.f141647a;
    }
}
