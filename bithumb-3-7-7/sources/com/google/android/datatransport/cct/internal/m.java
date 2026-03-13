package com.google.android.datatransport.cct.internal;

import androidx.annotation.P;
import com.google.android.datatransport.cct.internal.w;

/* JADX INFO: loaded from: classes2.dex */
final class m extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w.c f93166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w.b f93167b;

    static final class b extends w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private w.c f93168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private w.b f93169b;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.w.a
        public w a() {
            return new m(this.f93168a, this.f93169b);
        }

        @Override // com.google.android.datatransport.cct.internal.w.a
        public w.a b(@P w.b bVar) {
            this.f93169b = bVar;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.w.a
        public w.a c(@P w.c cVar) {
            this.f93168a = cVar;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.w
    @P
    public w.b b() {
        return this.f93167b;
    }

    @Override // com.google.android.datatransport.cct.internal.w
    @P
    public w.c c() {
        return this.f93166a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        w.c cVar = this.f93166a;
        if (cVar != null ? cVar.equals(wVar.c()) : wVar.c() == null) {
            w.b bVar = this.f93167b;
            if (bVar == null) {
                if (wVar.b() == null) {
                    return true;
                }
            } else if (bVar.equals(wVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        w.c cVar = this.f93166a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        w.b bVar = this.f93167b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f93166a + ", mobileSubtype=" + this.f93167b + "}";
    }

    private m(@P w.c cVar, @P w.b bVar) {
        this.f93166a = cVar;
        this.f93167b = bVar;
    }
}
