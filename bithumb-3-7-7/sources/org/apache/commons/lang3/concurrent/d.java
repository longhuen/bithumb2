package org.apache.commons.lang3.concurrent;

import java.lang.Thread;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class d implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicLong f150978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f150979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f150980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f150981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f150982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Boolean f150983f;

    public static class b implements org.apache.commons.lang3.builder.a<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ThreadFactory f150984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Thread.UncaughtExceptionHandler f150985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f150986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f150987d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Boolean f150988e;

        @Override // org.apache.commons.lang3.builder.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public d build() {
            d dVar = new d(this);
            j();
            return dVar;
        }

        public b g(boolean z7) {
            this.f150988e = Boolean.valueOf(z7);
            return this;
        }

        public b h(String str) {
            if (str == null) {
                throw new NullPointerException("Naming pattern must not be null!");
            }
            this.f150986c = str;
            return this;
        }

        public b i(int i7) {
            this.f150987d = Integer.valueOf(i7);
            return this;
        }

        public void j() {
            this.f150984a = null;
            this.f150985b = null;
            this.f150986c = null;
            this.f150987d = null;
            this.f150988e = null;
        }

        public b k(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            if (uncaughtExceptionHandler == null) {
                throw new NullPointerException("Uncaught exception handler must not be null!");
            }
            this.f150985b = uncaughtExceptionHandler;
            return this;
        }

        public b l(ThreadFactory threadFactory) {
            if (threadFactory == null) {
                throw new NullPointerException("Wrapped ThreadFactory must not be null!");
            }
            this.f150984a = threadFactory;
            return this;
        }
    }

    private void g(Thread thread) {
        if (b() != null) {
            thread.setName(String.format(b(), Long.valueOf(this.f150978a.incrementAndGet())));
        }
        if (e() != null) {
            thread.setUncaughtExceptionHandler(e());
        }
        if (c() != null) {
            thread.setPriority(c().intValue());
        }
        if (a() != null) {
            thread.setDaemon(a().booleanValue());
        }
    }

    public final Boolean a() {
        return this.f150983f;
    }

    public final String b() {
        return this.f150981d;
    }

    public final Integer c() {
        return this.f150982e;
    }

    public long d() {
        return this.f150978a.get();
    }

    public final Thread.UncaughtExceptionHandler e() {
        return this.f150980c;
    }

    public final ThreadFactory f() {
        return this.f150979b;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread threadNewThread = f().newThread(runnable);
        g(threadNewThread);
        return threadNewThread;
    }

    private d(b bVar) {
        if (bVar.f150984a == null) {
            this.f150979b = Executors.defaultThreadFactory();
        } else {
            this.f150979b = bVar.f150984a;
        }
        this.f150981d = bVar.f150986c;
        this.f150982e = bVar.f150987d;
        this.f150983f = bVar.f150988e;
        this.f150980c = bVar.f150985b;
        this.f150978a = new AtomicLong();
    }
}
