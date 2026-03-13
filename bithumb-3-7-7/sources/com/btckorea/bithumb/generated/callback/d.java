package com.btckorea.bithumb.generated.callback;

import android.widget.RadioGroup;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements RadioGroup.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f63013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f63014b;

    public interface a {
        void j(int i7, RadioGroup radioGroup, int i8);
    }

    public d(a aVar, int i7) {
        this.f63013a = aVar;
        this.f63014b = i7;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i7) {
        this.f63013a.j(this.f63014b, radioGroup, i7);
    }
}
