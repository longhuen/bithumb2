package com.btckorea.bithumb.generated.callback;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f63011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f63012b;

    public interface a {
        Unit k(int i7);
    }

    public c(a aVar, int i7) {
        this.f63011a = aVar;
        this.f63012b = i7;
    }

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Unit invoke() {
        return this.f63011a.k(this.f63012b);
    }
}
