package com.scichart.charting.visuals.renderableSeries.hitTest;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes5.dex */
public class a0 implements InterfaceC6808y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f125121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f125122b = new PointF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f125123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f125124d;

    public void a(float f7, float f8, int i7) {
        this.f125122b.set(f7, f8);
        this.f125124d = i7;
        this.f125121a = i7 == -1;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f125121a = true;
        this.f125122b.set(Float.NaN, Float.NaN);
        this.f125124d = -1;
        this.f125123c = false;
    }

    @Override // com.scichart.charting.visuals.renderableSeries.hitTest.InterfaceC6808y
    public boolean isEmpty() {
        return this.f125121a;
    }
}
