package com.mikepenz.materialize.view;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes4.dex */
public interface a {
    boolean a();

    boolean b();

    boolean c();

    Drawable getInsetForeground();

    b getOnInsetsCallback();

    ViewGroup getView();

    void setFitsSystemWindows(boolean z7);

    void setInsetForeground(int i7);

    void setInsetForeground(Drawable drawable);

    void setOnInsetsCallback(b bVar);

    void setSystemUIVisible(boolean z7);

    void setTintNavigationBar(boolean z7);

    void setTintStatusBar(boolean z7);
}
