package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7393n extends b0<boolean[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final boolean[] f140442d;

    public C7393n(int i7) {
        super(i7);
        this.f140442d = new boolean[i7];
    }

    public final void h(boolean z7) {
        boolean[] zArr = this.f140442d;
        int iB = b();
        e(iB + 1);
        zArr[iB] = z7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "<this>");
        return zArr.length;
    }

    @NotNull
    public final boolean[] j() {
        return g(this.f140442d, new boolean[f()]);
    }
}
