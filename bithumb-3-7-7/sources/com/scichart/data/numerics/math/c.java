package com.scichart.data.numerics.math;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes5.dex */
final class c implements f<Double> {
    c() {
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Double a(Double d7, int i7) {
        return Double.valueOf(d7.doubleValue() * ((double) i7));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Double l(Double d7, Double d8) {
        return Double.valueOf(d7.doubleValue() - d8.doubleValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double e(Double d7) {
        return d7.doubleValue();
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Double m(Double d7, Double d8) {
        return Double.valueOf(d7.doubleValue() + d8.doubleValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compare(Double d7, Double d8) {
        return d7.compareTo(d8);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Double f(Double d7) {
        return Double.valueOf(d7.doubleValue() - 1.0d);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Double k(double d7) {
        return Double.valueOf(d7);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Double n() {
        return Double.valueOf(Double.MAX_VALUE);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Double h() {
        return Double.valueOf(-1.7976931348623157E308d);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Double c() {
        return Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Double d(Double d7) {
        return Double.valueOf(d7.doubleValue() + 1.0d);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean j(Double d7) {
        return Double.isNaN(d7.doubleValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Double i(Double d7, Double d8) {
        return Double.isNaN(d7.doubleValue()) ? d8 : (!Double.isNaN(d8.doubleValue()) && d7.doubleValue() <= d8.doubleValue()) ? d8 : d7;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Double g(Double d7, Double d8) {
        return j(d7) ? d8 : (!j(d8) && d7.doubleValue() >= d8.doubleValue()) ? d8 : d7;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Double b(Double d7, double d8) {
        return Double.valueOf(d7.doubleValue() * d8);
    }
}
