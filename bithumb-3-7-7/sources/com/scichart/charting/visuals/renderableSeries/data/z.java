package com.scichart.charting.visuals.renderableSeries.data;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.scichart.core.model.DoubleValues;
import com.scichart.core.model.FloatValues;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class z extends C {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f125050o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final DoubleValues f125051p = new DoubleValues();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final FloatValues f125052q = new FloatValues();

    @Override // com.scichart.charting.visuals.renderableSeries.data.C, com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r
    protected void L(int i7) {
    }

    public void O() {
        if (r0()) {
            int iJb = jb();
            super.L(iJb);
            if (this.f125051p.size() == 0) {
                this.f125051p.setSize(iJb);
                Arrays.fill(this.f125051p.getItemsArray(), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            }
            this.f125052q.setSize(iJb);
            float[] itemsArray = this.f125052q.getItemsArray();
            this.f125024c.d2(this.f125051p.getItemsArray(), itemsArray, iJb);
            for (int i7 = 0; i7 < iJb; i7++) {
                itemsArray[i7] = itemsArray[i7] - this.f125050o;
            }
        }
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.C, com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r, com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        super.clear();
        this.f125052q.clear();
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.C, com.scichart.charting.visuals.renderableSeries.data.B, com.scichart.charting.visuals.renderableSeries.data.r, com.scichart.core.framework.InterfaceC6832e
    public void h() {
        super.h();
        this.f125052q.disposeItems();
    }
}
