package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.PointF;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class P {
    public static final float a(@NotNull PointF pointF) {
        return pointF.x;
    }

    public static final int b(@NotNull Point point) {
        return point.x;
    }

    public static final float c(@NotNull PointF pointF) {
        return pointF.y;
    }

    public static final int d(@NotNull Point point) {
        return point.y;
    }

    @NotNull
    public static final Point e(@NotNull Point point, float f7) {
        return new Point(Math.round(point.x / f7), Math.round(point.y / f7));
    }

    @NotNull
    public static final PointF f(@NotNull PointF pointF, float f7) {
        return new PointF(pointF.x / f7, pointF.y / f7);
    }

    @NotNull
    public static final Point g(@NotNull Point point, int i7) {
        Point point2 = new Point(point.x, point.y);
        int i8 = -i7;
        point2.offset(i8, i8);
        return point2;
    }

    @NotNull
    public static final Point h(@NotNull Point point, @NotNull Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(-point2.x, -point2.y);
        return point3;
    }

    @NotNull
    public static final PointF i(@NotNull PointF pointF, float f7) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f8 = -f7;
        pointF2.offset(f8, f8);
        return pointF2;
    }

    @NotNull
    public static final PointF j(@NotNull PointF pointF, @NotNull PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(-pointF2.x, -pointF2.y);
        return pointF3;
    }

    @NotNull
    public static final Point k(@NotNull Point point, int i7) {
        Point point2 = new Point(point.x, point.y);
        point2.offset(i7, i7);
        return point2;
    }

    @NotNull
    public static final Point l(@NotNull Point point, @NotNull Point point2) {
        Point point3 = new Point(point.x, point.y);
        point3.offset(point2.x, point2.y);
        return point3;
    }

    @NotNull
    public static final PointF m(@NotNull PointF pointF, float f7) {
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(f7, f7);
        return pointF2;
    }

    @NotNull
    public static final PointF n(@NotNull PointF pointF, @NotNull PointF pointF2) {
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(pointF2.x, pointF2.y);
        return pointF3;
    }

    @NotNull
    public static final Point o(@NotNull Point point, float f7) {
        return new Point(Math.round(point.x * f7), Math.round(point.y * f7));
    }

    @NotNull
    public static final PointF p(@NotNull PointF pointF, float f7) {
        return new PointF(pointF.x * f7, pointF.y * f7);
    }

    @NotNull
    public static final Point q(@NotNull PointF pointF) {
        return new Point((int) pointF.x, (int) pointF.y);
    }

    @NotNull
    public static final PointF r(@NotNull Point point) {
        return new PointF(point);
    }

    @NotNull
    public static final Point s(@NotNull Point point) {
        return new Point(-point.x, -point.y);
    }

    @NotNull
    public static final PointF t(@NotNull PointF pointF) {
        return new PointF(-pointF.x, -pointF.y);
    }
}
