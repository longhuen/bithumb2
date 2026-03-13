package com.google.android.play.core.internal;

/* JADX INFO: renamed from: com.google.android.play.core.internal.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractRunnableC6423i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.P
    private final com.google.android.play.core.tasks.o f101093a;

    AbstractRunnableC6423i() {
        this.f101093a = null;
    }

    protected abstract void a();

    @androidx.annotation.P
    final com.google.android.play.core.tasks.o b() {
        return this.f101093a;
    }

    public final void c(Exception exc) {
        com.google.android.play.core.tasks.o oVar = this.f101093a;
        if (oVar != null) {
            oVar.d(exc);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e7) {
            c(e7);
        }
    }

    public AbstractRunnableC6423i(@androidx.annotation.P com.google.android.play.core.tasks.o oVar) {
        this.f101093a = oVar;
    }
}
