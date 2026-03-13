package com.scichart.charting.numerics.tickProviders;

import com.scichart.core.framework.InterfaceC6830c;
import com.scichart.core.model.DoubleValues;
import com.scichart.core.model.IntegerValues;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements InterfaceC6830c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DoubleValues f124024a = new DoubleValues();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DoubleValues f124025b = new DoubleValues();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IntegerValues f124026c = new IntegerValues();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f124027d;

    public final IntegerValues a() {
        return this.f124026c;
    }

    public final DoubleValues b() {
        return this.f124024a;
    }

    public final DoubleValues c() {
        return this.f124025b;
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f124024a.clear();
        this.f124025b.clear();
        this.f124026c.clear();
    }

    public final boolean d() {
        return this.f124027d;
    }

    public final void e(boolean z7) {
        this.f124027d = z7;
    }

    public final boolean isEmpty() {
        return this.f124024a.size() == 0 && this.f124025b.size() == 0;
    }
}
