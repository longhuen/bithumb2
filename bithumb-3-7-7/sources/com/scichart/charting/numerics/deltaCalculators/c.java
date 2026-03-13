package com.scichart.charting.numerics.deltaCalculators;

import com.scichart.data.model.SciListUtil;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long[] f123935a = {com.scichart.core.utility.c.e(1.0d), com.scichart.core.utility.c.e(2.0d), com.scichart.core.utility.c.e(5.0d), com.scichart.core.utility.c.e(10.0d), com.scichart.core.utility.c.e(30.0d), com.scichart.core.utility.c.c(1.0d), com.scichart.core.utility.c.c(2.0d), com.scichart.core.utility.c.c(5.0d), com.scichart.core.utility.c.c(10.0d), com.scichart.core.utility.c.c(30.0d), com.scichart.core.utility.c.b(1.0d), com.scichart.core.utility.c.b(2.0d), com.scichart.core.utility.c.b(4.0d), com.scichart.core.utility.c.a(1.0d), com.scichart.core.utility.c.a(2.0d), com.scichart.core.utility.c.a(7.0d), com.scichart.core.utility.c.a(14.0d), com.scichart.core.utility.c.d(1.0d), com.scichart.core.utility.c.d(3.0d), com.scichart.core.utility.c.d(6.0d), com.scichart.core.utility.c.g(1.0d), com.scichart.core.utility.c.g(2.0d), com.scichart.core.utility.c.g(5.0d), com.scichart.core.utility.c.g(10.0d)};

    private a b(long j7, long j8, int i7, int i8, boolean z7) {
        a aVarC = new i(j7, j8, i7, i8).c();
        if (z7) {
            aVarC.h1(Long.valueOf(com.scichart.core.utility.c.g(((Long) aVarC.L0()).longValue())), Long.valueOf(com.scichart.core.utility.c.g(((Long) aVarC.g1()).longValue())));
        }
        return aVarC;
    }

    private d d(long j7, long j8, int i7, int i8) {
        if (j7 >= j8) {
            return new a(0L, 0L);
        }
        long j9 = j8 - j7;
        long jF = f(i8, j9);
        return jF == 0 ? b(0L, j9 / com.scichart.core.utility.c.g(1.0d), i7, i8, true) : e(jF, j9, i7, i8);
    }

    private a e(long j7, long j8, int i7, int i8) {
        SciListUtil.b bVarW = SciListUtil.W();
        long[] jArr = f123935a;
        int iX = bVarW.X(jArr, 0, jArr.length, false, j7, L4.b.Exact) - 2;
        return iX >= 0 ? new a(Long.valueOf(jArr[iX]), Long.valueOf(j7)) : b(0L, j8, i7, i8, false);
    }

    private static long f(int i7, long j7) {
        for (long j8 : f123935a) {
            if (((long) i7) * j8 > j7) {
                return j8;
            }
        }
        return 0L;
    }

    @Override // com.scichart.charting.numerics.deltaCalculators.e
    public d<Long> a(Comparable<?> comparable, Comparable<?> comparable2, int i7, int i8) {
        return d(g(comparable), g(comparable2), i7, i8);
    }

    public d<Long> c(Comparable<?> comparable, Comparable<?> comparable2, int i7) {
        return a(comparable, comparable2, i7, 8);
    }

    protected abstract long g(Comparable<?> comparable);
}
