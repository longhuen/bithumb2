package com.ahnlab.v3mobileplus.secureview;

import android.app.Activity;
import android.os.Build;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
abstract class g implements Window.Callback {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f33757e = "g";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Window.Callback f33758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.ahnlab.v3mobileplus.secureview.a f33759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f33761d;

    class a extends com.ahnlab.v3mobileplus.secureview.a {
        a() {
        }

        @Override // com.ahnlab.v3mobileplus.secureview.a
        void a(boolean z7) {
            g.this.f33761d = z7;
            if (g.this.f33760c) {
                g.this.f(!r2.f33761d);
            }
        }
    }

    g() {
    }

    private void g(Activity activity) {
        a aVar = new a();
        this.f33759b = aVar;
        aVar.b(activity);
    }

    int d(Activity activity) {
        com.ahnlab.v3mobileplus.secureview.a aVar = this.f33759b;
        if (aVar != null) {
            aVar.c(activity);
        }
        if (this.f33758a == null) {
            return -1;
        }
        activity.getWindow().setCallback(this.f33758a);
        return 0;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f33758a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f33758a.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.f33758a.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f33758a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f33758a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f33758a.dispatchTrackballEvent(motionEvent);
    }

    int e(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            return -1;
        }
        Window.Callback callback = window.getCallback();
        this.f33758a = callback;
        if (callback == null) {
            return -1;
        }
        window.setCallback(this);
        g(activity);
        return 0;
    }

    abstract void f(boolean z7);

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        this.f33758a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        this.f33758a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.f33758a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public void onContentChanged() {
        this.f33758a.onContentChanged();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i7, Menu menu) {
        return this.f33758a.onCreatePanelMenu(i7, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i7) {
        return this.f33758a.onCreatePanelView(i7);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f33758a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        return this.f33758a.onMenuItemSelected(i7, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i7, Menu menu) {
        return this.f33758a.onMenuOpened(i7, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i7, Menu menu) {
        this.f33758a.onPanelClosed(i7, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i7, View view, Menu menu) {
        return this.f33758a.onPreparePanel(i7, view, menu);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.f33758a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f33758a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z7) {
        this.f33758a.onWindowFocusChanged(z7);
        this.f33760c = z7;
        if (this.f33761d) {
            return;
        }
        f(z7);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return this.f33758a.onWindowStartingActionMode(callback);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f33758a.onSearchRequested(searchEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i7) {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f33758a.onWindowStartingActionMode(callback, i7);
        }
        return null;
    }
}
