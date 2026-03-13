package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f144259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f144260b;

    public f(@NotNull String number, int i7) {
        Intrinsics.checkNotNullParameter(number, "number");
        this.f144259a = number;
        this.f144260b = i7;
    }

    @NotNull
    public final String a() {
        return this.f144259a;
    }

    public final int b() {
        return this.f144260b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.g(this.f144259a, fVar.f144259a) && this.f144260b == fVar.f144260b;
    }

    public int hashCode() {
        String str = this.f144259a;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f144260b;
    }

    @NotNull
    public String toString() {
        return "NumberWithRadix(number=" + this.f144259a + ", radix=" + this.f144260b + ")";
    }
}
