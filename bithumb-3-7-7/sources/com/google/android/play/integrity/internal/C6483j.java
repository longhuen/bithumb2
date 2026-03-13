package com.google.android.play.integrity.internal;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6483j implements n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f101463c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile n f101464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f101465b = f101463c;

    private C6483j(n nVar) {
        this.f101464a = nVar;
    }

    public static n b(n nVar) {
        return nVar instanceof C6483j ? nVar : new C6483j(nVar);
    }

    @Override // com.google.android.play.integrity.internal.n
    public final Object a() {
        Object objA = this.f101465b;
        Object obj = f101463c;
        if (objA == obj) {
            synchronized (this) {
                try {
                    objA = this.f101465b;
                    if (objA == obj) {
                        objA = this.f101464a.a();
                        Object obj2 = this.f101465b;
                        if (obj2 != obj && obj2 != objA) {
                            throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj2 + " & " + objA + ". This is likely due to a circular dependency.");
                        }
                        this.f101465b = objA;
                        this.f101464a = null;
                    }
                } finally {
                }
            }
        }
        return objA;
    }
}
