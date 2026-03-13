package com.scichart.charting.numerics.deltaCalculators;

/* JADX INFO: loaded from: classes5.dex */
public abstract class k implements e {
    @Override // com.scichart.charting.numerics.deltaCalculators.e
    public d<Double> a(Comparable<?> comparable, Comparable<?> comparable2, int i7, int i8) {
        double dX = com.scichart.core.utility.b.x(comparable);
        double dX2 = com.scichart.core.utility.b.x(comparable2);
        com.scichart.core.utility.g.b(dX);
        com.scichart.core.utility.g.b(dX2);
        return b(dX, dX2, i7, i8);
    }

    protected abstract d<Double> b(double d7, double d8, int i7, int i8);
}
