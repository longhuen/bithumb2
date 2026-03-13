package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class d implements f<Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f140579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f140580b;

    public d(double d7, double d8) {
        this.f140579a = d7;
        this.f140580b = d8;
    }

    public boolean a(double d7) {
        return d7 >= this.f140579a && d7 <= this.f140580b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.f, kotlin.ranges.g
    public /* bridge */ /* synthetic */ boolean b(Comparable comparable) {
        return a(((Number) comparable).doubleValue());
    }

    @Override // kotlin.ranges.g
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Double j() {
        return Double.valueOf(this.f140580b);
    }

    @Override // kotlin.ranges.g
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Double getStart() {
        return Double.valueOf(this.f140579a);
    }

    public boolean e(double d7, double d8) {
        return d7 <= d8;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.f140579a != dVar.f140579a || this.f140580b != dVar.f140580b) {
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
        return (com.appsflyer.a.a(this.f140579a) * 31) + com.appsflyer.a.a(this.f140580b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ boolean i(Comparable comparable, Comparable comparable2) {
        return e(((Number) comparable).doubleValue(), ((Number) comparable2).doubleValue());
    }

    @Override // kotlin.ranges.f, kotlin.ranges.g
    public boolean isEmpty() {
        return this.f140579a > this.f140580b;
    }

    @NotNull
    public String toString() {
        return this.f140579a + ".." + this.f140580b;
    }
}
