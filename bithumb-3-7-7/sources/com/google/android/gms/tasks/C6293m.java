package com.google.android.gms.tasks;

/* JADX INFO: renamed from: com.google.android.gms.tasks.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6293m implements InterfaceC6286f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ InterfaceC6287g f97494a;

    C6293m(t tVar, InterfaceC6287g interfaceC6287g) {
        this.f97494a = interfaceC6287g;
    }

    @Override // com.google.android.gms.tasks.InterfaceC6286f
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        this.f97494a.onCanceled();
    }
}
