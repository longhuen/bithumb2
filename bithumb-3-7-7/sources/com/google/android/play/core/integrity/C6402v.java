package com.google.android.play.core.integrity;

import com.google.android.play.integrity.internal.InterfaceC6484k;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6402v implements InterfaceC6484k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.n f101077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.n f101078b;

    public C6402v(com.google.android.play.integrity.internal.n nVar, com.google.android.play.integrity.internal.n nVar2) {
        this.f101077a = nVar;
        this.f101078b = nVar2;
    }

    @Override // com.google.android.play.integrity.internal.n
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C6401u a() {
        return new C6401u(this.f101077a, this.f101078b);
    }
}
