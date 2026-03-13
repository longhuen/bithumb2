package com.scichart.charting.visuals.renderableSeries.hitTest;

import com.scichart.charting.visuals.renderableSeries.Q;
import com.scichart.core.framework.InterfaceC6830c;

/* JADX INFO: loaded from: classes5.dex */
public abstract class f0<T extends com.scichart.charting.visuals.renderableSeries.Q> implements InterfaceC6830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f125144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f125145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f125146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f125147d = false;

    protected f0(T t7) {
        this.f125144a = t7;
    }

    public final boolean a() {
        return this.f125144a.La();
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f125145b = 0;
        this.f125146c = null;
        this.f125147d = false;
    }
}
