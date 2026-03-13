package com.google.android.play.integrity.internal;

/* JADX INFO: renamed from: com.google.android.play.integrity.internal.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6485l implements InterfaceC6484k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C6485l f101466b = new C6485l(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f101467a;

    private C6485l(Object obj) {
        this.f101467a = obj;
    }

    public static InterfaceC6484k b(Object obj) {
        if (obj != null) {
            return new C6485l(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.play.integrity.internal.n
    public final Object a() {
        return this.f101467a;
    }
}
