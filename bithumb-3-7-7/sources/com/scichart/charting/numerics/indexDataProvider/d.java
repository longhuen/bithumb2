package com.scichart.charting.numerics.indexDataProvider;

/* JADX INFO: loaded from: classes5.dex */
final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e f123959a = new d();

    private d() {
    }

    @Override // com.scichart.charting.numerics.indexDataProvider.e
    public void a(double[] dArr, float[] fArr, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            fArr[i8] = (float) dArr[i8];
        }
    }

    @Override // com.scichart.charting.numerics.indexDataProvider.e
    public double b(double d7) {
        return d7;
    }

    @Override // com.scichart.charting.numerics.indexDataProvider.e
    public void c(double[] dArr, double[] dArr2, int i7) {
        if (i7 >= 0) {
            System.arraycopy(dArr, 0, dArr2, 0, i7);
        }
    }

    @Override // com.scichart.charting.numerics.indexDataProvider.e
    public double d(double d7) {
        return d7;
    }
}
