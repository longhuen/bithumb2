package com.google.android.play.core.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 implements t0, InterfaceC6438p0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f101108c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile t0 f101109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f101110b = f101108c;

    private r0(t0 t0Var) {
        this.f101109a = t0Var;
    }

    public static InterfaceC6438p0 a(t0 t0Var) {
        if (t0Var instanceof InterfaceC6438p0) {
            return (InterfaceC6438p0) t0Var;
        }
        t0Var.getClass();
        return new r0(t0Var);
    }

    public static t0 b(t0 t0Var) {
        t0Var.getClass();
        return t0Var instanceof r0 ? t0Var : new r0(t0Var);
    }

    @Override // com.google.android.play.core.internal.t0
    public final Object zza() {
        Object objZza = this.f101110b;
        Object obj = f101108c;
        if (objZza == obj) {
            synchronized (this) {
                try {
                    objZza = this.f101110b;
                    if (objZza == obj) {
                        objZza = this.f101109a.zza();
                        Object obj2 = this.f101110b;
                        if (obj2 != obj && obj2 != objZza) {
                            String strValueOf = String.valueOf(obj2);
                            String strValueOf2 = String.valueOf(objZza);
                            StringBuilder sb = new StringBuilder(strValueOf.length() + 118 + strValueOf2.length());
                            sb.append("Scoped provider was invoked recursively returning different results: ");
                            sb.append(strValueOf);
                            sb.append(" & ");
                            sb.append(strValueOf2);
                            sb.append(". This is likely due to a circular dependency.");
                            throw new IllegalStateException(sb.toString());
                        }
                        this.f101110b = objZza;
                        this.f101109a = null;
                    }
                } finally {
                }
            }
        }
        return objZza;
    }
}
