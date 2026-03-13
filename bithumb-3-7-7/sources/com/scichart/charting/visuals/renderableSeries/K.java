package com.scichart.charting.visuals.renderableSeries;

import android.graphics.Canvas;
import android.graphics.PointF;
import com.scichart.charting.visuals.renderableSeries.data.h;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface K<TRenderPassData extends com.scichart.charting.visuals.renderableSeries.data.h> {
    void b(List<com.scichart.charting.visuals.renderableSeries.data.q> list, PointF pointF, float f7, float f8);

    void c(Canvas canvas, TRenderPassData trenderpassdata);

    void e();
}
