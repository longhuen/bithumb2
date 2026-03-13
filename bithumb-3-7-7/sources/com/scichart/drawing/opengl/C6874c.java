package com.scichart.drawing.opengl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C6874c implements InterfaceC6877f {
    C6874c() {
    }

    @Override // com.scichart.drawing.opengl.InterfaceC6877f
    public EGLContext a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, EnumC6889s enumC6889s) {
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(eGLDisplay, eGLConfig, EGL14.EGL_NO_CONTEXT, enumC6889s.b(), 0);
        S.a("eglCreateContext");
        return eGLContextEglCreateContext;
    }

    @Override // com.scichart.drawing.opengl.InterfaceC6877f
    public void b(EGLDisplay eGLDisplay, EGLContext eGLContext) {
        EGL14.eglDestroyContext(eGLDisplay, eGLContext);
    }
}
