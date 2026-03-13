package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e;

/* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C5708a extends AbstractC5712e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f93580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f93581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f93582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f93583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f93584k;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.persistence.a$b */
    static final class b extends AbstractC5712e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f93585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f93586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f93587c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f93588d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f93589e;

        b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e.a
        AbstractC5712e a() {
            String str = "";
            if (this.f93585a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f93586b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f93587c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f93588d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f93589e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C5708a(this.f93585a.longValue(), this.f93586b.intValue(), this.f93587c.intValue(), this.f93588d.longValue(), this.f93589e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e.a
        AbstractC5712e.a b(int i7) {
            this.f93587c = Integer.valueOf(i7);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e.a
        AbstractC5712e.a c(long j7) {
            this.f93588d = Long.valueOf(j7);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e.a
        AbstractC5712e.a d(int i7) {
            this.f93586b = Integer.valueOf(i7);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e.a
        AbstractC5712e.a e(int i7) {
            this.f93589e = Integer.valueOf(i7);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e.a
        AbstractC5712e.a f(long j7) {
            this.f93585a = Long.valueOf(j7);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e
    int b() {
        return this.f93582i;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e
    long c() {
        return this.f93583j;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e
    int d() {
        return this.f93581h;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e
    int e() {
        return this.f93584k;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC5712e)) {
            return false;
        }
        AbstractC5712e abstractC5712e = (AbstractC5712e) obj;
        return this.f93580g == abstractC5712e.f() && this.f93581h == abstractC5712e.d() && this.f93582i == abstractC5712e.b() && this.f93583j == abstractC5712e.c() && this.f93584k == abstractC5712e.e();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.persistence.AbstractC5712e
    long f() {
        return this.f93580g;
    }

    public int hashCode() {
        long j7 = this.f93580g;
        int i7 = (((((((int) (j7 ^ (j7 >>> 32))) ^ 1000003) * 1000003) ^ this.f93581h) * 1000003) ^ this.f93582i) * 1000003;
        long j8 = this.f93583j;
        return this.f93584k ^ ((i7 ^ ((int) ((j8 >>> 32) ^ j8))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f93580g + ", loadBatchSize=" + this.f93581h + ", criticalSectionEnterTimeoutMs=" + this.f93582i + ", eventCleanUpAge=" + this.f93583j + ", maxBlobByteSizePerRow=" + this.f93584k + "}";
    }

    private C5708a(long j7, int i7, int i8, long j8, int i9) {
        this.f93580g = j7;
        this.f93581h = i7;
        this.f93582i = i8;
        this.f93583j = j8;
        this.f93584k = i9;
    }
}
