package com.scichart.charting.visuals.legend;

import B4.d;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c implements h {
    @Override // com.scichart.charting.visuals.legend.h
    public final g a(ViewGroup viewGroup) {
        return b(c(viewGroup));
    }

    protected abstract i b(View view);

    protected View c(ViewGroup viewGroup) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(d.e.f4633d, (ViewGroup) null);
    }
}
