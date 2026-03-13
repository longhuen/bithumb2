package com.bithumb.bithumbchart.generated.callback;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0292a f42257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f42258b;

    /* JADX INFO: renamed from: com.bithumb.bithumbchart.generated.callback.a$a, reason: collision with other inner class name */
    public interface InterfaceC0292a {
        void a(int i7, View view);
    }

    public a(InterfaceC0292a interfaceC0292a, int i7) {
        this.f42257a = interfaceC0292a;
        this.f42258b = i7;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f42257a.a(this.f42258b, view);
    }
}
