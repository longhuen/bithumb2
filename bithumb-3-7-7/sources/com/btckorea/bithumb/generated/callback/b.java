package com.btckorea.bithumb.generated.callback;

import com.btckorea.bithumb.native_.data.entities.ticker.SortingStatus;
import com.btckorea.bithumb.native_.presentation.custom.InterfaceC3534e;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements InterfaceC3534e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f63009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f63010b;

    public interface a {
        void o(int i7, SortingStatus sortingStatus);
    }

    public b(a aVar, int i7) {
        this.f63009a = aVar;
        this.f63010b = i7;
    }

    @Override // com.btckorea.bithumb.native_.presentation.custom.InterfaceC3534e
    public void a(SortingStatus sortingStatus) {
        this.f63009a.o(this.f63010b, sortingStatus);
    }
}
