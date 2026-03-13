package com.google.android.datatransport.cct.internal;

/* JADX INFO: loaded from: classes2.dex */
final class l extends v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f93165b;

    l(long j7) {
        this.f93165b = j7;
    }

    @Override // com.google.android.datatransport.cct.internal.v
    public long c() {
        return this.f93165b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof v) && this.f93165b == ((v) obj).c();
    }

    public int hashCode() {
        long j7 = this.f93165b;
        return 1000003 ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "LogResponse{nextRequestWaitMillis=" + this.f93165b + "}";
    }
}
