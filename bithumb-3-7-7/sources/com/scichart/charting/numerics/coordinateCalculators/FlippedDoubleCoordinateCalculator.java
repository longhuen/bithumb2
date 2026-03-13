package com.scichart.charting.numerics.coordinateCalculators;

/* JADX INFO: loaded from: classes5.dex */
class FlippedDoubleCoordinateCalculator extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f123910h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f123911i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final double f123912j;

    public FlippedDoubleCoordinateCalculator(int i7, double d7, double d8, boolean z7, boolean z8, boolean z9, int i8) {
        super(i7, d7, d8, z8, z7, z9, i8);
        double d9 = d8 - d7;
        int i9 = i7 - 1;
        this.f123910h = i9;
        this.f123911i = i9 / ((float) d9);
        this.f123912j = d9 / ((double) i9);
    }

    private static native void nativeGetCoordinates(double[] dArr, float[] fArr, int i7, double d7, int i8, int i9, float f7);

    private static native void nativeGetDataValues(float[] fArr, double[] dArr, int i7, double d7, int i8, double d8);

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final double U1(float f7) {
        return (((double) (f7 - this.f123922g)) * this.f123912j) + this.f123917b;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.b, com.scichart.charting.numerics.coordinateCalculators.e
    public final void Z1(float[] fArr, double[] dArr, int i7) {
        nativeGetDataValues(fArr, dArr, i7, this.f123917b, this.f123922g, this.f123912j);
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public boolean b2() {
        return false;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.b, com.scichart.charting.numerics.coordinateCalculators.e
    public final void d2(double[] dArr, float[] fArr, int i7) {
        nativeGetCoordinates(dArr, fArr, i7, this.f123918c, this.f123922g, this.f123910h, this.f123911i);
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public boolean e2() {
        return false;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final float f2(double d7) {
        return (this.f123910h - (((float) (this.f123918c - d7)) * this.f123911i)) + this.f123922g;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FlippedDoubleCoordinateCalculator(int i7, double d7, double d8, int i8, B4.c cVar) {
        B4.c cVar2 = B4.c.XDirection;
        this(i7, d7, d8, cVar == cVar2, cVar == cVar2, true, i8);
    }
}
