package com.btckorea.bithumb.generated.callback;

import android.view.KeyEvent;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class i implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f63023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f63024b;

    public interface a {
        boolean m(int i7, TextView textView, int i8, KeyEvent keyEvent);
    }

    public i(a aVar, int i7) {
        this.f63023a = aVar;
        this.f63024b = i7;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i7, KeyEvent keyEvent) {
        return this.f63023a.m(this.f63024b, textView, i7, keyEvent);
    }
}
