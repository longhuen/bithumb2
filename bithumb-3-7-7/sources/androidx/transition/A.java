package androidx.transition;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
class A<T> extends Property<T, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Property<T, PointF> f27532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PathMeasure f27533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f27534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float[] f27535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PointF f27536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f27537f;

    A(Property<T, PointF> property, Path path) {
        super(Float.class, property.getName());
        this.f27535d = new float[2];
        this.f27536e = new PointF();
        this.f27532a = property;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        this.f27533b = pathMeasure;
        this.f27534c = pathMeasure.getLength();
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float get(T t7) {
        return Float.valueOf(this.f27537f);
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(T t7, Float f7) {
        this.f27537f = f7.floatValue();
        this.f27533b.getPosTan(this.f27534c * f7.floatValue(), this.f27535d, null);
        PointF pointF = this.f27536e;
        float[] fArr = this.f27535d;
        pointF.x = fArr[0];
        pointF.y = fArr[1];
        this.f27532a.set(t7, pointF);
    }
}
