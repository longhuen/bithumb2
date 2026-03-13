package com.scichart.data.numerics.math;

/* JADX INFO: loaded from: classes5.dex */
final class d implements f<Float> {
    d() {
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Float a(Float f7, int i7) {
        return Float.valueOf(f7.floatValue() * i7);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Float l(Float f7, Float f8) {
        return Float.valueOf(f7.floatValue() - f8.floatValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double e(Float f7) {
        return f7.doubleValue();
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Float m(Float f7, Float f8) {
        return Float.valueOf(f7.floatValue() + f8.floatValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compare(Float f7, Float f8) {
        return f7.compareTo(f8);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Float f(Float f7) {
        return Float.valueOf(f7.floatValue() - 1.0f);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Float k(double d7) {
        if (com.scichart.core.utility.b.d(d7)) {
            return Float.valueOf((float) d7);
        }
        return null;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float n() {
        return Float.valueOf(Float.MAX_VALUE);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Float h() {
        return Float.valueOf(-3.4028235E38f);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Float c() {
        return Float.valueOf(0.0f);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Float d(Float f7) {
        return Float.valueOf(f7.floatValue() + 1.0f);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean j(Float f7) {
        return Float.isNaN(f7.floatValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Float i(Float f7, Float f8) {
        return j(f7) ? f8 : (!j(f8) && f7.floatValue() <= f8.floatValue()) ? f8 : f7;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Float g(Float f7, Float f8) {
        return j(f7) ? f8 : (!j(f8) && f7.floatValue() >= f8.floatValue()) ? f8 : f7;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Float b(Float f7, double d7) {
        return Float.valueOf((float) (((double) f7.floatValue()) * d7));
    }
}
