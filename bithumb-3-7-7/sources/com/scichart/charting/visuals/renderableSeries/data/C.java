package com.scichart.charting.visuals.renderableSeries.data;

import com.scichart.core.model.DoubleValues;
import com.scichart.core.model.FloatValues;

/* JADX INFO: loaded from: classes5.dex */
public class C extends B {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final DoubleValues f124971m = new DoubleValues();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final FloatValues f124972n = new FloatValues();

    @Override // com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r
    protected void L(int i7) {
        super.L(i7);
        this.f124972n.setSize(i7);
        this.f125024c.d2(this.f124971m.getItemsArray(), this.f124972n.getItemsArray(), i7);
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r, com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        super.clear();
        this.f124971m.clear();
        this.f124972n.clear();
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r, com.scichart.core.framework.InterfaceC6832e
    public void h() {
        super.h();
        this.f124971m.disposeItems();
        this.f124972n.disposeItems();
    }
}
