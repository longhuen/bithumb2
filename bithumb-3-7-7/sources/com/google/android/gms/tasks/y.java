package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes4.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ z f97517a;

    y(z zVar) {
        this.f97517a = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f97517a.f97519b) {
            try {
                z zVar = this.f97517a;
                if (zVar.f97520c != null) {
                    zVar.f97520c.onCanceled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
