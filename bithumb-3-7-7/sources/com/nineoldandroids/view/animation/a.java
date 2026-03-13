package com.nineoldandroids.view.animation;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Animation {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final boolean f118223q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final WeakHashMap<View, a> f118224r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f118225a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f118227c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f118229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f118230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f118231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f118232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f118233i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f118236l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f118237m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Camera f118226b = new Camera();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f118228d = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f118234j = 1.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f118235k = 1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final RectF f118238n = new RectF();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final RectF f118239o = new RectF();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Matrix f118240p = new Matrix();

    static {
        f118223q = Integer.valueOf(Build.VERSION.SDK).intValue() < 11;
        f118224r = new WeakHashMap<>();
    }

    private a(View view) {
        setDuration(0L);
        setFillAfter(true);
        view.setAnimation(this);
        this.f118225a = new WeakReference<>(view);
    }

    private void I(Matrix matrix, View view) {
        float width = view.getWidth();
        float height = view.getHeight();
        boolean z7 = this.f118227c;
        float f7 = z7 ? this.f118229e : width / 2.0f;
        float f8 = z7 ? this.f118230f : height / 2.0f;
        float f9 = this.f118231g;
        float f10 = this.f118232h;
        float f11 = this.f118233i;
        if (f9 != 0.0f || f10 != 0.0f || f11 != 0.0f) {
            Camera camera = this.f118226b;
            camera.save();
            camera.rotateX(f9);
            camera.rotateY(f10);
            camera.rotateZ(-f11);
            camera.getMatrix(matrix);
            camera.restore();
            matrix.preTranslate(-f7, -f8);
            matrix.postTranslate(f7, f8);
        }
        float f12 = this.f118234j;
        float f13 = this.f118235k;
        if (f12 != 1.0f || f13 != 1.0f) {
            matrix.postScale(f12, f13);
            matrix.postTranslate((-(f7 / width)) * ((f12 * width) - width), (-(f8 / height)) * ((f13 * height) - height));
        }
        matrix.postTranslate(this.f118236l, this.f118237m);
    }

    public static a J(View view) {
        WeakHashMap<View, a> weakHashMap = f118224r;
        a aVar = weakHashMap.get(view);
        if (aVar != null && aVar == view.getAnimation()) {
            return aVar;
        }
        a aVar2 = new a(view);
        weakHashMap.put(view, aVar2);
        return aVar2;
    }

    private void a(RectF rectF, View view) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        Matrix matrix = this.f118240p;
        matrix.reset();
        I(matrix, view);
        this.f118240p.mapRect(rectF);
        rectF.offset(view.getLeft(), view.getTop());
        float f7 = rectF.right;
        float f8 = rectF.left;
        if (f7 < f8) {
            rectF.right = f8;
            rectF.left = f7;
        }
        float f9 = rectF.bottom;
        float f10 = rectF.top;
        if (f9 < f10) {
            rectF.top = f9;
            rectF.bottom = f10;
        }
    }

    private void p() {
        View view = this.f118225a.get();
        if (view == null || view.getParent() == null) {
            return;
        }
        RectF rectF = this.f118239o;
        a(rectF, view);
        rectF.union(this.f118238n);
        ((View) view.getParent()).invalidate((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
    }

    private void q() {
        View view = this.f118225a.get();
        if (view != null) {
            a(this.f118238n, view);
        }
    }

    public void A(int i7) {
        View view = this.f118225a.get();
        if (view != null) {
            view.scrollTo(i7, view.getScrollY());
        }
    }

    public void D(int i7) {
        View view = this.f118225a.get();
        if (view != null) {
            view.scrollTo(view.getScrollX(), i7);
        }
    }

    public void E(float f7) {
        if (this.f118236l != f7) {
            q();
            this.f118236l = f7;
            p();
        }
    }

    public void F(float f7) {
        if (this.f118237m != f7) {
            q();
            this.f118237m = f7;
            p();
        }
    }

    public void G(float f7) {
        if (this.f118225a.get() != null) {
            E(f7 - r0.getLeft());
        }
    }

    public void H(float f7) {
        if (this.f118225a.get() != null) {
            F(f7 - r0.getTop());
        }
    }

    @Override // android.view.animation.Animation
    protected void applyTransformation(float f7, Transformation transformation) {
        View view = this.f118225a.get();
        if (view != null) {
            transformation.setAlpha(this.f118228d);
            I(transformation.getMatrix(), view);
        }
    }

    public float b() {
        return this.f118228d;
    }

    public float c() {
        return this.f118229e;
    }

    public float d() {
        return this.f118230f;
    }

    public float e() {
        return this.f118233i;
    }

    public float f() {
        return this.f118231g;
    }

    public float g() {
        return this.f118232h;
    }

    public float h() {
        return this.f118234j;
    }

    public float i() {
        return this.f118235k;
    }

    public int j() {
        View view = this.f118225a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollX();
    }

    public int k() {
        View view = this.f118225a.get();
        if (view == null) {
            return 0;
        }
        return view.getScrollY();
    }

    public float l() {
        return this.f118236l;
    }

    public float m() {
        return this.f118237m;
    }

    public float n() {
        if (this.f118225a.get() == null) {
            return 0.0f;
        }
        return r0.getLeft() + this.f118236l;
    }

    public float o() {
        if (this.f118225a.get() == null) {
            return 0.0f;
        }
        return r0.getTop() + this.f118237m;
    }

    public void r(float f7) {
        if (this.f118228d != f7) {
            this.f118228d = f7;
            View view = this.f118225a.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public void s(float f7) {
        if (this.f118227c && this.f118229e == f7) {
            return;
        }
        q();
        this.f118227c = true;
        this.f118229e = f7;
        p();
    }

    public void t(float f7) {
        if (this.f118227c && this.f118230f == f7) {
            return;
        }
        q();
        this.f118227c = true;
        this.f118230f = f7;
        p();
    }

    public void u(float f7) {
        if (this.f118233i != f7) {
            q();
            this.f118233i = f7;
            p();
        }
    }

    public void v(float f7) {
        if (this.f118231g != f7) {
            q();
            this.f118231g = f7;
            p();
        }
    }

    public void w(float f7) {
        if (this.f118232h != f7) {
            q();
            this.f118232h = f7;
            p();
        }
    }

    public void x(float f7) {
        if (this.f118234j != f7) {
            q();
            this.f118234j = f7;
            p();
        }
    }

    public void z(float f7) {
        if (this.f118235k != f7) {
            q();
            this.f118235k = f7;
            p();
        }
    }
}
