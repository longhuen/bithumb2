package kotlin.comparisons;

import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class l<T> implements Comparator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Comparator<T> f140117a;

    public l(@NotNull Comparator<T> comparator) {
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        this.f140117a = comparator;
    }

    @NotNull
    public final Comparator<T> a() {
        return this.f140117a;
    }

    @Override // java.util.Comparator
    public int compare(T t7, T t8) {
        return this.f140117a.compare(t8, t7);
    }

    @Override // java.util.Comparator
    @NotNull
    public final Comparator<T> reversed() {
        return this.f140117a;
    }
}
