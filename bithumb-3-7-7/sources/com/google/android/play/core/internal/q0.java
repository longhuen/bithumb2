package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private t0 f101107a;

    public static void a(t0 t0Var, t0 t0Var2) {
        q0 q0Var = (q0) t0Var;
        if (q0Var.f101107a != null) {
            throw new IllegalStateException();
        }
        q0Var.f101107a = t0Var2;
    }

    @Override // com.google.android.play.core.internal.t0
    public final Object zza() {
        t0 t0Var = this.f101107a;
        if (t0Var != null) {
            return t0Var.zza();
        }
        throw new IllegalStateException();
    }
}
