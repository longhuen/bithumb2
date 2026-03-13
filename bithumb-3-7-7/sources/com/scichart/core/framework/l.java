package com.scichart.core.framework;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes5.dex */
public interface l extends InterfaceC6833f, InterfaceC6831d {
    Drawable getBackground();

    int getHeight();

    ViewGroup.LayoutParams getLayoutParams();

    int getPaddingBottom();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingTop();

    int getVisibility();

    int getWidth();

    void invalidate();

    void postInvalidate();

    void requestLayout();

    void setLayoutParams(ViewGroup.LayoutParams layoutParams);

    void setVisibility(int i7);
}
