package com.google.android.datatransport.runtime.backends;

import com.google.android.datatransport.runtime.backends.h;

/* JADX INFO: loaded from: classes2.dex */
final class b extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h.a f93291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f93292b;

    b(h.a aVar, long j7) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f93291a = aVar;
        this.f93292b = j7;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public long b() {
        return this.f93292b;
    }

    @Override // com.google.android.datatransport.runtime.backends.h
    public h.a c() {
        return this.f93291a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f93291a.equals(hVar.c()) && this.f93292b == hVar.b();
    }

    public int hashCode() {
        int iHashCode = (this.f93291a.hashCode() ^ 1000003) * 1000003;
        long j7 = this.f93292b;
        return iHashCode ^ ((int) (j7 ^ (j7 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f93291a + ", nextRequestWaitMillis=" + this.f93292b + "}";
    }
}
