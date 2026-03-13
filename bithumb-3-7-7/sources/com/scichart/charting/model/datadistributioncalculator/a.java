package com.scichart.charting.model.datadistributioncalculator;

import java.lang.Comparable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a<TX extends Comparable<TX>> implements e<TX> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f123616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f123617b;

    @Override // com.scichart.data.model.e
    public final boolean E4() {
        return this.f123617b;
    }

    @Override // com.scichart.charting.model.datadistributioncalculator.e
    public void clear() {
        this.f123616a = true;
        this.f123617b = true;
    }

    @Override // com.scichart.data.model.e
    public final boolean o0() {
        return this.f123616a;
    }

    @Override // com.scichart.charting.model.datadistributioncalculator.e
    public void s4() {
        this.f123617b = false;
    }
}
