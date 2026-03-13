package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7383d extends kotlin.collections.E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final char[] f140414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140415b;

    public C7383d(@NotNull char[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140414a = array;
    }

    @Override // kotlin.collections.E
    public char b() {
        try {
            char[] cArr = this.f140414a;
            int i7 = this.f140415b;
            this.f140415b = i7 + 1;
            return cArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140415b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140415b < this.f140414a.length;
    }
}
