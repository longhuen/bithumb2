package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class t<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f18937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final S f18938b;

    public t(F f7, S s7) {
        this.f18937a = f7;
        this.f18938b = s7;
    }

    @NonNull
    public static <A, B> t<A, B> a(A a7, B b7) {
        return new t<>(a7, b7);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return s.a(tVar.f18937a, this.f18937a) && s.a(tVar.f18938b, this.f18938b);
    }

    public int hashCode() {
        F f7 = this.f18937a;
        int iHashCode = f7 == null ? 0 : f7.hashCode();
        S s7 = this.f18938b;
        return iHashCode ^ (s7 != null ? s7.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        return "Pair{" + this.f18937a + " " + this.f18938b + "}";
    }
}
