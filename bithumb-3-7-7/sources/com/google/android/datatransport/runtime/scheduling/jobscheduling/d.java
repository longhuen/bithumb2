package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.g;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class d extends g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f93445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f93446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<g.c> f93447c;

    static final class b extends g.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f93448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f93449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<g.c> f93450c;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b a() {
            String str = "";
            if (this.f93448a == null) {
                str = " delta";
            }
            if (this.f93449b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f93450c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new d(this.f93448a.longValue(), this.f93449b.longValue(), this.f93450c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a b(long j7) {
            this.f93448a = Long.valueOf(j7);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a c(Set<g.c> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f93450c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b.a
        public g.b.a d(long j7) {
            this.f93449b = Long.valueOf(j7);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    long b() {
        return this.f93445a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    Set<g.c> c() {
        return this.f93447c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g.b
    long d() {
        return this.f93446b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g.b)) {
            return false;
        }
        g.b bVar = (g.b) obj;
        return this.f93445a == bVar.b() && this.f93446b == bVar.d() && this.f93447c.equals(bVar.c());
    }

    public int hashCode() {
        long j7 = this.f93445a;
        int i7 = (((int) (j7 ^ (j7 >>> 32))) ^ 1000003) * 1000003;
        long j8 = this.f93446b;
        return this.f93447c.hashCode() ^ ((i7 ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f93445a + ", maxAllowedDelay=" + this.f93446b + ", flags=" + this.f93447c + "}";
    }

    private d(long j7, long j8, Set<g.c> set) {
        this.f93445a = j7;
        this.f93446b = j8;
        this.f93447c = set;
    }
}
