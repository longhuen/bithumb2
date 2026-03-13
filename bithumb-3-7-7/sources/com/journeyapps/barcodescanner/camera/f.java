package com.journeyapps.barcodescanner.camera;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes4.dex */
class f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f106304e = "f";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static f f106305f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f106306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HandlerThread f106307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f106308c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f106309d = new Object();

    private f() {
    }

    private void a() {
        synchronized (this.f106309d) {
            try {
                if (this.f106306a == null) {
                    if (this.f106308c <= 0) {
                        throw new IllegalStateException("CameraThread is not open");
                    }
                    HandlerThread handlerThread = new HandlerThread("CameraThread");
                    this.f106307b = handlerThread;
                    handlerThread.start();
                    this.f106306a = new Handler(this.f106307b.getLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static f e() {
        if (f106305f == null) {
            f106305f = new f();
        }
        return f106305f;
    }

    private void g() {
        synchronized (this.f106309d) {
            this.f106307b.quit();
            this.f106307b = null;
            this.f106306a = null;
        }
    }

    protected void b() {
        synchronized (this.f106309d) {
            try {
                int i7 = this.f106308c - 1;
                this.f106308c = i7;
                if (i7 == 0) {
                    g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected void c(Runnable runnable) {
        synchronized (this.f106309d) {
            a();
            this.f106306a.post(runnable);
        }
    }

    protected void d(Runnable runnable, long j7) {
        synchronized (this.f106309d) {
            a();
            this.f106306a.postDelayed(runnable, j7);
        }
    }

    protected void f(Runnable runnable) {
        synchronized (this.f106309d) {
            this.f106308c++;
            c(runnable);
        }
    }
}
