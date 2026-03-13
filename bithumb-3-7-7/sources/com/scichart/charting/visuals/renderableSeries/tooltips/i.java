package com.scichart.charting.visuals.renderableSeries.tooltips;

import com.scichart.core.framework.InterfaceC6829b;
import com.scichart.core.framework.InterfaceC6830c;

/* JADX INFO: loaded from: classes5.dex */
public interface i extends com.scichart.charting.visuals.s, InterfaceC6829b, InterfaceC6830c {
    void invalidate();

    void requestLayout();

    void setTooltipBackgroundColor(int i7);

    void setTooltipStroke(int i7);

    void setTooltipTextColor(int i7);
}
