package kotlin.jvm.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: kotlin.jvm.internal.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C7397s extends b0<char[]> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final char[] f140468d;

    public C7397s(int i7) {
        super(i7);
        this.f140468d = new char[i7];
    }

    public final void h(char c7) {
        char[] cArr = this.f140468d;
        int iB = b();
        e(iB + 1);
        cArr[iB] = c7;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.b0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public int c(@NotNull char[] cArr) {
        Intrinsics.checkNotNullParameter(cArr, "<this>");
        return cArr.length;
    }

    @NotNull
    public final char[] j() {
        return g(this.f140468d, new char[f()]);
    }
}
