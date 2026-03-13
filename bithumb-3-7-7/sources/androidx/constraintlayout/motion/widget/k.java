package androidx.constraintlayout.motion.widget;

import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
abstract class k extends f {

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    protected static final float f13953E = 20.0f;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f13954D = f.f13787f;

    k() {
    }

    @Override // androidx.constraintlayout.motion.widget.f
    void d(HashSet<String> attributes) {
    }

    abstract void o(int layoutWidth, int layoutHeight, float start_x, float start_y, float end_x, float end_y);

    abstract float p();

    abstract float q();

    public abstract boolean r(int layoutWidth, int layoutHeight, RectF start, RectF end, float x7, float y7);

    abstract void s(View view, RectF start, RectF end, float x7, float y7, String[] attribute, float[] value);
}
