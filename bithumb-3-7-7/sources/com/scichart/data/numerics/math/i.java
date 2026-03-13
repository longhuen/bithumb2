package com.scichart.data.numerics.math;

import kotlin.jvm.internal.o0;

/* JADX INFO: loaded from: classes5.dex */
final class i implements f<Short> {
    i() {
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Short a(Short sh, int i7) {
        return Short.valueOf((short) (sh.shortValue() * i7));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Short l(Short sh, Short sh2) {
        return Short.valueOf((short) (sh.shortValue() - sh2.shortValue()));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double e(Short sh) {
        return sh.doubleValue();
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Short m(Short sh, Short sh2) {
        return Short.valueOf((short) (sh.shortValue() + sh2.shortValue()));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compare(Short sh, Short sh2) {
        return sh.compareTo(sh2);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Short f(Short sh) {
        return Short.valueOf((short) (sh.shortValue() - 1));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Short k(double d7) {
        if (com.scichart.core.utility.b.g(d7)) {
            return Short.valueOf((short) Math.round(d7));
        }
        return null;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Short n() {
        return Short.valueOf(o0.f140450c);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Short h() {
        return Short.valueOf(o0.f140449b);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Short c() {
        return (short) 0;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Short d(Short sh) {
        return Short.valueOf((short) (sh.shortValue() + 1));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean j(Short sh) {
        return false;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Short i(Short sh, Short sh2) {
        return sh.shortValue() > sh2.shortValue() ? sh : sh2;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Short g(Short sh, Short sh2) {
        return sh.shortValue() < sh2.shortValue() ? sh : sh2;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Short b(Short sh, double d7) {
        return Short.valueOf((short) (((double) sh.shortValue()) * d7));
    }
}
