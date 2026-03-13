package com.scichart.charting.visuals.layout;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.scichart.core.utility.e;

/* JADX INFO: loaded from: classes5.dex */
public class RotateLinearLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f124733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f124734b;

    public RotateLinearLayout(Context context) {
        super(context);
        this.f124733a = false;
        this.f124734b = new e.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (!this.f124733a) {
            super.dispatchDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(getWidth(), 0.0f);
        canvas.rotate(90.0f);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final boolean getShouldRotate() {
        return this.f124733a;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        if (this.f124733a) {
            super.onLayout(z7, i7, i8, (i10 + i7) - i8, (i9 + i8) - i7);
        } else {
            super.onLayout(z7, i7, i8, i9, i10);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i7, int i8) {
        super.onMeasure(i7, i8);
        if (this.f124733a) {
            setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void setShouldRotate(boolean z7) {
        if (this.f124733a == z7) {
            return;
        }
        this.f124733a = z7;
        com.scichart.core.utility.e.e(this.f124734b);
    }

    public RotateLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f124733a = false;
        this.f124734b = new e.c(this);
    }

    public RotateLinearLayout(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f124733a = false;
        this.f124734b = new e.c(this);
    }

    @TargetApi(21)
    public RotateLinearLayout(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f124733a = false;
        this.f124734b = new e.c(this);
    }
}
