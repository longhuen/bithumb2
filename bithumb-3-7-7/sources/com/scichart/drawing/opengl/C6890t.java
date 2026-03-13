package com.scichart.drawing.opengl;

import android.opengl.GLES20;
import com.xshield.dc;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C6890t extends C6895y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f125965m;

    public C6890t() {
        super(dc.m992(-876589229), dc.m986(1246903152));
    }

    @Override // com.scichart.drawing.opengl.C6895y
    protected void b() {
        super.b();
        this.f125965m = GLES20.glGetUniformLocation(this.f125985a, dc.m991(-621315306));
    }
}
