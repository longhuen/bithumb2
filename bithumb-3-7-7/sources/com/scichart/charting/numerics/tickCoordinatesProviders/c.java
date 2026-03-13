package com.scichart.charting.numerics.tickCoordinatesProviders;

import com.scichart.core.framework.InterfaceC6830c;
import com.scichart.core.model.FloatValues;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements InterfaceC6830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FloatValues f124021a = new FloatValues();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FloatValues f124022b = new FloatValues();

    public static boolean c(c cVar) {
        return cVar != null && cVar.b().size() > 0 && cVar.a().size() > 0;
    }

    public FloatValues a() {
        return this.f124022b;
    }

    public FloatValues b() {
        return this.f124021a;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f124021a.clear();
        this.f124022b.clear();
    }
}
