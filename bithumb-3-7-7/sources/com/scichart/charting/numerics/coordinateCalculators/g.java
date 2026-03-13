package com.scichart.charting.numerics.coordinateCalculators;

/* JADX INFO: loaded from: classes5.dex */
abstract class g extends b implements f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final double f123928h;

    g(int i7, double d7, double d8, boolean z7, boolean z8, boolean z9, int i8, double d9) {
        super(i7, d7, d8, z7, z8, z9, i8);
        this.f123928h = d9;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final boolean b2() {
        return false;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final boolean e2() {
        return true;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.f
    public final double m1() {
        return this.f123928h;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.f
    public final double n1(double d7) {
        return com.scichart.core.utility.f.e(d7, this.f123928h);
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.f
    public final double o1(double d7) {
        return Math.pow(this.f123928h, d7);
    }
}
