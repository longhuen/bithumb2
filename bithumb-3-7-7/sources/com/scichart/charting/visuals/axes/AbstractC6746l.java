package com.scichart.charting.visuals.axes;

import com.scichart.core.framework.AbstractC6828a;
import com.scichart.drawing.common.InterfaceC6868j;

/* JADX INFO: renamed from: com.scichart.charting.visuals.axes.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC6746l extends AbstractC6828a implements InterfaceC6868j, com.scichart.charting.visuals.rendering.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f124613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f124614b;

    AbstractC6746l() {
    }

    public final int E() {
        return this.f124614b;
    }

    public final int L() {
        return this.f124613a;
    }

    public final void O(int i7, int i8) {
        this.f124613a = i7;
        this.f124614b = i8;
    }

    @Override // com.scichart.charting.visuals.rendering.b
    public void a5() {
        h();
    }
}
