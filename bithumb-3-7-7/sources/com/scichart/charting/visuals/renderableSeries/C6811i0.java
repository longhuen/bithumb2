package com.scichart.charting.visuals.renderableSeries;

import com.scichart.core.framework.AbstractC6828a;
import com.scichart.drawing.common.AbstractC6860b;
import com.scichart.drawing.common.InterfaceC6871m;

/* JADX INFO: renamed from: com.scichart.charting.visuals.renderableSeries.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C6811i0 extends AbstractC6828a implements InterfaceC6871m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC6860b f125195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.scichart.drawing.common.z f125196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f125197c;

    public C6811i0(AbstractC6860b abstractC6860b, com.scichart.drawing.common.z zVar) {
        this.f125195a = abstractC6860b;
        this.f125196b = zVar;
        this.f125197c = (abstractC6860b.a() || zVar.a()) ? false : true;
    }

    @Override // com.scichart.drawing.common.InterfaceC6871m
    public int Ob() {
        return 0;
    }

    @Override // com.scichart.drawing.common.InterfaceC6871m
    public boolean ac() {
        return this.f125197c;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
    }
}
