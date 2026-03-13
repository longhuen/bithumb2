package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import androidx.annotation.W;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.d;
import com.google.auto.value.AutoValue;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f93461a = 86400000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f93462b = 30000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f93463c = 1000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f93464d = 10000;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.android.datatransport.runtime.time.a f93465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<com.google.android.datatransport.h, b> f93466b = new HashMap();

        public a a(com.google.android.datatransport.h hVar, b bVar) {
            this.f93466b.put(hVar, bVar);
            return this;
        }

        public g b() {
            if (this.f93465a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f93466b.keySet().size() < com.google.android.datatransport.h.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map<com.google.android.datatransport.h, b> map = this.f93466b;
            this.f93466b = new HashMap();
            return g.d(this.f93465a, map);
        }

        public a c(com.google.android.datatransport.runtime.time.a aVar) {
            this.f93465a = aVar;
            return this;
        }
    }

    @AutoValue
    public static abstract class b {

        @AutoValue.Builder
        public static abstract class a {
            public abstract b a();

            public abstract a b(long j7);

            public abstract a c(Set<c> set);

            public abstract a d(long j7);
        }

        public static a a() {
            return new d.b().c(Collections.emptySet());
        }

        abstract long b();

        abstract Set<c> c();

        abstract long d();
    }

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i7, long j7) {
        return (long) (Math.pow(3.0d, i7 - 1) * j7 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j7 > 1 ? j7 : 2L) * ((long) r7))));
    }

    public static a b() {
        return new a();
    }

    static g d(com.google.android.datatransport.runtime.time.a aVar, Map<com.google.android.datatransport.h, b> map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.c(aVar, map);
    }

    public static g f(com.google.android.datatransport.runtime.time.a aVar) {
        return b().a(com.google.android.datatransport.h.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(com.google.android.datatransport.h.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(com.google.android.datatransport.h.VERY_LOW, b.a().b(86400000L).d(86400000L).c(j(c.DEVICE_IDLE)).a()).c(aVar).b();
    }

    private static <T> Set<T> j(T... tArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(tArr)));
    }

    @W(api = 21)
    private void k(JobInfo.Builder builder, Set<c> set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    @W(api = 21)
    public JobInfo.Builder c(JobInfo.Builder builder, com.google.android.datatransport.h hVar, long j7, int i7) {
        builder.setMinimumLatency(h(hVar, j7, i7));
        k(builder, i().get(hVar).c());
        return builder;
    }

    abstract com.google.android.datatransport.runtime.time.a e();

    public Set<c> g(com.google.android.datatransport.h hVar) {
        return i().get(hVar).c();
    }

    public long h(com.google.android.datatransport.h hVar, long j7, int i7) {
        long jY = j7 - e().Y();
        b bVar = i().get(hVar);
        return Math.min(Math.max(a(i7, bVar.b()), jY), bVar.d());
    }

    abstract Map<com.google.android.datatransport.h, b> i();
}
