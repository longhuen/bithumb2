package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes6.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f151475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private i f151476b;

    j() {
    }

    synchronized void a(i iVar) {
        try {
            if (iVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            i iVar2 = this.f151476b;
            if (iVar2 != null) {
                iVar2.f151474c = iVar;
                this.f151476b = iVar;
            } else {
                if (this.f151475a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f151476b = iVar;
                this.f151475a = iVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized i b() {
        i iVar;
        iVar = this.f151475a;
        if (iVar != null) {
            i iVar2 = iVar.f151474c;
            this.f151475a = iVar2;
            if (iVar2 == null) {
                this.f151476b = null;
            }
        }
        return iVar;
    }

    synchronized i c(int i7) throws InterruptedException {
        try {
            if (this.f151475a == null) {
                wait(i7);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
