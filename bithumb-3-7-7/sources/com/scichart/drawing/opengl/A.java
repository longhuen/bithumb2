package com.scichart.drawing.opengl;

import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.TextureView;

/* JADX INFO: loaded from: classes5.dex */
final class A implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f125824a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private P f125825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f125826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final T f125827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f125828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f125829f;

    A(T t7) {
        this.f125827d = t7;
    }

    private void b(int i7, int i8) {
        this.f125828e = i7;
        this.f125829f = i8;
        a();
    }

    final void a() {
        this.f125826c = true;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j7) {
        synchronized (this.f125824a) {
            try {
                P p7 = this.f125825b;
                if (p7 != null) {
                    p7.c(this.f125828e, this.f125829f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i7, int i8) {
        b(i7, i8);
        synchronized (this.f125824a) {
            P p7 = new P(this, surfaceTexture);
            this.f125825b = p7;
            p7.start();
        }
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Choreographer.getInstance().removeFrameCallback(this);
        synchronized (this.f125824a) {
            this.f125825b.b();
            this.f125825b = null;
        }
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i7, int i8) {
        b(i7, i8);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
