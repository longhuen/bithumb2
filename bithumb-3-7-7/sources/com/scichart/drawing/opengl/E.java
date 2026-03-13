package com.scichart.drawing.opengl;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import androidx.work.C2142f;
import com.scichart.core.framework.AbstractC6828a;
import com.scichart.drawing.common.InterfaceC6867i;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
final class E extends AbstractC6828a implements InterfaceC6867i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f125840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SurfaceTexture f125841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Surface f125842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f125843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f125844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile boolean f125845f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AtomicInteger f125846g = new AtomicInteger(0);

    public E(int i7, int i8) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i9 = iArr[0];
        if (i9 == 0) {
            throw new RuntimeException("Error loading texture.");
        }
        this.f125840a = i9;
        this.f125843d = i7;
        this.f125844e = i8;
        GLES20.glBindTexture(36197, i9);
        GLES20.glTexParameteri(36197, 10241, 9728);
        GLES20.glTexParameteri(36197, C2142f.f30649d, 9728);
        GLES20.glTexParameterf(36197, 10242, 33071.0f);
        GLES20.glTexParameterf(36197, 10243, 33071.0f);
        SurfaceTexture surfaceTexture = new SurfaceTexture(i9);
        this.f125841b = surfaceTexture;
        surfaceTexture.setDefaultBufferSize(i7, i8);
        this.f125842c = new Surface(surfaceTexture);
    }

    @Override // com.scichart.drawing.common.u
    public final int getHeight() {
        return this.f125844e;
    }

    @Override // com.scichart.drawing.common.u
    public final int getWidth() {
        return this.f125843d;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        if (!this.f125845f && this.f125846g.get() <= 0) {
            try {
                this.f125842c.release();
                this.f125841b.release();
                GLES20.glDeleteTextures(1, new int[]{this.f125840a}, 0);
            } finally {
                this.f125845f = true;
            }
        }
    }
}
