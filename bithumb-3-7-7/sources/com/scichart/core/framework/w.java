package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class w extends C {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f125498c;

    public interface a {
        void a(double d7, double d8);
    }

    public w(a aVar, double d7) {
        super(d7);
        this.f125498c = aVar;
    }

    @Override // com.scichart.core.framework.C
    protected void c(double d7, double d8) {
        this.f125498c.a(d7, d8);
    }

    public w(a aVar) {
        this.f125498c = aVar;
    }
}
