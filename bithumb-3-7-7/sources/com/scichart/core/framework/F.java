package com.scichart.core.framework;

/* JADX INFO: loaded from: classes5.dex */
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f125485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f125486b = true;

    public F(long j7) {
        this.f125485a = j7;
    }

    private void a(long j7) {
        long j8 = this.f125485a;
        if (j8 == j7) {
            return;
        }
        this.f125485a = j7;
        c(j8, j7);
    }

    public final long b() {
        return this.f125485a;
    }

    protected void c(long j7, long j8) {
    }

    public final void d(long j7) {
        try {
            a(j7);
        } finally {
            this.f125486b = false;
        }
    }

    public final void e(long j7) {
        if (this.f125486b) {
            a(j7);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f125485a == ((F) obj).f125485a;
    }

    public int hashCode() {
        long j7 = this.f125485a;
        return (int) (j7 ^ (j7 >>> 32));
    }

    public String toString() {
        return Long.toString(this.f125485a);
    }

    public F() {
    }
}
