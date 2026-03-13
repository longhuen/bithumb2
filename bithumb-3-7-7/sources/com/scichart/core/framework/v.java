package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class v extends B {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f125497c;

    public interface a {
        void a(boolean z7, boolean z8);
    }

    public v(a aVar, boolean z7) {
        super(z7);
        this.f125497c = aVar;
    }

    @Override // com.scichart.core.framework.B
    protected void c(boolean z7, boolean z8) {
        this.f125497c.a(z7, z8);
    }

    public v(a aVar) {
        this.f125497c = aVar;
    }
}
