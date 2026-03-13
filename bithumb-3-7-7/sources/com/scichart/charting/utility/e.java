package com.scichart.charting.utility;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes5.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DisplayMetrics f124056a;

    public e(Context context) {
        this.f124056a = context.getResources().getDisplayMetrics();
    }

    private int f(int i7, float f7) {
        return Math.round(TypedValue.applyDimension(i7, f7, this.f124056a));
    }

    @Override // com.scichart.charting.utility.g
    public int a(float f7) {
        return f(5, f7);
    }

    @Override // com.scichart.charting.utility.g
    public int b(float f7) {
        return f(1, f7);
    }

    @Override // com.scichart.charting.utility.g
    public int c(float f7) {
        return f(3, f7);
    }

    @Override // com.scichart.charting.utility.g
    public int d(float f7) {
        return f(4, f7);
    }

    @Override // com.scichart.charting.utility.g
    public int e(float f7) {
        return f(2, f7);
    }
}
