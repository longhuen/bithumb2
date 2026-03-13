package com.google.android.gms.internal.measurement;

import y5.InterfaceC8296a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6067t3 extends AbstractC6049r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f96247a;

    C6067t3(Object obj) {
        this.f96247a = obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC6049r3
    public final Object a() {
        return this.f96247a;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC6049r3
    public final boolean b() {
        return true;
    }

    public final boolean equals(@InterfaceC8296a Object obj) {
        if (obj instanceof C6067t3) {
            return this.f96247a.equals(((C6067t3) obj).f96247a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f96247a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f96247a.toString() + ")";
    }
}
