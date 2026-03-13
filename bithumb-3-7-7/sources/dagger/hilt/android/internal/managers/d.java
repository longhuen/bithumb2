package dagger.hilt.android.internal.managers;

import e5.InterfaceC6944c;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements InterfaceC6944c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f128885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f128886b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f128887c;

    public d(f componentCreator) {
        this.f128887c = componentCreator;
    }

    @Override // e5.InterfaceC6944c
    public Object U() {
        if (this.f128885a == null) {
            synchronized (this.f128886b) {
                try {
                    if (this.f128885a == null) {
                        this.f128885a = this.f128887c.get();
                    }
                } finally {
                }
            }
        }
        return this.f128885a;
    }
}
