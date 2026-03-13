package kotlin.sequences;

import java.util.HashSet;
import java.util.Iterator;
import kotlin.collections.AbstractC7289c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.sequences.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7512b<T, K> extends AbstractC7289c<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Iterator<T> f144527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final Function1<T, K> f144528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final HashSet<K> f144529e;

    /* JADX WARN: Multi-variable type inference failed */
    public C7512b(@NotNull Iterator<? extends T> source, @NotNull Function1<? super T, ? extends K> keySelector) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(keySelector, "keySelector");
        this.f144527c = source;
        this.f144528d = keySelector;
        this.f144529e = new HashSet<>();
    }

    @Override // kotlin.collections.AbstractC7289c
    protected void a() {
        while (this.f144527c.hasNext()) {
            T next = this.f144527c.next();
            if (this.f144529e.add(this.f144528d.invoke(next))) {
                d(next);
                return;
            }
        }
        b();
    }
}
