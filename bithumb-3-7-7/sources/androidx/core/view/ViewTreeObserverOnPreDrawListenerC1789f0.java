package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: androidx.core.view.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnPreDrawListenerC1789f0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f19481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f19482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f19483c;

    private ViewTreeObserverOnPreDrawListenerC1789f0(View view, Runnable runnable) {
        this.f19481a = view;
        this.f19482b = view.getViewTreeObserver();
        this.f19483c = runnable;
    }

    @NonNull
    public static ViewTreeObserverOnPreDrawListenerC1789f0 a(@NonNull View view, @NonNull Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        ViewTreeObserverOnPreDrawListenerC1789f0 viewTreeObserverOnPreDrawListenerC1789f0 = new ViewTreeObserverOnPreDrawListenerC1789f0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC1789f0);
        view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC1789f0);
        return viewTreeObserverOnPreDrawListenerC1789f0;
    }

    public void b() {
        if (this.f19482b.isAlive()) {
            this.f19482b.removeOnPreDrawListener(this);
        } else {
            this.f19481a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f19481a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f19483c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(@NonNull View view) {
        this.f19482b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(@NonNull View view) {
        b();
    }
}
