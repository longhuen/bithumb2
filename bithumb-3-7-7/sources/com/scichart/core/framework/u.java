package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class u<T> extends A<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f125496c;

    public interface a {
        void a(Object obj, Object obj2);
    }

    public u(a aVar, T t7) {
        super(t7);
        this.f125496c = aVar;
    }

    @Override // com.scichart.core.framework.A
    protected void c(T t7, T t8) {
        this.f125496c.a(t7, t8);
    }

    public u(a aVar) {
        this.f125496c = aVar;
    }
}
