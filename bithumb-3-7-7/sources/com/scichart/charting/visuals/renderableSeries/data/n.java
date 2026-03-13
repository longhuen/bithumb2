package com.scichart.charting.visuals.renderableSeries.data;

import com.scichart.core.framework.AbstractC6828a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class n extends AbstractC6828a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.scichart.charting.utility.h f125007a = new com.scichart.charting.utility.m();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125008b;

    @Override // com.scichart.charting.visuals.renderableSeries.data.h
    public void M6() {
        this.f125008b = F9() > 0;
    }

    public void clear() {
        this.f125008b = false;
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.h
    public final com.scichart.charting.utility.h getLock() {
        return this.f125007a;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        this.f125008b = false;
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.h
    public void qc() {
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.h
    public boolean r0() {
        return this.f125008b;
    }
}
