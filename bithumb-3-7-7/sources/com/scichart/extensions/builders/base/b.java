package com.scichart.extensions.builders.base;

import android.content.Context;
import android.graphics.Typeface;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.scichart.drawing.common.C6864f;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayMetrics f126062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Typeface f126063b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f126064c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f126065d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f126066e;

    public b(Context context) {
        this(context.getResources().getDisplayMetrics());
    }

    public C6864f a() {
        return new C6864f(this.f126063b, this.f126064c, this.f126065d, this.f126066e);
    }

    public b b(boolean z7) {
        this.f126066e = z7;
        return this;
    }

    public b c(@NonNull C6864f c6864f) {
        this.f126063b = c6864f.f125809a;
        this.f126064c = c6864f.f125810b;
        this.f126065d = c6864f.f125811c;
        this.f126066e = c6864f.f125812d;
        return this;
    }

    public b d(int i7) {
        this.f126065d = i7;
        return this;
    }

    public b e(float f7) {
        return f(f7, 2);
    }

    public b f(float f7, int i7) {
        this.f126064c = TypedValue.applyDimension(i7, f7, this.f126062a);
        return this;
    }

    public b g(Typeface typeface) {
        this.f126063b = typeface;
        return this;
    }

    public b(DisplayMetrics displayMetrics) {
        this.f126063b = Typeface.DEFAULT;
        this.f126064c = 16.0f;
        this.f126065d = -16777216;
        this.f126066e = true;
        this.f126062a = displayMetrics;
    }
}
