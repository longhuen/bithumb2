package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7381b extends kotlin.collections.C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final boolean[] f140407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140408b;

    public C7381b(@NotNull boolean[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140407a = array;
    }

    @Override // kotlin.collections.C
    public boolean b() {
        try {
            boolean[] zArr = this.f140407a;
            int i7 = this.f140408b;
            this.f140408b = i7 + 1;
            return zArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140408b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140408b < this.f140407a.length;
    }
}
