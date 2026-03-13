package com.scichart.charting.visuals.layout;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.scichart.core.utility.e;

/* JADX INFO: loaded from: classes5.dex */
public class e extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f124760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f124761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f124762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Matrix f124763d;

    public e(Context context) {
        super(context);
        this.f124760a = 0.0f;
        this.f124761b = new e.c(this);
        this.f124762c = new RectF();
        this.f124763d = new Matrix();
    }

    private boolean a() {
        return this.f124760a != 0.0f;
    }

    private void c(MotionEvent motionEvent) {
        this.f124763d.setRotate(-this.f124760a, getWidth() / 2.0f, getHeight() / 2.0f);
        float[] fArr = {motionEvent.getX(), motionEvent.getY()};
        this.f124763d.mapPoints(fArr);
        motionEvent.setLocation(fArr[0], fArr[1]);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        c(motionEvent);
        return super.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        c(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.LayoutParams(-1, -1);
    }

    public final float getRotationAngle() {
        return this.f124760a;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int i11 = (i9 - paddingRight) - (i7 + paddingLeft);
        int paddingBottom = (i10 - getPaddingBottom()) - (i8 + paddingTop);
        int i12 = 0;
        if (!a()) {
            int childCount = getChildCount();
            while (i12 < childCount) {
                View childAt = getChildAt(i12);
                if (childAt.getVisibility() != 8) {
                    childAt.layout(paddingLeft, paddingTop, i11 + paddingLeft, paddingBottom + paddingTop);
                }
                i12++;
            }
            return;
        }
        int i13 = paddingLeft + (i11 / 2);
        int i14 = paddingTop + (paddingBottom / 2);
        int childCount2 = getChildCount();
        while (i12 < childCount2) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8) {
                int measuredWidth = childAt2.getMeasuredWidth() / 2;
                int measuredHeight = childAt2.getMeasuredHeight() / 2;
                childAt2.layout(i13 - measuredWidth, i14 - measuredHeight, measuredWidth + i13, measuredHeight + i14);
            }
            i12++;
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        int childCount = getChildCount();
        int iMax = 0;
        int iMax2 = 0;
        int iCombineMeasuredStates = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                measureChild(childAt, i7, i8);
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                iMax2 = Math.max(iMax2, measuredWidth);
                iMax = Math.max(iMax, measuredHeight);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                childAt.setPivotX(measuredWidth / 2);
                childAt.setPivotY(measuredHeight / 2);
                childAt.setRotation(this.f124760a);
            }
        }
        int iMax3 = Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight());
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i7, iCombineMeasuredStates);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iMax3, i8, iCombineMeasuredStates << 16);
        if (a()) {
            float f7 = iResolveSizeAndState;
            float f8 = iResolveSizeAndState2;
            this.f124763d.setRotate(this.f124760a, f7 / 2.0f, f8 / 2.0f);
            this.f124762c.set(0.0f, 0.0f, f7, f8);
            this.f124763d.mapRect(this.f124762c);
            iResolveSizeAndState = Math.round(this.f124762c.width());
            iResolveSizeAndState2 = Math.round(this.f124762c.height());
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    public final void setRotationAngle(float f7) {
        if (this.f124760a == f7) {
            return;
        }
        this.f124760a = f7;
        com.scichart.core.utility.e.e(this.f124761b);
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f124760a = 0.0f;
        this.f124761b = new e.c(this);
        this.f124762c = new RectF();
        this.f124763d = new Matrix();
    }

    public e(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.f124760a = 0.0f;
        this.f124761b = new e.c(this);
        this.f124762c = new RectF();
        this.f124763d = new Matrix();
    }

    @TargetApi(21)
    public e(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
        this.f124760a = 0.0f;
        this.f124761b = new e.c(this);
        this.f124762c = new RectF();
        this.f124763d = new Matrix();
    }
}
