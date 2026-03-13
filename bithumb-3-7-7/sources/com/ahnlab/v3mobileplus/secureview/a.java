package com.ahnlab.v3mobileplus.secureview;

import android.app.Activity;
import android.graphics.Rect;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f33614b = 150;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f33615a;

    /* JADX INFO: renamed from: com.ahnlab.v3mobileplus.secureview.a$a, reason: collision with other inner class name */
    class ViewTreeObserverOnGlobalLayoutListenerC0280a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f33616a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f33617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f33618c;

        ViewTreeObserverOnGlobalLayoutListenerC0280a(Activity activity) {
            this.f33618c = activity;
            this.f33617b = activity.getWindow().getDecorView().getHeight();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f33618c.getWindow().getDecorView().getWindowVisibleDisplayFrame(this.f33616a);
            int iHeight = this.f33616a.height();
            int i7 = this.f33617b;
            if (i7 == 0) {
                this.f33617b = iHeight;
                return;
            }
            if (i7 > iHeight + 150) {
                a.this.a(true);
            } else if (i7 + 150 < iHeight) {
                a.this.a(false);
            }
            this.f33617b = iHeight;
        }
    }

    abstract void a(boolean z7);

    void b(Activity activity) {
        this.f33615a = new ViewTreeObserverOnGlobalLayoutListenerC0280a(activity);
        activity.getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(this.f33615a);
    }

    void c(Activity activity) {
        activity.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.f33615a);
    }
}
