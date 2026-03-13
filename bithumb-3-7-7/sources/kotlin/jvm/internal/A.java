package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class A extends b0<float[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final float[] f140384d;

    public A(int i7) {
        super(i7);
        this.f140384d = new float[i7];
    }

    public final void h(float f7) {
        float[] fArr = this.f140384d;
        int iB = b();
        e(iB + 1);
        fArr[iB] = f7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<this>");
        return fArr.length;
    }

    @NotNull
    public final float[] j() {
        return g(this.f140384d, new float[f()]);
    }
}
