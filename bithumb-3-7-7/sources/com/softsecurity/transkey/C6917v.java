package com.softsecurity.transkey;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;

/* JADX INFO: renamed from: com.softsecurity.transkey.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public class C6917v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected PopupWindow f127330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected WindowManager f127331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f127332c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Drawable f127333d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected View f127334e;

    public C6917v(Context context) {
        this.f127332c = context;
        this.f127330a = new PopupWindow(context);
        this.f127331b = (WindowManager) context.getSystemService(C6919x.a("e0|=}."));
    }

    public void a() {
        this.f127330a.dismiss();
    }

    protected void b() {
    }

    protected void c() {
    }

    protected void d(int i7) {
        if (this.f127334e == null) {
            throw new IllegalStateException(com.softsecurity.transkey.util.c.c("/D(b3O(D2U\nH9V|V=R|O3U|B=M0D8\u0001+H(I|@|W5D+\u0001(N|E5R,M=Xr"));
        }
        b();
        Drawable drawable = this.f127333d;
        if (drawable == null) {
            this.f127330a.setBackgroundDrawable(new BitmapDrawable());
        } else {
            this.f127330a.setBackgroundDrawable(drawable);
        }
        if (i7 > 0) {
            this.f127330a.setWidth(i7);
        } else {
            this.f127330a.setWidth(-2);
        }
        this.f127330a.setHeight(-2);
        this.f127330a.setTouchable(true);
        this.f127330a.setFocusable(false);
        this.f127330a.setOutsideTouchable(false);
        this.f127330a.setContentView(this.f127334e);
    }

    public void e(Drawable drawable) {
        this.f127333d = drawable;
    }

    public void f(int i7) {
        g(((LayoutInflater) this.f127332c.getSystemService(C6919x.a("5s },f\u0006{7t5s-w+"))).inflate(i7, (ViewGroup) null));
    }

    public void g(View view) {
        this.f127334e = view;
        this.f127330a.setContentView(view);
    }

    public void h(PopupWindow.OnDismissListener onDismissListener) {
        this.f127330a.setOnDismissListener(onDismissListener);
    }
}
