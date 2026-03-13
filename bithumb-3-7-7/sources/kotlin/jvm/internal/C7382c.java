package kotlin.jvm.internal;

import java.util.NoSuchElementException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C7382c extends kotlin.collections.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final byte[] f140412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f140413b;

    public C7382c(@NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        this.f140412a = array;
    }

    @Override // kotlin.collections.D
    public byte c() {
        try {
            byte[] bArr = this.f140412a;
            int i7 = this.f140413b;
            this.f140413b = i7 + 1;
            return bArr[i7];
        } catch (ArrayIndexOutOfBoundsException e7) {
            this.f140413b--;
            throw new NoSuchElementException(e7.getMessage());
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f140413b < this.f140412a.length;
    }
}
