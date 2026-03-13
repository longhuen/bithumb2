package com.bithumb.bithumbchart.modifier;

import android.view.ScaleGestureDetector;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double f44113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f44114b;

    public abstract void a(@NotNull ScaleGestureDetector scaleGestureDetector);

    public final double b() {
        return this.f44113a;
    }

    public final double c() {
        return this.f44114b;
    }

    public final void d(double d7) {
        this.f44113a = d7;
    }

    public final void e(double d7) {
        this.f44114b = d7;
    }
}
