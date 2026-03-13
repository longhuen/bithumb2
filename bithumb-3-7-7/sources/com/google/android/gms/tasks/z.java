package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
final class z implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f97518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f97519b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @y5.h
    private InterfaceC6284d f97520c;

    public z(@NonNull Executor executor, @NonNull InterfaceC6284d interfaceC6284d) {
        this.f97518a = executor;
        this.f97520c = interfaceC6284d;
    }

    @Override // com.google.android.gms.tasks.I
    public final void a(@NonNull Task task) {
        if (task.s()) {
            synchronized (this.f97519b) {
                try {
                    if (this.f97520c == null) {
                        return;
                    }
                    this.f97518a.execute(new y(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.google.android.gms.tasks.I
    public final void zzc() {
        synchronized (this.f97519b) {
            this.f97520c = null;
        }
    }
}
