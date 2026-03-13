package androidx.transition;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: renamed from: androidx.transition.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C2080y {
    private C2080y() {
    }

    static <T> ObjectAnimator a(T t7, Property<T, PointF> property, Path path) {
        return ObjectAnimator.ofObject(t7, property, (TypeConverter) null, path);
    }
}
