package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class x extends D {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f125499c;

    public interface a {
        void a(float f7, float f8);
    }

    public x(a aVar, long j7) {
        super(j7);
        this.f125499c = aVar;
    }

    @Override // com.scichart.core.framework.D
    protected void c(float f7, float f8) {
        this.f125499c.a(f7, f8);
    }

    public x(a aVar) {
        this.f125499c = aVar;
    }
}
