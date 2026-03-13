package com.scichart.drawing.opengl;

import android.opengl.GLES20;
import com.xshield.dc;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
final class C6884m extends C6895y {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f125952m;

    public C6884m() {
        super(dc.m992(-876589229), dc.m985(-85737332));
    }

    @Override // com.scichart.drawing.opengl.C6895y
    protected void b() {
        super.b();
        this.f125952m = GLES20.glGetUniformLocation(this.f125985a, dc.m985(-85732284));
    }
}
