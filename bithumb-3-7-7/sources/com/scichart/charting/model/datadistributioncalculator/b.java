package com.scichart.charting.model.datadistributioncalculator;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b<TX extends Comparable<TX>, TY extends Comparable<TY>> implements f<TX, TY> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f123618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f123619b;

    @Override // com.scichart.data.model.e
    public final boolean E4() {
        return this.f123619b;
    }

    @Override // com.scichart.charting.model.datadistributioncalculator.f
    public void clear() {
        this.f123618a = true;
        this.f123619b = true;
    }

    @Override // com.scichart.data.model.e
    public final boolean o0() {
        return this.f123618a;
    }
}
