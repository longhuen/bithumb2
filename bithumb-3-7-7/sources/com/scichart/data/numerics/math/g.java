package com.scichart.data.numerics.math;

/* JADX INFO: loaded from: classes5.dex */
final class g implements f<Integer> {
    g() {
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Integer a(Integer num, int i7) {
        return Integer.valueOf(num.intValue() * i7);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Integer l(Integer num, Integer num2) {
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double e(Integer num) {
        return num.doubleValue();
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer m(Integer num, Integer num2) {
        return Integer.valueOf(num.intValue() + num2.intValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compare(Integer num, Integer num2) {
        return num.compareTo(num2);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Integer f(Integer num) {
        return Integer.valueOf(num.intValue() - 1);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Integer k(double d7) {
        if (com.scichart.core.utility.b.e(d7)) {
            return Integer.valueOf((int) Math.round(d7));
        }
        return null;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer n() {
        return Integer.MAX_VALUE;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Integer h() {
        return Integer.MIN_VALUE;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Integer c() {
        return 0;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Integer d(Integer num) {
        return Integer.valueOf(num.intValue() + 1);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean j(Integer num) {
        return false;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Integer i(Integer num, Integer num2) {
        return num.intValue() > num2.intValue() ? num : num2;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Integer g(Integer num, Integer num2) {
        return num.intValue() < num2.intValue() ? num : num2;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Integer b(Integer num, double d7) {
        return Integer.valueOf((int) (num.doubleValue() * d7));
    }
}
