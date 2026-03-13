package kotlin.ranges;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class e implements f<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f140581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f140582b;

    public e(float f7, float f8) {
        this.f140581a = f7;
        this.f140582b = f8;
    }

    public boolean a(float f7) {
        return f7 >= this.f140581a && f7 <= this.f140582b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.f, kotlin.ranges.g
    public /* bridge */ /* synthetic */ boolean b(Comparable comparable) {
        return a(((Number) comparable).floatValue());
    }

    @Override // kotlin.ranges.g
    @NotNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Float j() {
        return Float.valueOf(this.f140582b);
    }

    @Override // kotlin.ranges.g
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float getStart() {
        return Float.valueOf(this.f140581a);
    }

    public boolean e(float f7, float f8) {
        return f7 <= f8;
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof e) {
            if (!isEmpty() || !((e) obj).isEmpty()) {
                e eVar = (e) obj;
                if (this.f140581a != eVar.f140581a || this.f140582b != eVar.f140582b) {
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
        return (Float.floatToIntBits(this.f140581a) * 31) + Float.floatToIntBits(this.f140582b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.ranges.f
    public /* bridge */ /* synthetic */ boolean i(Comparable comparable, Comparable comparable2) {
        return e(((Number) comparable).floatValue(), ((Number) comparable2).floatValue());
    }

    @Override // kotlin.ranges.f, kotlin.ranges.g
    public boolean isEmpty() {
        return this.f140581a > this.f140582b;
    }

    @NotNull
    public String toString() {
        return this.f140581a + ".." + this.f140582b;
    }
}
