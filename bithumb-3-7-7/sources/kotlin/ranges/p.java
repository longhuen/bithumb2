package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class p implements q<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f140607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f140608b;

    public p(float f7, float f8) {
        this.f140607a = f7;
        this.f140608b = f8;
    }

    private final boolean e(float f7, float f8) {
        return f7 <= f8;
    }

    public boolean a(float f7) {
        return f7 >= this.f140607a && f7 < this.f140608b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.q
    public /* bridge */ /* synthetic */ boolean b(Comparable comparable) {
        return a(((Number) comparable).floatValue());
    }

    @Override // kotlin.ranges.q
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Float o() {
        return Float.valueOf(this.f140608b);
    }

    @Override // kotlin.ranges.q
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float getStart() {
        return Float.valueOf(this.f140607a);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof p) {
            if (!isEmpty() || !((p) obj).isEmpty()) {
                p pVar = (p) obj;
                if (this.f140607a != pVar.f140607a || this.f140608b != pVar.f140608b) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (Float.floatToIntBits(this.f140607a) * 31) + Float.floatToIntBits(this.f140608b);
    }

    @Override // kotlin.ranges.q
    public boolean isEmpty() {
        return this.f140607a >= this.f140608b;
    }

    @NotNull
    public String toString() {
        return this.f140607a + "..<" + this.f140608b;
    }
}
