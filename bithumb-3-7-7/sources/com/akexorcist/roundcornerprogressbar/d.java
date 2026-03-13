package com.akexorcist.roundcornerprogressbar;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
class d implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ TextRoundCornerProgressBar f36560a;

    d(TextRoundCornerProgressBar textRoundCornerProgressBar) {
        this.f36560a = textRoundCornerProgressBar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        TextRoundCornerProgressBar.access$000(this.f36560a).getViewTreeObserver().removeOnGlobalLayoutListener(this);
        TextRoundCornerProgressBar.access$000(this.f36560a).setVisibility(0);
    }
}
