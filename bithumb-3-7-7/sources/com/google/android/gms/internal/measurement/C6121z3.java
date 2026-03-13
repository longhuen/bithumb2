package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Arrays;
import y5.InterfaceC8296a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6121z3 implements Serializable, InterfaceC6085v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f96360a;

    C6121z3(Object obj) {
        this.f96360a = obj;
    }

    public final boolean equals(@InterfaceC8296a Object obj) {
        if (obj instanceof C6121z3) {
            return C6041q3.a(this.f96360a, ((C6121z3) obj).f96360a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f96360a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f96360a.toString() + ")";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6085v3
    public final Object zza() {
        return this.f96360a;
    }
}
