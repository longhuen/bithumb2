package com.google.android.datatransport.cct.internal;

import androidx.annotation.P;
import com.google.android.datatransport.cct.internal.r;

/* JADX INFO: loaded from: classes2.dex */
final class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f93129a;

    static final class b extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f93130a;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r a() {
            return new h(this.f93130a);
        }

        @Override // com.google.android.datatransport.cct.internal.r.a
        public r.a b(@P Integer num) {
            this.f93130a = num;
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.r
    @P
    public Integer b() {
        return this.f93129a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        Integer num = this.f93129a;
        Integer numB = ((r) obj).b();
        return num == null ? numB == null : num.equals(numB);
    }

    public int hashCode() {
        Integer num = this.f93129a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.f93129a + "}";
    }

    private h(@P Integer num) {
        this.f93129a = num;
    }
}
