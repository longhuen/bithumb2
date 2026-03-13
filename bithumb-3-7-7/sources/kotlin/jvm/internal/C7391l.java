package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import kotlin.collections.y0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7391l extends y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final short[] f140438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140439b;

    public C7391l(@NotNull short[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140438a = array;
    }

    @Override // kotlin.collections.y0
    public short b() {
        try {
            short[] sArr = this.f140438a;
            int i7 = this.f140439b;
            this.f140439b = i7 + 1;
            return sArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140439b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140439b < this.f140438a.length;
    }
}
