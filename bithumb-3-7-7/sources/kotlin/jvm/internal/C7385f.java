package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7385f extends kotlin.collections.W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final float[] f140418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140419b;

    public C7385f(@NotNull float[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140418a = array;
    }

    @Override // kotlin.collections.W
    public float b() {
        try {
            float[] fArr = this.f140418a;
            int i7 = this.f140419b;
            this.f140419b = i7 + 1;
            return fArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140419b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140419b < this.f140418a.length;
    }
}
