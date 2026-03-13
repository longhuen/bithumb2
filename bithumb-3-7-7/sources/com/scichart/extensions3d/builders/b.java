package com.scichart.extensions3d.builders;

import androidx.annotation.NonNull;
import com.scichart.charting3d.common.math.Vector3;
import com.scichart.charting3d.visuals.camera.Camera3D;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Camera3D f126112a = new Camera3D();

    b() {
    }

    public final Camera3D a() {
        return this.f126112a;
    }

    public final b b(float f7, float f8, float f9) {
        return c(new Vector3(f7, f8, f9));
    }

    public final b c(@NonNull Vector3 vector3) {
        this.f126112a.setPosition(vector3);
        return this;
    }

    public final b d(float f7, float f8, float f9) {
        return e(new Vector3(f7, f8, f9));
    }

    public final b e(@NonNull Vector3 vector3) {
        this.f126112a.setTarget(vector3);
        return this;
    }

    public final b f(boolean z7) {
        this.f126112a.setZoomToFitOnAttach(z7);
        return this;
    }
}
