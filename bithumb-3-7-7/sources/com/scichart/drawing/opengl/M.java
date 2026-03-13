package com.scichart.drawing.opengl;

import android.opengl.GLES20;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
final class M extends C6895y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f125854m;

    public M() {
        super(dc.m992(-876589229), dc.m998(2051985775));
    }

    @Override // com.scichart.drawing.opengl.C6895y
    protected void b() {
        super.b();
        this.f125854m = GLES20.glGetUniformLocation(this.f125985a, dc.m991(-621315306));
    }
}
