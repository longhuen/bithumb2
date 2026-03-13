package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class p0 extends b0<short[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final short[] f140454d;

    public p0(int i7) {
        super(i7);
        this.f140454d = new short[i7];
    }

    public final void h(short s7) {
        short[] sArr = this.f140454d;
        int iB = b();
        e(iB + 1);
        sArr[iB] = s7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull short[] sArr) {
        Intrinsics.checkNotNullParameter(sArr, "<this>");
        return sArr.length;
    }

    @NotNull
    public final short[] j() {
        return g(this.f140454d, new short[f()]);
    }
}
