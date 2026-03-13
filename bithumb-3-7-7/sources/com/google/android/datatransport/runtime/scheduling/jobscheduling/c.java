package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.g;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class c extends g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f93443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<com.google.android.datatransport.h, g.b> f93444f;

    c(com.google.android.datatransport.runtime.time.a aVar, Map<com.google.android.datatransport.h, g.b> map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f93443e = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f93444f = map;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g
    com.google.android.datatransport.runtime.time.a e() {
        return this.f93443e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f93443e.equals(gVar.e()) && this.f93444f.equals(gVar.i());
    }

    public int hashCode() {
        return ((this.f93443e.hashCode() ^ 1000003) * 1000003) ^ this.f93444f.hashCode();
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.g
    Map<com.google.android.datatransport.h, g.b> i() {
        return this.f93444f;
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f93443e + ", values=" + this.f93444f + "}";
    }
}
