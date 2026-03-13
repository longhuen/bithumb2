package com.scichart.drawing.opengl;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import androidx.work.C2142f;
import com.scichart.core.framework.AbstractC6828a;
import com.xshield.dc;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
final class C extends AbstractC6828a implements com.scichart.drawing.common.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f125830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f125831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f125832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.scichart.drawing.common.J f125833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f125834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AtomicInteger f125835f;

    public C(int i7, int i8, com.scichart.drawing.common.J j7) {
        this.f125834e = false;
        this.f125835f = new AtomicInteger(0);
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i9 = iArr[0];
        if (i9 == 0) {
            throw new RuntimeException("Error loading texture.");
        }
        this.f125830a = i9;
        this.f125831b = i7;
        this.f125832c = i8;
        this.f125833d = j7;
        GLES20.glBindTexture(3553, i9);
        int i10 = j7.f125793a;
        GLES20.glTexParameteri(3553, 10241, i10);
        GLES20.glTexParameteri(3553, C2142f.f30649d, i10);
        GLES20.glTexParameterf(3553, 10242, 33071.0f);
        GLES20.glTexParameterf(3553, 10243, 33071.0f);
        GLES20.glTexImage2D(3553, 0, 6408, i7, i8, 0, 6408, 5121, null);
    }

    public void E() {
        this.f125835f.decrementAndGet();
    }

    public void L() {
        this.f125835f.incrementAndGet();
    }

    @Override // com.scichart.drawing.common.p
    public com.scichart.drawing.common.J Z3() {
        return this.f125833d;
    }

    @Override // com.scichart.drawing.common.u
    public int getHeight() {
        return this.f125832c;
    }

    @Override // com.scichart.drawing.common.u
    public int getWidth() {
        return this.f125831b;
    }

    @Override // com.scichart.core.framework.InterfaceC6832e
    public void h() {
        if (!this.f125834e && this.f125835f.get() <= 0) {
            try {
                GLES20.glDeleteTextures(1, new int[]{this.f125830a}, 0);
            } finally {
                this.f125834e = true;
            }
        }
    }

    public C(Bitmap bitmap) {
        this.f125834e = false;
        this.f125835f = new AtomicInteger(0);
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i7 = iArr[0];
        if (i7 != 0) {
            this.f125830a = i7;
            this.f125831b = bitmap.getWidth();
            this.f125832c = bitmap.getHeight();
            GLES20.glBindTexture(3553, i7);
            GLES20.glTexParameteri(3553, 10241, 9728);
            GLES20.glTexParameteri(3553, C2142f.f30649d, 9728);
            GLES20.glTexParameterf(3553, 10242, 33071.0f);
            GLES20.glTexParameterf(3553, 10243, 33071.0f);
            GLUtils.texImage2D(3553, 0, 6408, bitmap, 0);
            return;
        }
        throw new RuntimeException(dc.m998(2051966487));
    }

    public C(Bitmap bitmap, RectF rectF) {
        this(com.scichart.drawing.utility.b.a(bitmap, rectF));
    }
}
