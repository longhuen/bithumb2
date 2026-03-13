package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.InterfaceC1523x;
import androidx.annotation.P;
import com.airbnb.lottie.C2182k;
import com.bithumb.bithumbchart.common.C2237a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes.dex */
public class a<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f36372q = -3987645.8f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f36373r = 784923401;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @P
    private final C2182k f36374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @P
    public final T f36375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @P
    public T f36376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @P
    public final Interpolator f36377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @P
    public final Interpolator f36378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @P
    public final Interpolator f36379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f36380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @P
    public Float f36381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f36382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f36383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f36384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f36385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f36386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f36387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f36388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f36389p;

    public a(C2182k c2182k, @P T t7, @P T t8, @P Interpolator interpolator, float f7, @P Float f8) {
        this.f36382i = f36372q;
        this.f36383j = f36372q;
        this.f36384k = f36373r;
        this.f36385l = f36373r;
        this.f36386m = Float.MIN_VALUE;
        this.f36387n = Float.MIN_VALUE;
        this.f36388o = null;
        this.f36389p = null;
        this.f36374a = c2182k;
        this.f36375b = t7;
        this.f36376c = t8;
        this.f36377d = interpolator;
        this.f36378e = null;
        this.f36379f = null;
        this.f36380g = f7;
        this.f36381h = f8;
    }

    public boolean a(@InterfaceC1523x(from = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, to = C2237a.f41707b) float f7) {
        return f7 >= e() && f7 < b();
    }

    public float b() {
        if (this.f36374a == null) {
            return 1.0f;
        }
        if (this.f36387n == Float.MIN_VALUE) {
            if (this.f36381h == null) {
                this.f36387n = 1.0f;
            } else {
                this.f36387n = e() + ((this.f36381h.floatValue() - this.f36380g) / this.f36374a.e());
            }
        }
        return this.f36387n;
    }

    public float c() {
        if (this.f36383j == f36372q) {
            this.f36383j = ((Float) this.f36376c).floatValue();
        }
        return this.f36383j;
    }

    public int d() {
        if (this.f36385l == f36373r) {
            this.f36385l = ((Integer) this.f36376c).intValue();
        }
        return this.f36385l;
    }

    public float e() {
        C2182k c2182k = this.f36374a;
        if (c2182k == null) {
            return 0.0f;
        }
        if (this.f36386m == Float.MIN_VALUE) {
            this.f36386m = (this.f36380g - c2182k.r()) / this.f36374a.e();
        }
        return this.f36386m;
    }

    public float f() {
        if (this.f36382i == f36372q) {
            this.f36382i = ((Float) this.f36375b).floatValue();
        }
        return this.f36382i;
    }

    public int g() {
        if (this.f36384k == f36373r) {
            this.f36384k = ((Integer) this.f36375b).intValue();
        }
        return this.f36384k;
    }

    public boolean h() {
        return this.f36377d == null && this.f36378e == null && this.f36379f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f36375b + ", endValue=" + this.f36376c + ", startFrame=" + this.f36380g + ", endFrame=" + this.f36381h + ", interpolator=" + this.f36377d + '}';
    }

    public a(C2182k c2182k, @P T t7, @P T t8, @P Interpolator interpolator, @P Interpolator interpolator2, float f7, @P Float f8) {
        this.f36382i = f36372q;
        this.f36383j = f36372q;
        this.f36384k = f36373r;
        this.f36385l = f36373r;
        this.f36386m = Float.MIN_VALUE;
        this.f36387n = Float.MIN_VALUE;
        this.f36388o = null;
        this.f36389p = null;
        this.f36374a = c2182k;
        this.f36375b = t7;
        this.f36376c = t8;
        this.f36377d = null;
        this.f36378e = interpolator;
        this.f36379f = interpolator2;
        this.f36380g = f7;
        this.f36381h = f8;
    }

    protected a(C2182k c2182k, @P T t7, @P T t8, @P Interpolator interpolator, @P Interpolator interpolator2, @P Interpolator interpolator3, float f7, @P Float f8) {
        this.f36382i = f36372q;
        this.f36383j = f36372q;
        this.f36384k = f36373r;
        this.f36385l = f36373r;
        this.f36386m = Float.MIN_VALUE;
        this.f36387n = Float.MIN_VALUE;
        this.f36388o = null;
        this.f36389p = null;
        this.f36374a = c2182k;
        this.f36375b = t7;
        this.f36376c = t8;
        this.f36377d = interpolator;
        this.f36378e = interpolator2;
        this.f36379f = interpolator3;
        this.f36380g = f7;
        this.f36381h = f8;
    }

    public a(T t7) {
        this.f36382i = f36372q;
        this.f36383j = f36372q;
        this.f36384k = f36373r;
        this.f36385l = f36373r;
        this.f36386m = Float.MIN_VALUE;
        this.f36387n = Float.MIN_VALUE;
        this.f36388o = null;
        this.f36389p = null;
        this.f36374a = null;
        this.f36375b = t7;
        this.f36376c = t7;
        this.f36377d = null;
        this.f36378e = null;
        this.f36379f = null;
        this.f36380g = Float.MIN_VALUE;
        this.f36381h = Float.valueOf(Float.MAX_VALUE);
    }
}
