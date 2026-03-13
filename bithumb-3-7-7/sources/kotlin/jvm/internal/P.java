package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class P extends b0<long[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final long[] f140397d;

    public P(int i7) {
        super(i7);
        this.f140397d = new long[i7];
    }

    public final void h(long j7) {
        long[] jArr = this.f140397d;
        int iB = b();
        e(iB + 1);
        jArr[iB] = j7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull long[] jArr) {
        Intrinsics.checkNotNullParameter(jArr, "<this>");
        return jArr.length;
    }

    @NotNull
    public final long[] j() {
        return g(this.f140397d, new long[f()]);
    }
}
