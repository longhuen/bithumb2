package com.scichart.data.numerics.math;

/* JADX INFO: loaded from: classes5.dex */
final class h implements f<Long> {
    h() {
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Long a(Long l7, int i7) {
        return Long.valueOf(l7.longValue() * ((long) i7));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Long l(Long l7, Long l8) {
        return Long.valueOf(l7.longValue() - l8.longValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double e(Long l7) {
        return l7.doubleValue();
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long m(Long l7, Long l8) {
        return Long.valueOf(l7.longValue() + l8.longValue());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compare(Long l7, Long l8) {
        return l7.compareTo(l8);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Long f(Long l7) {
        return Long.valueOf(l7.longValue() - 1);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Long k(double d7) {
        if (com.scichart.core.utility.b.f(d7)) {
            return Long.valueOf(Math.round(d7));
        }
        return null;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Long n() {
        return Long.MAX_VALUE;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Long h() {
        return Long.MIN_VALUE;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Long c() {
        return 0L;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Long d(Long l7) {
        return Long.valueOf(l7.longValue() + 1);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean j(Long l7) {
        return false;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Long i(Long l7, Long l8) {
        return l7.longValue() > l8.longValue() ? l7 : l8;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Long g(Long l7, Long l8) {
        return l7.longValue() < l8.longValue() ? l7 : l8;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Long b(Long l7, double d7) {
        return Long.valueOf((long) (l7.longValue() * d7));
    }
}
