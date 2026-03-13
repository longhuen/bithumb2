package com.scichart.charting.numerics.coordinateCalculators;

import com.scichart.core.utility.n;
import com.scichart.core.utility.p;

/* JADX INFO: loaded from: classes5.dex */
abstract class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f123916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final double f123917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final double f123918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f123919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final boolean f123920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final boolean f123921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final int f123922g;

    static {
        try {
            n.b();
        } catch (UnsatisfiedLinkError unused) {
            p.b().f("CoordinateCalculator", "Native library failed to load", new Object[0]);
        }
    }

    protected b(int i7, double d7, double d8, boolean z7, boolean z8, boolean z9, int i8) {
        this.f123919d = z7;
        this.f123920e = z8;
        this.f123921f = z9;
        this.f123922g = i8;
        this.f123916a = i7;
        this.f123917b = d7;
        this.f123918c = d8;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final double O1() {
        return this.f123918c;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final double T1() {
        return this.f123917b;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final boolean V1() {
        return this.f123919d;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final int W1() {
        return this.f123922g;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public void X1(com.scichart.data.model.h hVar, float f7) {
        double dU1 = U1(f7) - U1(0.0f);
        if (this.f123920e) {
            dU1 = -dU1;
        }
        hVar.ra(hVar.T1() + dU1, hVar.O1() + dU1);
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final int Y1() {
        return this.f123916a;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public void Z1(float[] fArr, double[] dArr, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            dArr[i8] = U1(fArr[i8]);
        }
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final boolean a2() {
        return this.f123921f;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public final boolean c2() {
        return this.f123920e;
    }

    @Override // com.scichart.charting.numerics.coordinateCalculators.e
    public void d2(double[] dArr, float[] fArr, int i7) {
        for (int i8 = 0; i8 < i7; i8++) {
            fArr[i8] = f2(dArr[i8]);
        }
    }
}
