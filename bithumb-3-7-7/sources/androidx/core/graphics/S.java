package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import kotlin.jvm.internal.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@q0({"SMAP\nRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Rect.kt\nandroidx/core/graphics/RectKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,365:1\n344#1,3:366\n344#1,3:369\n257#1,6:372\n122#1,3:378\n132#1,3:381\n344#1,3:384\n344#1,3:387\n344#1,3:390\n1#2:393\n*S KotlinDebug\n*F\n+ 1 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n191#1:366,3\n192#1:369,3\n251#1:372,6\n268#1:378,3\n273#1:381,3\n313#1:384,3\n314#1:387,3\n358#1:390,3\n*E\n"})
public final class S {
    @NotNull
    public static final Rect A(@NotNull Rect rect, int i7) {
        Rect rect2 = new Rect(rect);
        rect2.top *= i7;
        rect2.left *= i7;
        rect2.right *= i7;
        rect2.bottom *= i7;
        return rect2;
    }

    @NotNull
    public static final RectF B(@NotNull RectF rectF, float f7) {
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f7;
        rectF2.left *= f7;
        rectF2.right *= f7;
        rectF2.bottom *= f7;
        return rectF2;
    }

    @NotNull
    public static final RectF C(@NotNull RectF rectF, int i7) {
        float f7 = i7;
        RectF rectF2 = new RectF(rectF);
        rectF2.top *= f7;
        rectF2.left *= f7;
        rectF2.right *= f7;
        rectF2.bottom *= f7;
        return rectF2;
    }

    @NotNull
    public static final Rect D(@NotNull RectF rectF) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return rect;
    }

    @NotNull
    public static final RectF E(@NotNull Rect rect) {
        return new RectF(rect);
    }

    @NotNull
    public static final Region F(@NotNull Rect rect) {
        return new Region(rect);
    }

    @NotNull
    public static final Region G(@NotNull RectF rectF) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        return new Region(rect);
    }

    @NotNull
    public static final RectF H(@NotNull RectF rectF, @NotNull Matrix matrix) {
        matrix.mapRect(rectF);
        return rectF;
    }

    @NotNull
    public static final Region I(@NotNull Rect rect, @NotNull Rect rect2) {
        Region region = new Region(rect);
        region.op(rect2, Region.Op.XOR);
        return region;
    }

    @NotNull
    public static final Region J(@NotNull RectF rectF, @NotNull RectF rectF2) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        rectF2.roundOut(rect2);
        region.op(rect2, Region.Op.XOR);
        return region;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public static final Rect a(@NotNull Rect rect, @NotNull Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.intersect(rect2);
        return rect3;
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    public static final RectF b(@NotNull RectF rectF, @NotNull RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.intersect(rectF2);
        return rectF3;
    }

    public static final float c(@NotNull RectF rectF) {
        return rectF.left;
    }

    public static final int d(@NotNull Rect rect) {
        return rect.left;
    }

    public static final float e(@NotNull RectF rectF) {
        return rectF.top;
    }

    public static final int f(@NotNull Rect rect) {
        return rect.top;
    }

    public static final float g(@NotNull RectF rectF) {
        return rectF.right;
    }

    public static final int h(@NotNull Rect rect) {
        return rect.right;
    }

    public static final float i(@NotNull RectF rectF) {
        return rectF.bottom;
    }

    public static final int j(@NotNull Rect rect) {
        return rect.bottom;
    }

    public static final boolean k(@NotNull Rect rect, @NotNull Point point) {
        return rect.contains(point.x, point.y);
    }

    public static final boolean l(@NotNull RectF rectF, @NotNull PointF pointF) {
        return rectF.contains(pointF.x, pointF.y);
    }

    @NotNull
    public static final Rect m(@NotNull Rect rect, int i7) {
        Rect rect2 = new Rect(rect);
        int i8 = -i7;
        rect2.offset(i8, i8);
        return rect2;
    }

    @NotNull
    public static final Rect n(@NotNull Rect rect, @NotNull Point point) {
        Rect rect2 = new Rect(rect);
        rect2.offset(-point.x, -point.y);
        return rect2;
    }

    @NotNull
    public static final RectF o(@NotNull RectF rectF, float f7) {
        RectF rectF2 = new RectF(rectF);
        float f8 = -f7;
        rectF2.offset(f8, f8);
        return rectF2;
    }

    @NotNull
    public static final RectF p(@NotNull RectF rectF, @NotNull PointF pointF) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(-pointF.x, -pointF.y);
        return rectF2;
    }

    @NotNull
    public static final Region q(@NotNull Rect rect, @NotNull Rect rect2) {
        Region region = new Region(rect);
        region.op(rect2, Region.Op.DIFFERENCE);
        return region;
    }

    @NotNull
    public static final Region r(@NotNull RectF rectF, @NotNull RectF rectF2) {
        Rect rect = new Rect();
        rectF.roundOut(rect);
        Region region = new Region(rect);
        Rect rect2 = new Rect();
        rectF2.roundOut(rect2);
        region.op(rect2, Region.Op.DIFFERENCE);
        return region;
    }

    @NotNull
    public static final Rect s(@NotNull Rect rect, @NotNull Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    @NotNull
    public static final RectF t(@NotNull RectF rectF, @NotNull RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }

    @NotNull
    public static final Rect u(@NotNull Rect rect, int i7) {
        Rect rect2 = new Rect(rect);
        rect2.offset(i7, i7);
        return rect2;
    }

    @NotNull
    public static final Rect v(@NotNull Rect rect, @NotNull Point point) {
        Rect rect2 = new Rect(rect);
        rect2.offset(point.x, point.y);
        return rect2;
    }

    @NotNull
    public static final Rect w(@NotNull Rect rect, @NotNull Rect rect2) {
        Rect rect3 = new Rect(rect);
        rect3.union(rect2);
        return rect3;
    }

    @NotNull
    public static final RectF x(@NotNull RectF rectF, float f7) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(f7, f7);
        return rectF2;
    }

    @NotNull
    public static final RectF y(@NotNull RectF rectF, @NotNull PointF pointF) {
        RectF rectF2 = new RectF(rectF);
        rectF2.offset(pointF.x, pointF.y);
        return rectF2;
    }

    @NotNull
    public static final RectF z(@NotNull RectF rectF, @NotNull RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        rectF3.union(rectF2);
        return rectF3;
    }
}
