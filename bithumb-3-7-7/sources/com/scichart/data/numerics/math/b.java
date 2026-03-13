package com.scichart.data.numerics.math;

import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
final class b implements f<Date> {
    b() {
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public Date a(Date date, int i7) {
        return new Date(date.getTime() * ((long) i7));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public Date l(Date date, Date date2) {
        return new Date(date.getTime() - date2.getTime());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public double e(Date date) {
        return date.getTime();
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Date m(Date date, Date date2) {
        return new Date(date.getTime() + date2.getTime());
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public int compare(Date date, Date date2) {
        return date.compareTo(date2);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Date f(Date date) {
        return new Date(date.getTime() - 1);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Date k(double d7) {
        return Double.isNaN(d7) ? com.scichart.core.utility.d.f125554k : new Date(Math.round(d7));
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public Date n() {
        return com.scichart.core.utility.d.f125554k;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public Date h() {
        return com.scichart.core.utility.d.f125553j;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public Date c() {
        return com.scichart.core.utility.d.f125553j;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public Date d(Date date) {
        return new Date(date.getTime() + 1);
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public boolean j(Date date) {
        return false;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public Date i(Date date, Date date2) {
        return date.getTime() > date2.getTime() ? date : date2;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Date g(Date date, Date date2) {
        return date.getTime() < date2.getTime() ? date : date2;
    }

    @Override // com.scichart.data.numerics.math.f
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public Date b(Date date, double d7) {
        return new Date((long) (date.getTime() * d7));
    }
}
