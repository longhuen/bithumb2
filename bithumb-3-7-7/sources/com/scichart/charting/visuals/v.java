package com.scichart.charting.visuals;

import android.graphics.PointF;
import com.scichart.core.framework.InterfaceC6830c;

/* JADX INFO: loaded from: classes5.dex */
public class v implements InterfaceC6830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PointF f125393a = new PointF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f125394b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f125395c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f125396d;

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f125393a.set(Float.NaN, Float.NaN);
        this.f125394b = Float.NaN;
        this.f125395c = Float.NaN;
        this.f125396d = Float.NaN;
    }
}
