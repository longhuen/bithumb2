package com.scichart.charting.numerics.coordinateCalculators;

/* JADX INFO: loaded from: classes5.dex */
final class IndexCoordinateCalculator extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.scichart.charting.numerics.indexDataProvider.e f123913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f123914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f123915j;

    protected IndexCoordinateCalculator(com.scichart.charting.numerics.indexDataProvider.e eVar, int i7, double d7, double d8, boolean z7, int i8) {
        super(i7, d7, d8, z7, true, false, i8);
        this.f123913h = eVar;
        double d9 = eVar.d(d7);
        float fD = (float) (((double) (i7 - 1)) / (eVar.d(d8) - d9));
        this.f123914i = fD;
        this.f123915j = (float) ((-d9) * ((double) fD));
    }

    private static native void nativeGetCoordinatesFromIndices(float[] fArr, float[] fArr2, int i7, float f7, int i8, float f8);

    private static native void nativeGetIndicesFromCoordinates(float[] fArr, double[] dArr, int i7, float f7, int i8, float f8);

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public double U1(float f7) {
        return this.f123913h.b(((f7 - this.f123922g) - this.f123915j) / this.f123914i);
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.b, com.scichart.charting.numerics.coordinateCalculators.e
    public void X1(com.scichart.data.model.h hVar, float f7) {
        hVar.ra(U1(f2(hVar.T1()) - f7), U1(f2(hVar.O1()) - f7));
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.b, com.scichart.charting.numerics.coordinateCalculators.e
    public final void Z1(float[] fArr, double[] dArr, int i7) {
        nativeGetIndicesFromCoordinates(fArr, dArr, i7, this.f123915j, this.f123922g, this.f123914i);
        this.f123913h.c(dArr, dArr, i7);
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public boolean b2() {
        return false;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.b, com.scichart.charting.numerics.coordinateCalculators.e
    public final void d2(double[] dArr, float[] fArr, int i7) {
        this.f123913h.a(dArr, fArr, i7);
        nativeGetCoordinatesFromIndices(fArr, fArr, i7, this.f123915j, this.f123922g, this.f123914i);
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public boolean e2() {
        return false;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public float f2(double d7) {
        return this.f123915j + ((float) (this.f123913h.d(d7) * ((double) this.f123914i))) + this.f123922g;
    }
}
