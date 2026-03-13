package com.scichart.drawing.opengl;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import com.xshield.dc;

/* JADX INFO: renamed from: com.scichart.drawing.opengl.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
class C6872a implements InterfaceC6876e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f125924a;

    public C6872a(int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.f125924a = new int[]{12339, i7, 12324, i8, 12323, i9, 12322, i10, 12321, i11, 12325, i12, 12326, i13, 12352, 4, 12344};
    }

    @Override // com.scichart.drawing.opengl.InterfaceC6876e
    public EGLConfig a(EGLDisplay eGLDisplay) {
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (EGL14.eglChooseConfig(eGLDisplay, this.f125924a, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            return eGLConfigArr[0];
        }
        throw new IllegalArgumentException(dc.m992(-876589797));
    }
}
