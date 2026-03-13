package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f144116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f144117b;

    public a(T t7, T t8) {
        this.f144116a = t7;
        this.f144117b = t8;
    }

    public final T a() {
        return this.f144116a;
    }

    public final T b() {
        return this.f144117b;
    }

    public final T c() {
        return this.f144116a;
    }

    public final T d() {
        return this.f144117b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.g(this.f144116a, aVar.f144116a) && Intrinsics.g(this.f144117b, aVar.f144117b);
    }

    public int hashCode() {
        T t7 = this.f144116a;
        int iHashCode = (t7 != null ? t7.hashCode() : 0) * 31;
        T t8 = this.f144117b;
        return iHashCode + (t8 != null ? t8.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ApproximationBounds(lower=" + this.f144116a + ", upper=" + this.f144117b + ")";
    }
}
