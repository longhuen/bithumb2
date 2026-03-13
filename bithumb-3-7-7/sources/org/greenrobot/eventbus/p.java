package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes6.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f151513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f151514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f151515c = true;

    p(Object obj, n nVar) {
        this.f151513a = obj;
        this.f151514b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f151513a == pVar.f151513a && this.f151514b.equals(pVar.f151514b);
    }

    public int hashCode() {
        return this.f151513a.hashCode() + this.f151514b.f151495f.hashCode();
    }
}
