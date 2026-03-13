package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7402x extends b0<double[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final double[] f140504d;

    public C7402x(int i7) {
        super(i7);
        this.f140504d = new double[i7];
    }

    public final void h(double d7) {
        double[] dArr = this.f140504d;
        int iB = b();
        e(iB + 1);
        dArr[iB] = d7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull double[] dArr) {
        Intrinsics.checkNotNullParameter(dArr, "<this>");
        return dArr.length;
    }

    @NotNull
    public final double[] j() {
        return g(this.f140504d, new double[f()]);
    }
}
