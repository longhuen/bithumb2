package com.raon.lockmodule.patternlock;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes4.dex */
class pat_za implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ float f122021h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ PatternView f122022i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ float f122023m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ float f122024o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ pat_ya f122025p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ float f122026q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ float f122027r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final /* synthetic */ float f122028v;

    pat_za(PatternView patternView, pat_ya pat_yaVar, float f7, float f8, float f9, float f10, float f11, float f12) {
        this.f122022i = patternView;
        this.f122025p = pat_yaVar;
        this.f122023m = f7;
        this.f122027r = f8;
        this.f122026q = f9;
        this.f122028v = f10;
        this.f122024o = f11;
        this.f122021h = f12;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        pat_ya pat_yaVar = this.f122025p;
        float f7 = 1.0f - fFloatValue;
        pat_yaVar.f122013h = (this.f122023m * f7) + (this.f122027r * fFloatValue);
        pat_yaVar.f122019r = (this.f122026q * f7) + (this.f122028v * fFloatValue);
        pat_yaVar.f122020v = (this.f122022i.mDotSize / 2) * ((f7 * this.f122024o) + (fFloatValue * this.f122021h));
        this.f122022i.invalidate();
    }
}
