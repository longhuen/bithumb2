package com.scichart.drawing.opengl;

import android.opengl.GLES20;
import com.xshield.dc;

/* JADX INFO: loaded from: classes5.dex */
abstract class N extends C6895y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f125890m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f125891n;

    protected N(String str, String str2) {
        super(str, str2);
    }

    @Override // com.scichart.drawing.opengl.C6895y
    protected void b() {
        super.b();
        this.f125890m = GLES20.glGetAttribLocation(this.f125985a, dc.m992(-876558445));
        this.f125891n = GLES20.glGetUniformLocation(this.f125985a, dc.m991(-621320930));
    }
}
