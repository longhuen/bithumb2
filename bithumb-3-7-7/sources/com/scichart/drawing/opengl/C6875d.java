package com.scichart.drawing.opengl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C6875d implements InterfaceC6878g {
    C6875d() {
    }

    @Override // com.scichart.drawing.opengl.InterfaceC6878g
    public EGLSurface a(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Object obj) {
        EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, obj, new int[]{12344}, 0);
        S.a("eglCreateWindowSurface");
        if (eGLSurfaceEglCreateWindowSurface != null) {
            return eGLSurfaceEglCreateWindowSurface;
        }
        throw new RuntimeException("surface was null");
    }

    @Override // com.scichart.drawing.opengl.InterfaceC6878g
    public void b(EGLDisplay eGLDisplay, EGLSurface eGLSurface) {
        EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
    }
}
