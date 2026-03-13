package com.google.android.gms.internal.measurement;

import y5.InterfaceC8296a;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
final class C6112y3 implements InterfaceC6085v3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final InterfaceC6085v3 f96351c = new InterfaceC6085v3() { // from class: com.google.android.gms.internal.measurement.x3
        @Override // com.google.android.gms.internal.measurement.InterfaceC6085v3
        public final Object zza() {
            throw new IllegalStateException();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile InterfaceC6085v3 f96352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @InterfaceC8296a
    private Object f96353b;

    C6112y3(InterfaceC6085v3 interfaceC6085v3) {
        interfaceC6085v3.getClass();
        this.f96352a = interfaceC6085v3;
    }

    public final String toString() {
        Object obj = this.f96352a;
        if (obj == f96351c) {
            obj = "<supplier that returned " + String.valueOf(this.f96353b) + ">";
        }
        return "Suppliers.memoize(" + String.valueOf(obj) + ")";
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC6085v3
    public final Object zza() {
        InterfaceC6085v3 interfaceC6085v3 = this.f96352a;
        InterfaceC6085v3 interfaceC6085v32 = f96351c;
        if (interfaceC6085v3 != interfaceC6085v32) {
            synchronized (this) {
                try {
                    if (this.f96352a != interfaceC6085v32) {
                        Object objZza = this.f96352a.zza();
                        this.f96353b = objZza;
                        this.f96352a = interfaceC6085v32;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.f96353b;
    }
}
