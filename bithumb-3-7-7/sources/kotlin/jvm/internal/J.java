package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class J extends b0<int[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final int[] f140391d;

    public J(int i7) {
        super(i7);
        this.f140391d = new int[i7];
    }

    public final void h(int i7) {
        int[] iArr = this.f140391d;
        int iB = b();
        e(iB + 1);
        iArr[iB] = i7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return iArr.length;
    }

    @NotNull
    public final int[] j() {
        return g(this.f140391d, new int[f()]);
    }
}
