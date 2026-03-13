package com.scichart.extensions3d.builders;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.scichart.charting3d.visuals.pointMarkers.BasePointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.CubePointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.CustomPointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.CylinderPointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.EllipsePointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.PixelPointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.PyramidPointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.QuadPointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.SpherePointMarker3D;
import com.scichart.charting3d.visuals.pointMarkers.TrianglePointMarker3D;

/* JADX INFO: loaded from: classes5.dex */
public class d<T extends BasePointMarker3D> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f126117a;

    public static class a extends d<CubePointMarker3D> {
        a() {
            super(new CubePointMarker3D());
        }
    }

    public static class b extends d<CustomPointMarker3D> {
        b(@NonNull Bitmap bitmap) {
            super(new CustomPointMarker3D(bitmap));
        }
    }

    public static class c extends d<CylinderPointMarker3D> {
        c() {
            super(new CylinderPointMarker3D());
        }
    }

    /* JADX INFO: renamed from: com.scichart.extensions3d.builders.d$d, reason: collision with other inner class name */
    public static class C1008d extends d<EllipsePointMarker3D> {
        C1008d() {
            super(new EllipsePointMarker3D());
        }
    }

    public static class e extends d<PixelPointMarker3D> {
        e() {
            super(new PixelPointMarker3D());
        }
    }

    public static class f extends d<PyramidPointMarker3D> {
        f() {
            super(new PyramidPointMarker3D());
        }
    }

    public static class g extends d<QuadPointMarker3D> {
        g() {
            super(new QuadPointMarker3D());
        }
    }

    public static class h extends d<SpherePointMarker3D> {
        h() {
            super(new SpherePointMarker3D());
        }
    }

    public static class i extends d<TrianglePointMarker3D> {
        i() {
            super(new TrianglePointMarker3D());
        }
    }

    d(T t7) {
        this.f126117a = t7;
    }

    public T a() {
        return this.f126117a;
    }

    public d<T> b(int i7) {
        this.f126117a.setFill(i7);
        return this;
    }

    public d<T> c(float f7) {
        this.f126117a.setSize(f7);
        return this;
    }
}
