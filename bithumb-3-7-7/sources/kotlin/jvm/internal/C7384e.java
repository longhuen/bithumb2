package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7384e extends kotlin.collections.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final double[] f140416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140417b;

    public C7384e(@NotNull double[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140416a = array;
    }

    @Override // kotlin.collections.Q
    public double b() {
        try {
            double[] dArr = this.f140416a;
            int i7 = this.f140417b;
            this.f140417b = i7 + 1;
            return dArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140417b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140417b < this.f140416a.length;
    }
}
