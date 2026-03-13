package com.google.android.material.transition;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.NonNull;
import androidx.transition.AbstractC2081z;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends AbstractC2081z {
    private static PointF b(float f7, float f8, float f9, float f10) {
        return f8 > f10 ? new PointF(f9, f8) : new PointF(f7, f10);
    }

    @Override // androidx.transition.AbstractC2081z
    @NonNull
    public Path a(float f7, float f8, float f9, float f10) {
        Path path = new Path();
        path.moveTo(f7, f8);
        PointF pointFB = b(f7, f8, f9, f10);
        path.quadTo(pointFB.x, pointFB.y, f9, f10);
        return path;
    }
}
