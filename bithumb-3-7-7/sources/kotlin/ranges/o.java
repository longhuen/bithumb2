package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class o implements q<Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f140605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f140606b;

    public o(double d7, double d8) {
        this.f140605a = d7;
        this.f140606b = d8;
    }

    private final boolean e(double d7, double d8) {
        return d7 <= d8;
    }

    public boolean a(double d7) {
        return d7 >= this.f140605a && d7 < this.f140606b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.q
    public /* bridge */ /* synthetic */ boolean b(Comparable comparable) {
        return a(((Number) comparable).doubleValue());
    }

    @Override // kotlin.ranges.q
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Double o() {
        return Double.valueOf(this.f140606b);
    }

    @Override // kotlin.ranges.q
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Double getStart() {
        return Double.valueOf(this.f140605a);
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof o) {
            if (!isEmpty() || !((o) obj).isEmpty()) {
                o oVar = (o) obj;
                if (this.f140605a != oVar.f140605a || this.f140606b != oVar.f140606b) {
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
        return (com.appsflyer.a.a(this.f140605a) * 31) + com.appsflyer.a.a(this.f140606b);
    }

    @Override // kotlin.ranges.q
    public boolean isEmpty() {
        return this.f140605a >= this.f140606b;
    }

    @NotNull
    public String toString() {
        return this.f140605a + "..<" + this.f140606b;
    }
}
