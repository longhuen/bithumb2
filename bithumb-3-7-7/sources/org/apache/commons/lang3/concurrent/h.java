package org.apache.commons.lang3.concurrent;

import org.apache.commons.lang3.o;

/* JADX INFO: loaded from: classes6.dex */
public class h<T> implements f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f150991b = "ConstantInitializer@%d [ object = %s ]";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f150992a;

    public h(T t7) {
        this.f150992a = t7;
    }

    public final T a() {
        return this.f150992a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return o.f(a(), ((h) obj).a());
        }
        return false;
    }

    @Override // org.apache.commons.lang3.concurrent.f
    public T get() throws ConcurrentException {
        return a();
    }

    public int hashCode() {
        if (a() != null) {
            return a().hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.format(f150991b, Integer.valueOf(System.identityHashCode(this)), String.valueOf(a()));
    }
}
