package com.scichart.drawing.opengl;

import android.opengl.EGL14;

/* JADX INFO: loaded from: classes5.dex */
class S {
    public static void a(String str) {
        int iEglGetError = EGL14.eglGetError();
        if (iEglGetError == 12288) {
            return;
        }
        throw new RuntimeException(str + ": EGL error: 0x" + Integer.toHexString(iEglGetError));
    }
}
