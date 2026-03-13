package com.scichart.charting.modifiers.behaviors;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes5.dex */
public class CursorModifierTooltip extends r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f123733b;

    public CursorModifierTooltip(Context context) {
        super(context);
    }

    private int d(GradientDrawable gradientDrawable) {
        try {
            Field declaredField = gradientDrawable.getClass().getDeclaredField("mFillPaint");
            declaredField.setAccessible(true);
            return ((Paint) declaredField.get(gradientDrawable)).getColor();
        } catch (Exception e7) {
            com.scichart.core.utility.p.b().a(e7);
            return 0;
        }
    }

    @Override // com.scichart.charting.modifiers.behaviors.h
    public int getTooltipContainerBackgroundColor() {
        return this.f123733b;
    }

    @Override // D4.b
    public void q1(D4.a aVar) {
        setBackgroundResource(aVar.R0());
        this.f123733b = d((GradientDrawable) getBackground());
    }

    public CursorModifierTooltip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CursorModifierTooltip(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
    }
}
