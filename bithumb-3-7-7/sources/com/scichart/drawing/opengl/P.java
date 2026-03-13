package com.scichart.drawing.opengl;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
final class P extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C6880i f125893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final A f125894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SurfaceTexture f125895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f125896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f125897e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Q f125898f;

    P(A a7, SurfaceTexture surfaceTexture) {
        super(dc.m990(1111817553));
        this.f125893a = new C6880i();
        this.f125896d = 0;
        this.f125897e = 0;
        this.f125894b = a7;
        this.f125895c = surfaceTexture;
    }

    final void a(int i7, int i8) {
        this.f125898f.a();
        T t7 = this.f125894b.f125827d;
        if (this.f125896d != i7 || this.f125897e != i8) {
            t7.b(i7, i8);
            this.f125896d = i7;
            this.f125897e = i8;
        }
        t7.d();
        int iE = this.f125893a.e();
        if (iE != 12288) {
            com.scichart.core.utility.p.b().c(dc.m990(1111817553), dc.m996(-61724078) + iE, new Object[0]);
        }
    }

    final void b() {
        Q q7 = this.f125898f;
        if (q7 != null) {
            q7.d();
        }
    }

    final void c(int i7, int i8) {
        Q q7;
        if (!this.f125894b.f125826c || (q7 = this.f125898f) == null) {
            return;
        }
        q7.c(i7, i8);
        this.f125894b.f125826c = false;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.f125898f = new Q(Looper.myLooper(), this);
        this.f125893a.d();
        this.f125893a.a(this.f125895c);
        this.f125894b.f125827d.a();
        Looper.loop();
        this.f125894b.f125827d.c();
        this.f125893a.b();
        this.f125893a.c();
    }
}
