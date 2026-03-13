package kotlin.collections;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class IndexedValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f139928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f139929b;

    public IndexedValue(int i7, T t7) {
        this.f139928a = i7;
        this.f139929b = t7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ IndexedValue d(IndexedValue indexedValue, int i7, Object obj, int i8, Object obj2) {
        if ((i8 & 1) != 0) {
            i7 = indexedValue.f139928a;
        }
        if ((i8 & 2) != 0) {
            obj = indexedValue.f139929b;
        }
        return indexedValue.c(i7, obj);
    }

    public final int a() {
        return this.f139928a;
    }

    public final T b() {
        return this.f139929b;
    }

    @NotNull
    public final IndexedValue<T> c(int i7, T t7) {
        return new IndexedValue<>(i7, t7);
    }

    public final int e() {
        return this.f139928a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexedValue)) {
            return false;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        return this.f139928a == indexedValue.f139928a && Intrinsics.g(this.f139929b, indexedValue.f139929b);
    }

    public final T f() {
        return this.f139929b;
    }

    public int hashCode() {
        int i7 = this.f139928a * 31;
        T t7 = this.f139929b;
        return i7 + (t7 == null ? 0 : t7.hashCode());
    }

    @NotNull
    public String toString() {
        return "IndexedValue(index=" + this.f139928a + ", value=" + this.f139929b + ')';
    }
}
