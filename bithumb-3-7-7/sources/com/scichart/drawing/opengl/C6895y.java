package com.scichart.drawing.opengl;

import android.opengl.GLES20;
import com.xshield.dc;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C6895y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f125985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f125986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f125987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f125988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f125989e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f125990f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f125991g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f125992h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f125993i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f125994j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f125995k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f125996l;

    C6895y(String str, String str2) {
        this.f125995k = str;
        this.f125996l = str2;
    }

    private static int c(int i7, String str) {
        int iGlCreateShader = GLES20.glCreateShader(i7);
        GLES20.glShaderSource(iGlCreateShader, str);
        GLES20.glCompileShader(iGlCreateShader);
        return iGlCreateShader;
    }

    private void e() {
        if (this.f125994j) {
            return;
        }
        b();
    }

    public final void a() {
        e();
        GLES20.glUseProgram(this.f125985a);
    }

    protected void b() {
        this.f125986b = c(35633, this.f125995k);
        this.f125987c = c(35632, this.f125996l);
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.f125985a = iGlCreateProgram;
        GLES20.glAttachShader(iGlCreateProgram, this.f125986b);
        GLES20.glAttachShader(this.f125985a, this.f125987c);
        GLES20.glLinkProgram(this.f125985a);
        this.f125988d = GLES20.glGetAttribLocation(this.f125985a, dc.m996(-61727998));
        this.f125990f = GLES20.glGetAttribLocation(this.f125985a, dc.m986(1246900248));
        this.f125993i = GLES20.glGetUniformLocation(this.f125985a, dc.m997(-719644547));
        this.f125989e = GLES20.glGetUniformLocation(this.f125985a, dc.m986(1246900392));
        this.f125991g = GLES20.glGetUniformLocation(this.f125985a, dc.m991(-621324490));
        this.f125992h = GLES20.glGetUniformLocation(this.f125985a, dc.m992(-876545389));
        this.f125994j = true;
    }

    public final void d() {
        if (this.f125994j) {
            GLES20.glDeleteShader(this.f125986b);
            GLES20.glDeleteShader(this.f125987c);
            GLES20.glDeleteProgram(this.f125985a);
            this.f125994j = false;
        }
    }
}
