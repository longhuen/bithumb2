package com.scichart.charting.visuals.renderableSeries.hitTest;

import android.graphics.PointF;
import com.scichart.core.framework.InterfaceC6830c;

/* JADX INFO: renamed from: com.scichart.charting.visuals.renderableSeries.hitTest.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6804u implements InterfaceC6830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f125175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PointF f125176b = new PointF();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f125177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f125178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f125179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f125180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f125181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.scichart.charting.visuals.renderableSeries.P f125182h;

    public void a(float f7, float f8, float f9, int i7, int i8) {
        this.f125176b.set(f7, f8);
        this.f125177c = f9;
        this.f125178d = i7;
        this.f125179e = i8;
        this.f125175a = i7 == -1 && i8 == -1;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f125175a = true;
        this.f125176b.set(Float.NaN, Float.NaN);
        this.f125177c = Float.NaN;
        this.f125179e = -1;
        this.f125178d = -1;
        this.f125181g = false;
        this.f125180f = false;
        this.f125182h = null;
    }

    public final boolean isEmpty() {
        return this.f125175a;
    }
}
