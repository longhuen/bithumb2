package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.AbstractC7292d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7386g extends AbstractC7292d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final int[] f140420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140421b;

    public C7386g(@NotNull int[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140420a = array;
    }

    @Override // kotlin.collections.AbstractC7292d0
    public int b() {
        try {
            int[] iArr = this.f140420a;
            int i7 = this.f140421b;
            this.f140421b = i7 + 1;
            return iArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140421b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140421b < this.f140420a.length;
    }
}
