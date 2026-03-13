package org.apache.commons.lang3.concurrent;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class k {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f150998l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f150999m = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ScheduledExecutorService f151000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f151001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f151002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f151003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ScheduledFuture<?> f151004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f151005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f151006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f151007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f151008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f151009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f151010k;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k.this.b();
        }
    }

    public k(long j7, TimeUnit timeUnit, int i7) {
        this(null, j7, timeUnit, i7);
    }

    public synchronized void a() throws InterruptedException {
        boolean z7;
        try {
            if (k()) {
                throw new IllegalStateException("TimedSemaphore is shut down!");
            }
            if (this.f151004e == null) {
                this.f151004e = n();
            }
            do {
                z7 = h() <= 0 || this.f151008i < h();
                if (z7) {
                    this.f151008i++;
                } else {
                    wait();
                }
            } while (!z7);
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void b() {
        int i7 = this.f151008i;
        this.f151009j = i7;
        this.f151005f += (long) i7;
        this.f151006g++;
        this.f151008i = 0;
        notifyAll();
    }

    public synchronized int c() {
        return this.f151008i;
    }

    public synchronized int d() {
        return h() - c();
    }

    public synchronized double e() {
        long j7;
        j7 = this.f151006g;
        return j7 == 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : this.f151005f / j7;
    }

    protected ScheduledExecutorService f() {
        return this.f151000a;
    }

    public synchronized int g() {
        return this.f151009j;
    }

    public final synchronized int h() {
        return this.f151007h;
    }

    public long i() {
        return this.f151001b;
    }

    public TimeUnit j() {
        return this.f151002c;
    }

    public synchronized boolean k() {
        return this.f151010k;
    }

    public final synchronized void l(int i7) {
        this.f151007h = i7;
    }

    public synchronized void m() {
        try {
            if (!this.f151010k) {
                if (this.f151003d) {
                    f().shutdownNow();
                }
                ScheduledFuture<?> scheduledFuture = this.f151004e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.f151010k = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected ScheduledFuture<?> n() {
        return f().scheduleAtFixedRate(new a(), i(), i(), j());
    }

    public k(ScheduledExecutorService scheduledExecutorService, long j7, TimeUnit timeUnit, int i7) {
        if (j7 <= 0) {
            throw new IllegalArgumentException("Time period must be greater 0!");
        }
        this.f151001b = j7;
        this.f151002c = timeUnit;
        if (scheduledExecutorService != null) {
            this.f151000a = scheduledExecutorService;
            this.f151003d = false;
        } else {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
            scheduledThreadPoolExecutor.setContinueExistingPeriodicTasksAfterShutdownPolicy(false);
            scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
            this.f151000a = scheduledThreadPoolExecutor;
            this.f151003d = true;
        }
        l(i7);
    }
}
