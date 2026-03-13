package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class Pair<A, B> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f139884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f139885b;

    public Pair(A a7, B b7) {
        this.f139884a = a7;
        this.f139885b = b7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pair d(Pair pair, Object obj, Object obj2, int i7, Object obj3) {
        if ((i7 & 1) != 0) {
            obj = pair.f139884a;
        }
        if ((i7 & 2) != 0) {
            obj2 = pair.f139885b;
        }
        return pair.c(obj, obj2);
    }

    public final A a() {
        return this.f139884a;
    }

    public final B b() {
        return this.f139885b;
    }

    @NotNull
    public final Pair<A, B> c(A a7, B b7) {
        return new Pair<>(a7, b7);
    }

    public final A e() {
        return this.f139884a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return Intrinsics.g(this.f139884a, pair.f139884a) && Intrinsics.g(this.f139885b, pair.f139885b);
    }

    public final B f() {
        return this.f139885b;
    }

    public int hashCode() {
        A a7 = this.f139884a;
        int iHashCode = (a7 == null ? 0 : a7.hashCode()) * 31;
        B b7 = this.f139885b;
        return iHashCode + (b7 != null ? b7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return '(' + this.f139884a + ", " + this.f139885b + ')';
    }
}
