package com.scichart.charting.numerics.indexDataProvider;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final F4.a f123960a = new F4.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f123961b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f123962c;

    @Override // com.scichart.charting.numerics.indexDataProvider.f
    public final e A0() {
        if (this.f123961b) {
            try {
                this.f123962c = d();
            } finally {
                this.f123961b = false;
            }
        }
        return this.f123962c;
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public final boolean D3() {
        return this.f123960a.D3();
    }

    @Override // com.scichart.core.framework.InterfaceC6829b
    public void Z4(F4.c cVar) {
        this.f123960a.Z4(cVar);
    }

    public final void a() {
        this.f123961b = true;
    }

    protected abstract e d();

    @Override // com.scichart.core.framework.InterfaceC6829b
    public void y7() {
        this.f123960a.y7();
    }
}
