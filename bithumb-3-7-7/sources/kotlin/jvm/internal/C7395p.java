package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7395p extends b0<byte[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final byte[] f140453d;

    public C7395p(int i7) {
        super(i7);
        this.f140453d = new byte[i7];
    }

    public final void h(byte b7) {
        byte[] bArr = this.f140453d;
        int iB = b();
        e(iB + 1);
        bArr[iB] = b7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return bArr.length;
    }

    @NotNull
    public final byte[] j() {
        return g(this.f140453d, new byte[f()]);
    }
}
