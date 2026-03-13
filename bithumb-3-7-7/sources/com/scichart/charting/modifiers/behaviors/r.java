package com.scichart.charting.modifiers.behaviors;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends com.scichart.charting.visuals.layout.d implements h {
    public r(Context context) {
        super(context);
        c(context);
    }

    private void c(Context context) {
        setOrientation(1);
        int iRound = Math.round(TypedValue.applyDimension(1, 4.0f, context.getResources().getDisplayMetrics()));
        setPadding(iRound, iRound, iRound, iRound);
    }

    public r(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context);
    }

    public r(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        c(context);
    }
}
