package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12488e;

    public void a(androidx.constraintlayout.core.motion.f fVar) {
        this.f12485b = fVar.l();
        this.f12486c = fVar.w();
        this.f12487d = fVar.q();
        this.f12488e = fVar.h();
        this.f12484a = (int) fVar.t();
    }

    public int b() {
        return this.f12488e - this.f12486c;
    }

    public int c() {
        return this.f12487d - this.f12485b;
    }
}
