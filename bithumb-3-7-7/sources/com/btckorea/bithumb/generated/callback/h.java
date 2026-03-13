package com.btckorea.bithumb.generated.callback;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f63021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f63022b;

    public interface a {
        void a(int i7, View view);
    }

    public h(a aVar, int i7) {
        this.f63021a = aVar;
        this.f63022b = i7;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        this.f63021a.a(this.f63022b, view);
    }
}
