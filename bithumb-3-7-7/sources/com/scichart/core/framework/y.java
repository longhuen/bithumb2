package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class y extends E {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f125500c;

    public interface a {
        void a(int i7, int i8);
    }

    public y(a aVar, int i7) {
        super(i7);
        this.f125500c = aVar;
    }

    @Override // com.scichart.core.framework.E
    protected void c(int i7, int i8) {
        this.f125500c.a(i7, i8);
    }

    public y(a aVar) {
        this.f125500c = aVar;
    }
}
