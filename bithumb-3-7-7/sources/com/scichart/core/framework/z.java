package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class z extends F {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f125501c;

    public interface a {
        void a(long j7, long j8);
    }

    public z(a aVar, long j7) {
        super(j7);
        this.f125501c = aVar;
    }

    @Override // com.scichart.core.framework.F
    protected void c(long j7, long j8) {
        this.f125501c.a(j7, j8);
    }

    public z(a aVar) {
        this.f125501c = aVar;
    }
}
