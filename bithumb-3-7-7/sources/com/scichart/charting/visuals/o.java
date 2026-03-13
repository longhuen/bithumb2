package com.scichart.charting.visuals;

/* JADX INFO: loaded from: classes5.dex */
public interface o extends k, com.scichart.core.utility.touch.c, com.scichart.core.framework.m, D4.b {
    void dc(x xVar);

    com.scichart.charting.model.h getChartModifiers();

    float getHoleRadius();

    B4.e getHoleRadiusSizingMode();

    com.scichart.charting.model.i getRenderableSeries();

    com.scichart.charting.model.i getSelectedRenderableSeries();

    float getSeriesSpacing();

    B4.e getSeriesSpacingMode();

    @Override // com.scichart.charting.visuals.k
    int getTheme();

    void j1();

    void setHoleRadius(float f7);

    void setHoleRadiusSizingMode(B4.e eVar);

    void setRenderedListener(r rVar);

    void setSeriesSpacing(float f7);

    void setSeriesSpacingMode(B4.e eVar);
}
