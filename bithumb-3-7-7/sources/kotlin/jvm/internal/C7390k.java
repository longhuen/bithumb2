package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7294e0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7390k extends AbstractC7294e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final long[] f140433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140434b;

    public C7390k(@NotNull long[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140433a = array;
    }

    @Override // kotlin.collections.AbstractC7294e0
    public long b() {
        try {
            long[] jArr = this.f140433a;
            int i7 = this.f140434b;
            this.f140434b = i7 + 1;
            return jArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140434b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140434b < this.f140433a.length;
    }
}
