package com.scichart.charting.visuals.layout;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.scichart.charting.layoutManagers.j;

/* JADX INFO: loaded from: classes5.dex */
public class LayoutableViewGroup extends ViewGroup {
    public LayoutableViewGroup(Context context) {
        super(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void a(View view, int i7, int i8) {
        if (!(view instanceof j)) {
            view.layout(0, 0, i7, i8);
        } else {
            Rect layoutRect = ((j) view).getLayoutRect();
            view.layout(layoutRect.left, layoutRect.top, layoutRect.right, layoutRect.bottom);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z7, int i7, int i8, int i9, int i10) {
        int childCount = getChildCount();
        int i11 = i9 - i7;
        int i12 = i10 - i8;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                a(childAt, i11, i12);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i7, int i8) {
        measureChildren(i7, i8);
        super.onMeasure(i7, i8);
    }

    public LayoutableViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LayoutableViewGroup(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }

    @TargetApi(21)
    public LayoutableViewGroup(Context context, AttributeSet attributeSet, int i7, int i8) {
        super(context, attributeSet, i7, i8);
    }
}
