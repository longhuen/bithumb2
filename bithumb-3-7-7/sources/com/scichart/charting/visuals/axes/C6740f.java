package com.scichart.charting.visuals.axes;

/* JADX INFO: renamed from: com.scichart.charting.visuals.axes.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6740f implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C f124586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f124587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public CharSequence f124588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public EnumC6736b f124589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Comparable<?> f124590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f124591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f124592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f124593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f124594i;

    public C6740f(C c7) {
        this.f124586a = c7;
    }

    public static C6740f a(C c7, Comparable<?> comparable) {
        C6740f c6740f = new C6740f(c7);
        c6740f.m(comparable);
        return c6740f;
    }

    public void b() {
        this.f124587b = this.f124586a.F8();
        this.f124588c = this.f124586a.A1();
        this.f124589d = this.f124586a.j4();
        this.f124593h = this.f124586a.u1();
        this.f124594i = this.f124586a.Y8();
    }

    @Override // com.scichart.core.framework.InterfaceC6830c
    public void clear() {
        this.f124587b = null;
        this.f124588c = null;
        this.f124590e = null;
        this.f124591f = null;
        this.f124592g = null;
    }

    @Override // com.scichart.charting.visuals.axes.H
    public final C getAxis() {
        return this.f124586a;
    }

    @Override // com.scichart.charting.visuals.axes.H
    public void m(Comparable comparable) {
        b();
        this.f124590e = comparable;
        this.f124591f = this.f124586a.bd(comparable);
        this.f124592g = this.f124586a.nc(comparable);
    }
}
