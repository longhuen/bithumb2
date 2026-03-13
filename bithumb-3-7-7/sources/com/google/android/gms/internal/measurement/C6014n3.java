package com.google.android.gms.internal.measurement;

import y5.InterfaceC8296a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6014n3 extends AbstractC6049r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final C6014n3 f96182a = new C6014n3();

    private C6014n3() {
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC6049r3
    public final Object a() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC6049r3
    public final boolean b() {
        return false;
    }

    public final boolean equals(@InterfaceC8296a Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return 2040732332;
    }

    public final String toString() {
        return "Optional.absent()";
    }
}
