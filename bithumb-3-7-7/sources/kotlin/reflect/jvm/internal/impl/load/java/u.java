package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final kotlin.reflect.jvm.internal.impl.name.f f142269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f142270b;

    public u(@NotNull kotlin.reflect.jvm.internal.impl.name.f name, @NotNull String signature) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.f142269a = name;
        this.f142270b = signature;
    }

    @NotNull
    public final kotlin.reflect.jvm.internal.impl.name.f a() {
        return this.f142269a;
    }

    @NotNull
    public final String b() {
        return this.f142270b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Intrinsics.g(this.f142269a, uVar.f142269a) && Intrinsics.g(this.f142270b, uVar.f142270b);
    }

    public int hashCode() {
        kotlin.reflect.jvm.internal.impl.name.f fVar = this.f142269a;
        int iHashCode = (fVar != null ? fVar.hashCode() : 0) * 31;
        String str = this.f142270b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NameAndSignature(name=" + this.f142269a + ", signature=" + this.f142270b + ")";
    }
}
