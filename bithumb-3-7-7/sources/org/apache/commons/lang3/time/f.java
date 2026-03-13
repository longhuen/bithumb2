package org.apache.commons.lang3.time;

/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f151260f = 1000000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f151261g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f151262h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f151263i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f151264j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f151265k = 10;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f151266l = 11;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f151267a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f151268b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f151269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f151270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f151271e;

    public long a() {
        long jNanoTime;
        long j7;
        int i7 = this.f151267a;
        if (i7 == 2 || i7 == 3) {
            jNanoTime = this.f151271e;
            j7 = this.f151269c;
        } else {
            if (i7 == 0) {
                return 0L;
            }
            if (i7 != 1) {
                throw new RuntimeException("Illegal running state has occured. ");
            }
            jNanoTime = System.nanoTime();
            j7 = this.f151269c;
        }
        return jNanoTime - j7;
    }

    public long b() {
        if (this.f151268b == 11) {
            return this.f151271e - this.f151269c;
        }
        throw new IllegalStateException("Stopwatch must be split to get the split time. ");
    }

    public long c() {
        return b() / f151260f;
    }

    public long d() {
        if (this.f151267a != 0) {
            return this.f151270d;
        }
        throw new IllegalStateException("Stopwatch has not been started");
    }

    public long e() {
        return a() / f151260f;
    }

    public void f() {
        this.f151267a = 0;
        this.f151268b = 10;
    }

    public void g() {
        if (this.f151267a != 3) {
            throw new IllegalStateException("Stopwatch must be suspended to resume. ");
        }
        this.f151269c += System.nanoTime() - this.f151271e;
        this.f151267a = 1;
    }

    public void h() {
        if (this.f151267a != 1) {
            throw new IllegalStateException("Stopwatch is not running. ");
        }
        this.f151271e = System.nanoTime();
        this.f151268b = 11;
    }

    public void i() {
        int i7 = this.f151267a;
        if (i7 == 2) {
            throw new IllegalStateException("Stopwatch must be reset before being restarted. ");
        }
        if (i7 != 0) {
            throw new IllegalStateException("Stopwatch already started. ");
        }
        this.f151269c = System.nanoTime();
        this.f151270d = System.currentTimeMillis();
        this.f151267a = 1;
    }

    public void j() {
        int i7 = this.f151267a;
        if (i7 != 1 && i7 != 3) {
            throw new IllegalStateException("Stopwatch is not running. ");
        }
        if (i7 == 1) {
            this.f151271e = System.nanoTime();
        }
        this.f151267a = 2;
    }

    public void k() {
        if (this.f151267a != 1) {
            throw new IllegalStateException("Stopwatch must be running to suspend. ");
        }
        this.f151271e = System.nanoTime();
        this.f151267a = 3;
    }

    public String l() {
        return c.d(c());
    }

    public void m() {
        if (this.f151268b != 11) {
            throw new IllegalStateException("Stopwatch has not been split. ");
        }
        this.f151268b = 10;
    }

    public String toString() {
        return c.d(e());
    }
}
