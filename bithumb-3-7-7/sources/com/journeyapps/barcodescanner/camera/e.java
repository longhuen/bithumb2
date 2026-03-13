package com.journeyapps.barcodescanner.camera;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.SurfaceHolder;
import com.xshield.dc;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SurfaceHolder f106302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SurfaceTexture f106303b;

    public e(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == null) {
            throw new IllegalArgumentException(dc.m986(1246868784));
        }
        this.f106302a = surfaceHolder;
    }

    public SurfaceHolder a() {
        return this.f106302a;
    }

    public SurfaceTexture b() {
        return this.f106303b;
    }

    public void c(Camera camera) throws IOException {
        SurfaceHolder surfaceHolder = this.f106302a;
        if (surfaceHolder != null) {
            camera.setPreviewDisplay(surfaceHolder);
        } else {
            camera.setPreviewTexture(this.f106303b);
        }
    }

    public e(SurfaceTexture surfaceTexture) {
        if (surfaceTexture != null) {
            this.f106303b = surfaceTexture;
            return;
        }
        throw new IllegalArgumentException(dc.m986(1246868016));
    }
}
