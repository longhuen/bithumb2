package org.greenrobot.eventbus.util;

/* JADX INFO: loaded from: classes6.dex */
public class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Throwable f151555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final boolean f151556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f151557c;

    public h(Throwable th) {
        this.f151555a = th;
        this.f151556b = false;
    }

    @Override // org.greenrobot.eventbus.util.g
    public Object a() {
        return this.f151557c;
    }

    @Override // org.greenrobot.eventbus.util.g
    public void b(Object obj) {
        this.f151557c = obj;
    }

    public Throwable c() {
        return this.f151555a;
    }

    public boolean d() {
        return this.f151556b;
    }

    public h(Throwable th, boolean z7) {
        this.f151555a = th;
        this.f151556b = z7;
    }
}
