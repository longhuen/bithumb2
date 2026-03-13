package com.btckorea.bithumb.generated.callback;

import android.text.Editable;
import androidx.databinding.adapters.F;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements F.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final InterfaceC0350a f63007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f63008b;

    /* JADX INFO: renamed from: com.btckorea.bithumb.generated.callback.a$a, reason: collision with other inner class name */
    public interface InterfaceC0350a {
        void n(int i7, Editable editable);
    }

    public a(InterfaceC0350a interfaceC0350a, int i7) {
        this.f63007a = interfaceC0350a;
        this.f63008b = i7;
    }

    @Override // androidx.databinding.adapters.F.b
    public void afterTextChanged(Editable editable) {
        this.f63007a.n(this.f63008b, editable);
    }
}
