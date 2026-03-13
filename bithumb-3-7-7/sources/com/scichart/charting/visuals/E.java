package com.scichart.charting.visuals;

import android.content.Context;
import android.widget.TextView;

/* JADX INFO: loaded from: classes5.dex */
public abstract class E extends TextView implements s {
    public E(Context context) {
        super(context);
    }

    @Override // com.scichart.charting.visuals.s
    public void a(com.scichart.core.framework.m mVar) {
        mVar.M2(this);
    }

    @Override // com.scichart.charting.visuals.s
    public void d(com.scichart.core.framework.m mVar) {
        mVar.ka(this);
    }
}
