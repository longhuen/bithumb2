package androidx.dynamicanimation.animation;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.annotation.W;
import androidx.collection.m;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f21292g = 10;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ThreadLocal<a> f21293h = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f21297d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m<b, Long> f21294a = new m<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f21295b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0168a f21296c = new C0168a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f21298e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21299f = false;

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.a$a, reason: collision with other inner class name */
    class C0168a {
        C0168a() {
        }

        void a() {
            a.this.f21298e = SystemClock.uptimeMillis();
            a aVar = a.this;
            aVar.c(aVar.f21298e);
            if (a.this.f21295b.size() > 0) {
                a.this.f().a();
            }
        }
    }

    interface b {
        boolean a(long j7);
    }

    static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C0168a f21301a;

        c(C0168a c0168a) {
            this.f21301a = c0168a;
        }

        abstract void a();
    }

    private static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Runnable f21302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f21303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f21304d;

        /* JADX INFO: renamed from: androidx.dynamicanimation.animation.a$d$a, reason: collision with other inner class name */
        class RunnableC0169a implements Runnable {
            RunnableC0169a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f21304d = SystemClock.uptimeMillis();
                d.this.f21301a.a();
            }
        }

        d(C0168a c0168a) {
            super(c0168a);
            this.f21304d = -1L;
            this.f21302b = new RunnableC0169a();
            this.f21303c = new Handler(Looper.myLooper());
        }

        @Override // androidx.dynamicanimation.animation.a.c
        void a() {
            this.f21303c.postDelayed(this.f21302b, Math.max(a.f21292g - (SystemClock.uptimeMillis() - this.f21304d), 0L));
        }
    }

    @W(16)
    private static class e extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Choreographer f21306b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Choreographer.FrameCallback f21307c;

        /* JADX INFO: renamed from: androidx.dynamicanimation.animation.a$e$a, reason: collision with other inner class name */
        class ChoreographerFrameCallbackC0170a implements Choreographer.FrameCallback {
            ChoreographerFrameCallbackC0170a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j7) {
                e.this.f21301a.a();
            }
        }

        e(C0168a c0168a) {
            super(c0168a);
            this.f21306b = Choreographer.getInstance();
            this.f21307c = new ChoreographerFrameCallbackC0170a();
        }

        @Override // androidx.dynamicanimation.animation.a.c
        void a() {
            this.f21306b.postFrameCallback(this.f21307c);
        }
    }

    a() {
    }

    private void b() {
        if (this.f21299f) {
            for (int size = this.f21295b.size() - 1; size >= 0; size--) {
                if (this.f21295b.get(size) == null) {
                    this.f21295b.remove(size);
                }
            }
            this.f21299f = false;
        }
    }

    public static long d() {
        ThreadLocal<a> threadLocal = f21293h;
        if (threadLocal.get() == null) {
            return 0L;
        }
        return threadLocal.get().f21298e;
    }

    public static a e() {
        ThreadLocal<a> threadLocal = f21293h;
        if (threadLocal.get() == null) {
            threadLocal.set(new a());
        }
        return threadLocal.get();
    }

    private boolean g(b bVar, long j7) {
        Long l7 = this.f21294a.get(bVar);
        if (l7 == null) {
            return true;
        }
        if (l7.longValue() >= j7) {
            return false;
        }
        this.f21294a.remove(bVar);
        return true;
    }

    public void a(b bVar, long j7) {
        if (this.f21295b.size() == 0) {
            f().a();
        }
        if (!this.f21295b.contains(bVar)) {
            this.f21295b.add(bVar);
        }
        if (j7 > 0) {
            this.f21294a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j7));
        }
    }

    void c(long j7) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i7 = 0; i7 < this.f21295b.size(); i7++) {
            b bVar = this.f21295b.get(i7);
            if (bVar != null && g(bVar, jUptimeMillis)) {
                bVar.a(j7);
            }
        }
        b();
    }

    c f() {
        if (this.f21297d == null) {
            this.f21297d = new e(this.f21296c);
        }
        return this.f21297d;
    }

    public void h(b bVar) {
        this.f21294a.remove(bVar);
        int iIndexOf = this.f21295b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f21295b.set(iIndexOf, null);
            this.f21299f = true;
        }
    }

    public void i(c cVar) {
        this.f21297d = cVar;
    }
}
