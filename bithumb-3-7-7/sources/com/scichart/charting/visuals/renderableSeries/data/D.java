package com.scichart.charting.visuals.renderableSeries.data;

import com.scichart.core.model.DoubleValues;
import com.scichart.core.model.FloatValues;

/* JADX INFO: loaded from: classes5.dex */
public class D extends C {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final DoubleValues f124973o = new DoubleValues();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final FloatValues f124974p = new FloatValues();

    @Override // com.scichart.charting.visuals.renderableSeries.data.C, com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r
    protected void L(int i7) {
        super.L(i7);
        this.f124974p.setSize(i7);
        this.f125024c.d2(this.f124973o.getItemsArray(), this.f124974p.getItemsArray(), i7);
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.C, com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r, com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        super.clear();
        this.f124973o.clear();
        this.f124974p.clear();
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.C, com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r, com.scichart.core.framework.InterfaceC6832e
    public void h() {
        super.h();
        this.f124973o.disposeItems();
        this.f124974p.disposeItems();
    }
}
