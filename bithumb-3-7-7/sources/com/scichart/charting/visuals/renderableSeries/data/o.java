package com.scichart.charting.visuals.renderableSeries.data;

import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o extends n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList<q> f125009c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f125010d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f125011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f125012f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f125013g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f125014h;

    @Override // com.scichart.charting.visuals.renderableSeries.data.h
    public int F9() {
        return this.f125009c.size();
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.n, com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        super.clear();
        this.f125009c.clear();
        this.f125010d.set(Float.NaN, Float.NaN);
        this.f125011e = Float.NaN;
        this.f125012f = Float.NaN;
        this.f125013g = Float.NaN;
        this.f125014h = Float.NaN;
    }

    @Override // com.scichart.charting.visuals.renderableSeries.data.n, com.scichart.core.framework.InterfaceC6832e
    public void h() {
        super.h();
        this.f125009c.clear();
        this.f125009c.trimToSize();
    }
}
