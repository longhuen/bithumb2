package com.btckorea.bithumb.generated.callback;

import android.widget.CompoundButton;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f63015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f63016b;

    public interface a {
        void i(int i7, CompoundButton compoundButton, boolean z7);
    }

    public e(a aVar, int i7) {
        this.f63015a = aVar;
        this.f63016b = i7;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z7) {
        this.f63015a.i(this.f63016b, compoundButton, z7);
    }
}
