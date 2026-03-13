package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kotlin.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7412n0<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f140539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f140540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C f140541c;

    public C7412n0(A a7, B b7, C c7) {
        this.f140539a = a7;
        this.f140540b = b7;
        this.f140541c = c7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ C7412n0 e(C7412n0 c7412n0, Object obj, Object obj2, Object obj3, int i7, Object obj4) {
        if ((i7 & 1) != 0) {
            obj = c7412n0.f140539a;
        }
        if ((i7 & 2) != 0) {
            obj2 = c7412n0.f140540b;
        }
        if ((i7 & 4) != 0) {
            obj3 = c7412n0.f140541c;
        }
        return c7412n0.d(obj, obj2, obj3);
    }

    public final A a() {
        return this.f140539a;
    }

    public final B b() {
        return this.f140540b;
    }

    public final C c() {
        return this.f140541c;
    }

    @NotNull
    public final C7412n0<A, B, C> d(A a7, B b7, C c7) {
        return new C7412n0<>(a7, b7, c7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7412n0)) {
            return false;
        }
        C7412n0 c7412n0 = (C7412n0) obj;
        return Intrinsics.g(this.f140539a, c7412n0.f140539a) && Intrinsics.g(this.f140540b, c7412n0.f140540b) && Intrinsics.g(this.f140541c, c7412n0.f140541c);
    }

    public final A f() {
        return this.f140539a;
    }

    public final B g() {
        return this.f140540b;
    }

    public final C h() {
        return this.f140541c;
    }

    public int hashCode() {
        A a7 = this.f140539a;
        int iHashCode = (a7 == null ? 0 : a7.hashCode()) * 31;
        B b7 = this.f140540b;
        int iHashCode2 = (iHashCode + (b7 == null ? 0 : b7.hashCode())) * 31;
        C c7 = this.f140541c;
        return iHashCode2 + (c7 != null ? c7.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return '(' + this.f140539a + ", " + this.f140540b + ", " + this.f140541c + ')';
    }
}
