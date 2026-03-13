package com.google.android.gms.tasks;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
final class t extends AbstractC6281a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O f97506a = new O();

    t() {
    }

    @Override // com.google.android.gms.tasks.AbstractC6281a
    public final boolean a() {
        return this.f97506a.t();
    }

    @Override // com.google.android.gms.tasks.AbstractC6281a
    public final AbstractC6281a b(@NonNull InterfaceC6287g interfaceC6287g) {
        this.f97506a.k(C6291k.f97492a, new C6293m(this, interfaceC6287g));
        return this;
    }

    public final void c() {
        this.f97506a.B(null);
    }
}
